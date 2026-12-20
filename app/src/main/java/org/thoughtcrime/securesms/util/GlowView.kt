package org.thoughtcrime.securesms.util

import android.animation.ArgbEvaluator
import android.animation.ValueAnimator
import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.util.AttributeSet
import android.view.View
import android.view.animation.AccelerateDecelerateInterpolator
import android.widget.LinearLayout
import android.widget.RelativeLayout
import androidx.annotation.ColorInt
import kotlin.math.roundToInt
import network.loki.messenger.R

interface GlowView {
    var mainColor: Int
    var sessionShadowColor: Int
}

object GlowViewUtilities {

    fun animateColorChange(view: GlowView, @ColorInt startColor: Int, @ColorInt endColor: Int) {
        val animation = ValueAnimator.ofObject(ArgbEvaluator(), startColor, endColor)
        animation.duration = 250
        animation.addUpdateListener { animator ->
            val color = animator.animatedValue as Int
            view.mainColor = color
        }
        animation.start()
    }

    fun animateShadowColorChange(
        view: GlowView,
        @ColorInt startColor: Int,
        @ColorInt endColor: Int,
        duration: Long = 250
    ) {
        val animation = ValueAnimator.ofObject(ArgbEvaluator(), startColor, endColor)
        animation.duration = duration
        animation.interpolator = AccelerateDecelerateInterpolator()
        animation.addUpdateListener { animator ->
            val color = animator.animatedValue as Int
            view.sessionShadowColor = color
        }
        animation.start()
    }
}

class PNModeView : LinearLayout, GlowView {
    @ColorInt override var mainColor: Int = 0
        set(newValue) { field = newValue; paint.color = newValue }
    @ColorInt var strokeColor: Int = 0
        set(newValue) { field = newValue; strokePaint.color = newValue }
    @ColorInt override var sessionShadowColor: Int = 0
        set(newValue) { field = newValue; paint.setShadowLayer(toPx(4, resources).toFloat(), 0.0f, 0.0f, newValue) }

    private val paint: Paint by lazy {
        val result = Paint()
        result.style = Paint.Style.FILL
        result.isAntiAlias = true
        result
    }

    private val strokePaint: Paint by lazy {
        val result = Paint()
        result.style = Paint.Style.STROKE
        result.isAntiAlias = true
        result.strokeWidth = toPx(1, resources).toFloat()
        result
    }

    // region Lifecycle
    constructor(context: Context) : super(context) { }
    constructor(context: Context, attrs: AttributeSet) : super(context, attrs) { }
    constructor(context: Context, attrs: AttributeSet, defStyleAttr: Int) : super(context, attrs, defStyleAttr) { }

    init {
        setWillNotDraw(false)
    }
    // endregion

    // region Updating
    override fun onDraw(c: Canvas) {
        val w = width.toFloat()
        val h = height.toFloat()
        val r = resources.getDimension(R.dimen.pn_option_corner_radius)
        c.drawRoundRect(0.0f, 0.0f, w, h, r, r, paint)
        c.drawRoundRect(0.0f, 0.0f, w, h, r, r, strokePaint)
        super.onDraw(c)
    }
    // endregion
}

class StartConversationButtonImageView : androidx.appcompat.widget.AppCompatImageView, GlowView {
    @ColorInt override var mainColor: Int = 0
    set(newValue) { field = newValue; paint.color = newValue }
    @ColorInt override var sessionShadowColor: Int = 0
    set(newValue) { field = newValue; paint.setShadowLayer(toPx(6, resources).toFloat(), 0.0f, 0.0f, newValue) }

    private val paint: Paint by lazy {
        val result = Paint()
        result.style = Paint.Style.FILL
        result.isAntiAlias = true
        result
    }

    // region Lifecycle
    constructor(context: Context) : super(context) { }
    constructor(context: Context, attrs: AttributeSet) : super(context, attrs) { }
    constructor(context: Context, attrs: AttributeSet, defStyleAttr: Int) : super(context, attrs, defStyleAttr) { }

    init {
        setWillNotDraw(false)
    }
    // endregion

    // region Updating
    override fun onDraw(c: Canvas) {
        val w = width.toFloat()
        val h = height.toFloat()
        c.drawCircle(w / 2, h / 2, w / 2, paint)
        super.onDraw(c)
    }
    // endregion
}

class PathDotView : View, GlowView {
    @ColorInt override var mainColor: Int = 0
        set(newValue) { field = newValue; paint.color = newValue }
    @ColorInt override var sessionShadowColor: Int = 0
        set(newValue) { field = newValue; paint.setShadowLayer(toPx(4, resources).toFloat(), 0.0f, 0.0f, newValue) }

    private val paint: Paint by lazy {
        val result = Paint()
        result.style = Paint.Style.FILL
        result.isAntiAlias = true
        result
    }

    // region Lifecycle
    constructor(context: Context) : super(context) { }
    constructor(context: Context, attrs: AttributeSet) : super(context, attrs) { }
    constructor(context: Context, attrs: AttributeSet, defStyleAttr: Int) : super(context, attrs, defStyleAttr) { }

    init {
        setWillNotDraw(false)
    }
    // endregion

    // region Updating
    override fun onDraw(c: Canvas) {
        val w = width.toFloat()
        val h = height.toFloat()
        c.drawCircle(w / 2, h / 2, w / 2, paint)
        super.onDraw(c)
    }
    // endregion
}

class InputBarButtonImageViewContainer : RelativeLayout, GlowView {
    @ColorInt override var mainColor: Int = 0
        set(newValue) { field = newValue; fillPaint.color = newValue }
    @ColorInt var strokeColor: Int = 0
        set(newValue) { field = newValue; strokePaint.color = newValue }
    @ColorInt override var sessionShadowColor: Int = 0 // Unused

    private val fillPaint: Paint by lazy {
        val result = Paint()
        result.style = Paint.Style.FILL
        result.isAntiAlias = true
        result
    }

    private val strokePaint: Paint by lazy {
        val result = Paint()
        result.style = Paint.Style.STROKE
        result.isAntiAlias = true
        result.strokeWidth = 1.0f
        result.alpha = (255 * 0.2f).roundToInt()
        result
    }

    // region Lifecycle
    constructor(context: Context) : super(context) { }
    constructor(context: Context, attrs: AttributeSet) : super(context, attrs) { }
    constructor(context: Context, attrs: AttributeSet, defStyleAttr: Int) : super(context, attrs, defStyleAttr) { }

    init {
        setWillNotDraw(false)
    }
    // endregion

    // region Updating
    override fun onDraw(c: Canvas) {
        val w = width.toFloat()
        val h = height.toFloat()
        c.drawCircle(w / 2, h / 2, w / 2, fillPaint)
        if (strokeColor != 0) {
            // Adjust radius to account for stroke width
            c.drawCircle(w / 2, h / 2, w / 2 - strokePaint.strokeWidth / 2, strokePaint)
        }
        super.onDraw(c)
    }
    // endregion
}

class MessageBubbleView : androidx.constraintlayout.widget.ConstraintLayout, GlowView {

    /**
     * iMessage redesign: which side the bubble belongs to.
     * - [Outgoing]: our own message, tail on the bottom right
     * - [Incoming]: someone else's message, tail on the bottom left
     * - [Plain]: the original rounded rectangle without a tail
     */
    enum class BubbleStyle { Plain, Outgoing, Incoming }

    var bubbleStyle: BubbleStyle = BubbleStyle.Plain
        set(newValue) {
            if (field != newValue) {
                field = newValue
                updateTailPadding()
                invalidateShape()
            }
        }

    /** iMessage only draws the tail on the last bubble of a group of messages. */
    var showTail: Boolean = false
        set(newValue) {
            if (field != newValue) {
                field = newValue
                invalidateShape()
            }
        }

    @ColorInt override var mainColor: Int = 0
        set(newValue) { field = newValue; paint.color = newValue; invalidate() }
    @ColorInt override var sessionShadowColor: Int = 0
        set(newValue) {
            field = newValue
            shadowPaint.setShadowLayer(toPx(10, resources).toFloat(), 0.0f, 0.0f, newValue)

            if (numShadowRenders == 0) {
                numShadowRenders = 1
            }

            invalidate()
        }
    var cornerRadius: Float = 0f
        set(newValue) {
            if (field != newValue) {
                field = newValue
                invalidateShape()
            }
        }
    var numShadowRenders: Int = 0

    private val paint: Paint by lazy {
        val result = Paint()
        result.style = Paint.Style.FILL
        result.isAntiAlias = true
        result
    }

    private val shadowPaint: Paint by lazy {
        val result = Paint()
        result.style = Paint.Style.FILL
        result.isAntiAlias = true
        result
    }

    private val density: Float get() = resources.displayMetrics.density

    /** Width reserved next to the body for the tail, on the tail side. */
    private val tailWidth: Int get() = (TAIL_WIDTH_DP * density).toInt()

    // cached outline
    private val shape = Path()
    private var shapeWidth = -1f
    private var shapeHeight = -1f
    private var shapeDirty = true

    // region Lifecycle
    constructor(context: Context) : super(context) { }
    constructor(context: Context, attrs: AttributeSet) : super(context, attrs) { }
    constructor(context: Context, attrs: AttributeSet, defStyleAttr: Int) : super(context, attrs, defStyleAttr) { }

    init {
        setWillNotDraw(false)
    }
    // endregion

    // region Updating
    private fun invalidateShape() {
        shapeDirty = true
        invalidate()
    }

    /**
     * The tail lives outside the bubble body, so the body leaves room for it on the tail side.
     * Every bubble of a group keeps that room (tail or not) so their edges line up, like iMessage.
     */
    private fun updateTailPadding() {
        val start = if (bubbleStyle == BubbleStyle.Incoming) tailWidth else 0
        val end = if (bubbleStyle == BubbleStyle.Outgoing) tailWidth else 0
        setPaddingRelative(start, 0, end, 0)
    }

    override fun onDraw(c: Canvas) {
        val w = width.toFloat()
        val h = height.toFloat()

        if (bubbleStyle == BubbleStyle.Plain) {
            (0 until numShadowRenders).forEach {
                c.drawRoundRect(0f, 0f, w, h, cornerRadius, cornerRadius, shadowPaint)
            }
            paint.color = mainColor
            c.drawRoundRect(0f, 0f, w, h, cornerRadius, cornerRadius, paint)
        } else {
            val outline = outline(w, h)
            (0 until numShadowRenders).forEach {
                c.drawPath(outline, shadowPaint)
            }
            paint.color = mainColor
            c.drawPath(outline, paint)
        }

        super.onDraw(c)
    }

    private fun outline(w: Float, h: Float): Path {
        if (!shapeDirty && w == shapeWidth && h == shapeHeight) return shape

        shape.reset()
        val tail = tailWidth.toFloat()
        val outgoing = bubbleStyle == BubbleStyle.Outgoing
        val rtl = layoutDirection == View.LAYOUT_DIRECTION_RTL
        // the tail sits on the right for outgoing messages (left in RTL layouts)
        val tailOnRight = outgoing != rtl

        val bodyLeft = if (tailOnRight) 0f else tail
        val bodyRight = if (tailOnRight) w - tail else w
        val radius = cornerRadius.coerceAtMost(minOf(bodyRight - bodyLeft, h) / 2f)
        shape.addRoundRect(bodyLeft, 0f, bodyRight, h, radius, radius, Path.Direction.CW)

        if (showTail && h > 0f && bodyRight > bodyLeft) {
            shape.op(tailPath(h, if (tailOnRight) bodyRight else bodyLeft, tailOnRight), Path.Op.UNION)
        }

        shapeWidth = w
        shapeHeight = h
        shapeDirty = false
        return shape
    }

    /**
     * The iMessage tail: a rounded block hugging the bottom corner of the body, with a rounded
     * cut-out that leaves a small hook pointing away from the bubble.
     */
    private fun tailPath(h: Float, edge: Float, onRight: Boolean): Path {
        val d = density
        val top = h - 25f * d
        val hook = Path()
        val cut = Path()

        if (onRight) {
            hook.addRoundRect(
                RectF(edge - 13f * d, top, edge + TAIL_WIDTH_DP * d, h),
                // radii: top-left, top-right, bottom-right, bottom-left (x, y pairs)
                floatArrayOf(0f, 0f, 0f, 0f, 0f, 0f, 16f * d, 14f * d),
                Path.Direction.CW
            )
            cut.addRoundRect(
                RectF(edge, top, edge + 26f * d, h),
                floatArrayOf(0f, 0f, 0f, 0f, 0f, 0f, 10f * d, 10f * d),
                Path.Direction.CW
            )
        } else {
            hook.addRoundRect(
                RectF(edge - TAIL_WIDTH_DP * d, top, edge + 13f * d, h),
                floatArrayOf(0f, 0f, 0f, 0f, 16f * d, 14f * d, 0f, 0f),
                Path.Direction.CW
            )
            cut.addRoundRect(
                RectF(edge - 26f * d, top, edge, h),
                floatArrayOf(0f, 0f, 0f, 0f, 10f * d, 10f * d, 0f, 0f),
                Path.Direction.CW
            )
        }

        hook.op(cut, Path.Op.DIFFERENCE)
        return hook
    }

    override fun onLayout(changed: Boolean, left: Int, top: Int, right: Int, bottom: Int) {
        super.onLayout(changed, left, top, right, bottom)
        if (changed) shapeDirty = true
    }
    // endregion

    companion object {
        private const val TAIL_WIDTH_DP = 7f
    }
}
