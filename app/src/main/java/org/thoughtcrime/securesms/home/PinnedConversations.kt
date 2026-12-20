package org.thoughtcrime.securesms.home

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import network.loki.messenger.R
import org.session.libsession.utilities.recipients.displayName
import org.thoughtcrime.securesms.database.model.ThreadRecord
import org.thoughtcrime.securesms.ui.components.Avatar
import org.thoughtcrime.securesms.ui.theme.LocalColors
import org.thoughtcrime.securesms.ui.theme.LocalType
import org.thoughtcrime.securesms.util.AvatarUtils

private const val PINS_PER_ROW = 3

/**
 * iMessage redesign: pinned conversations shown as big round photos at the top of the list,
 * three per row, with a blue dot on unread ones.
 */
@Composable
fun PinnedConversations(
    threads: List<ThreadRecord>,
    avatarUtils: AvatarUtils,
    onClick: (ThreadRecord) -> Unit,
    onLongClick: (ThreadRecord) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        threads.chunked(PINS_PER_ROW).forEach { row ->
            Row(modifier = Modifier.fillMaxWidth()) {
                row.forEach { thread ->
                    PinnedConversation(
                        thread = thread,
                        avatarUtils = avatarUtils,
                        onClick = onClick,
                        onLongClick = onLongClick,
                        modifier = Modifier.weight(1f)
                    )
                }
                repeat(PINS_PER_ROW - row.size) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun PinnedConversation(
    thread: ThreadRecord,
    avatarUtils: AvatarUtils,
    onClick: (ThreadRecord) -> Unit,
    onLongClick: (ThreadRecord) -> Unit,
    modifier: Modifier = Modifier,
) {
    val recipient = thread.recipient
    val name = if (recipient.isLocalNumber) stringResource(R.string.noteToSelf) else recipient.displayName()
    val unread = thread.unreadCount > 0 || thread.isUnread
    val avatarSize = dimensionResource(R.dimen.imessage_pin_avatar)

    Column(
        modifier = modifier
            .combinedClickable(
                onClick = { onClick(thread) },
                onLongClick = { onLongClick(thread) }
            )
            .padding(vertical = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box {
            Avatar(
                size = avatarSize,
                maxSizeLoad = avatarSize,
                data = avatarUtils.getUIDataFromRecipient(recipient)
            )

            if (unread) {
                Box(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .size(16.dp)
                        .border(width = 2.dp, color = LocalColors.current.background, shape = CircleShape)
                        .padding(2.dp)
                        .background(color = LocalColors.current.accent, shape = CircleShape)
                )
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = name,
            style = LocalType.current.small,
            color = if (unread) LocalColors.current.text else LocalColors.current.textSecondary,
            textAlign = TextAlign.Center,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(horizontal = 4.dp)
        )
    }
}
