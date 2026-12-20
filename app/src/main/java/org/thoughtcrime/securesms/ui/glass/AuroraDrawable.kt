package org.thoughtcrime.securesms.ui.glass

import android.app.Activity
import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.ColorFilter
import android.graphics.Paint
import android.graphics.PixelFormat
import android.graphics.RadialGradient
import android.graphics.Rect
import android.graphics.Shader
import android.graphics.drawable.Drawable
import androidx.annotation.ColorInt
import androidx.core.graphics.ColorUtils
import network.loki.messenger.R
import org.session.libsession.utilities.getColorFromAttr
import org.thoughtcrime.securesms.util.getAccentColor

/**
 * Glass redesign: a soft "aurora" made of three large, blurred-looking light blobs drawn over the
 * theme's base colour. The blobs are derived from the user's accent colour (plus two hue-shifted
 * companions), so every theme / accent combination gets its own matching ambience.
 *
 * Frosted (translucent) surfaces such as the home cards, the top bar and the message composer are
 * drawn on top of it, which is what gives the UI its glass look.
 */
class AuroraDrawable(
    @ColorInt private val baseColor: Int,
    @ColorInt accentColor: Int,
) : Drawable() {

    private class Blob(
        val centerX: Float,
        val centerY: Float,
        val radius: Float,
        @ColorInt val color: Int,
        val strength: Float,
    )

    private val isLight = ColorUtils.calculateLuminance(baseColor) > 0.5

    private val blobs = listOf(
        Blob(0.08f, 0.0f, 0.62f, accentColor, if (isLight) 0.30f else 0.36f),
        Blob(1.0f, 0.38f, 0.56f, shiftHue(accentColor, 62f), if (isLight) 0.24f else 0.28f),
        Blob(0.18f, 1.0f, 0.60f, shiftHue(accentColor, -78f), if (isLight) 0.22f else 0.24f),
    )

    private val basePaint = Paint().apply {
        style = Paint.Style.FILL
        color = baseColor
    }
    private val blobPaint = Paint(Paint.ANTI_ALIAS_FLAG or Paint.DITHER_FLAG).apply {
        style = Paint.Style.FILL
    }
    private val shaders = ArrayList<Shader>(blobs.size)
    private var drawableAlpha = 255

    override fun onBoundsChange(bounds: Rect) {
        super.onBoundsChange(bounds)
        buildShaders(bounds)
    }

    private fun buildShaders(bounds: Rect) {
        shaders.clear()
        if (bounds.isEmpty) return

        val width = bounds.width().toFloat()
        val height = bounds.height().toFloat()
        val size = maxOf(width, height)

        blobs.forEach { blob ->
            shaders.add(
                RadialGradient(
                    bounds.left + blob.centerX * width,
                    bounds.top + blob.centerY * height,
                    blob.radius * size,
                    intArrayOf(
                        withAlpha(blob.color, blob.strength),
                        withAlpha(blob.color, blob.strength * 0.42f),
                        withAlpha(blob.color, 0f),
                    ),
                    floatArrayOf(0f, 0.48f, 1f),
                    Shader.TileMode.CLAMP
                )
            )
        }
    }

    override fun draw(canvas: Canvas) {
        val area = bounds
        if (area.isEmpty) return
        if (shaders.isEmpty()) buildShaders(area)

        basePaint.color = ColorUtils.setAlphaComponent(
            baseColor,
            Color.alpha(baseColor) * drawableAlpha / 255
        )
        canvas.drawRect(area, basePaint)

        blobPaint.alpha = drawableAlpha
        shaders.forEach { shader ->
            blobPaint.shader = shader
            canvas.drawRect(area, blobPaint)
        }
        blobPaint.shader = null
    }

    override fun setAlpha(alpha: Int) {
        drawableAlpha = alpha.coerceIn(0, 255)
        invalidateSelf()
    }

    override fun getAlpha(): Int = drawableAlpha

    override fun setColorFilter(colorFilter: ColorFilter?) {
        basePaint.colorFilter = colorFilter
        blobPaint.colorFilter = colorFilter
        invalidateSelf()
    }

    @Deprecated("Deprecated in Java")
    override fun getOpacity(): Int =
        if (drawableAlpha == 255 && Color.alpha(baseColor) == 255) PixelFormat.OPAQUE
        else PixelFormat.TRANSLUCENT

    companion object {
        /**
         * Builds an aurora matching the theme (base colour + accent) of the given themed context.
         */
        fun fromTheme(context: Context): AuroraDrawable = AuroraDrawable(
            baseColor = context.getColorFromAttr(R.attr.colorPrimary),
            accentColor = context.getAccentColor(),
        )

        @ColorInt
        private fun withAlpha(@ColorInt color: Int, alpha: Float): Int =
            ColorUtils.setAlphaComponent(color, (alpha.coerceIn(0f, 1f) * 255).toInt())

        @ColorInt
        private fun shiftHue(@ColorInt color: Int, degrees: Float): Int {
            val hsv = FloatArray(3)
            Color.colorToHSV(color, hsv)
            hsv[0] = ((hsv[0] + degrees) % 360f + 360f) % 360f
            return Color.HSVToColor(hsv)
        }
    }
}

/**
 * Paints the aurora behind the whole window. The status / navigation bars are transparent
 * (edge-to-edge), so the glow also shows through behind them.
 */
fun Activity.applyAuroraWindowBackground() {
    window.setBackgroundDrawable(AuroraDrawable.fromTheme(this))
}
