package com.whatsgo.app.ui.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.whatsgo.app.R
import com.whatsgo.app.di.appViewModel
import com.whatsgo.app.ui.theme.AvatarStyle
import com.whatsgo.app.ui.theme.ChatBubbleStyle
import com.whatsgo.app.ui.theme.ChatInputTone
import com.whatsgo.app.ui.theme.ChoiceOption
import com.whatsgo.app.ui.theme.ConnectedChoiceRow
import com.whatsgo.app.ui.theme.GroupedItem
import com.whatsgo.app.ui.theme.HomeListStyle
import com.whatsgo.app.ui.theme.SettingsSectionLabel
import com.whatsgo.app.ui.theme.ThemeViewModel
import com.whatsgo.app.ui.theme.colors
import com.whatsgo.app.ui.theme.incomingColors
import com.whatsgo.app.ui.theme.outgoingColors

/**
 * "App customization" in Settings. Every option takes its colours from the one app-wide palette
 * (dynamic Material You on Android 12+, or the chosen fallback), and every choice is saved at once.
 */
@Composable
fun AppCustomizationContent(viewModel: ThemeViewModel = appViewModel()) {
    val settings by viewModel.settings.collectAsStateWithLifecycle()
    val cs = MaterialTheme.colorScheme

    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp)
            .padding(bottom = 120.dp)
    ) {
        Spacer(Modifier.height(12.dp))
        Text(
            stringResource(R.string.custom_palette_note),
            style = MaterialTheme.typography.bodySmall,
            color = cs.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 4.dp, vertical = 4.dp)
        )

        Spacer(Modifier.height(16.dp))
        SettingsSectionLabel(stringResource(R.string.custom_home_section), Modifier.padding(start = 4.dp))
        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
            GroupedItem(index = 0, count = 2) {
                Text(
                    stringResource(R.string.custom_chat_list_look),
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Medium
                )
                Spacer(Modifier.height(12.dp))
                ConnectedChoiceRow(
                    options = HomeListStyle.entries.map { ChoiceOption(stringResource(it.labelRes)) },
                    selectedIndex = HomeListStyle.entries.indexOf(settings.homeListStyle).coerceAtLeast(0),
                    onSelect = { viewModel.setHomeListStyle(HomeListStyle.entries[it]) }
                )
            }
            GroupedItem(index = 1, count = 2) {
                Text(
                    stringResource(R.string.ui_avatar_shape),
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Medium
                )
                Spacer(Modifier.height(12.dp))
                ConnectedChoiceRow(
                    options = AvatarStyle.entries.map { style ->
                        ChoiceOption(
                            stringResource(
                                when (style) {
                                    AvatarStyle.CIRCLE -> R.string.ui_shape_circle
                                    AvatarStyle.SQUIRCLE -> R.string.ui_shape_squircle
                                    AvatarStyle.COOKIE -> R.string.ui_shape_cookie
                                    AvatarStyle.CLOVER -> R.string.ui_shape_clover
                                }
                            )
                        )
                    },
                    selectedIndex = AvatarStyle.entries.indexOf(settings.avatarStyle).coerceAtLeast(0),
                    onSelect = { viewModel.setAvatarStyle(AvatarStyle.entries[it]) }
                )
            }
        }

        Spacer(Modifier.height(24.dp))
        SettingsSectionLabel(stringResource(R.string.custom_chat_section), Modifier.padding(start = 4.dp))
        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
            GroupedItem(index = 0, count = 2) {
                Text(
                    stringResource(R.string.custom_input_bar_colour),
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Medium
                )
                Spacer(Modifier.height(12.dp))
                ConnectedChoiceRow(
                    options = ChatInputTone.entries.map { ChoiceOption(stringResource(it.labelRes)) },
                    selectedIndex = ChatInputTone.entries.indexOf(settings.inputBarTone).coerceAtLeast(0),
                    onSelect = { viewModel.setInputBarTone(ChatInputTone.entries[it]) }
                )
                Spacer(Modifier.height(14.dp))
                val tone = settings.inputBarTone.colors(cs)
                Surface(
                    shape = MaterialTheme.shapes.extraLarge,
                    color = tone.container,
                    contentColor = tone.content,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            stringResource(R.string.ui_message),
                            color = tone.content.copy(alpha = 0.64f),
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.weight(1f)
                        )
                        Icon(Icons.Filled.Send, null, tint = tone.content)
                    }
                }
            }

            Spacer(Modifier.height(8.dp))
            Text(
                stringResource(R.string.custom_bubble_style),
                style = MaterialTheme.typography.labelLarge,
                color = cs.primary,
                modifier = Modifier.padding(start = 4.dp, top = 4.dp, bottom = 4.dp)
            )
            ChatBubbleStyle.entries.forEachIndexed { i, style ->
                BubbleStyleRow(
                    style = style,
                    selected = settings.bubbleStyle == style,
                    index = i,
                    count = ChatBubbleStyle.entries.size,
                    onClick = { viewModel.setBubbleStyle(style) }
                )
            }
        }
    }
}

@Composable
private fun BubbleStyleRow(
    style: ChatBubbleStyle,
    selected: Boolean,
    index: Int,
    count: Int,
    onClick: () -> Unit
) {
    val cs = MaterialTheme.colorScheme
    val out = style.outgoingColors(cs)
    val inc = style.incomingColors(cs)
    val description = stringResource(
        when (style) {
            ChatBubbleStyle.FLUFFY -> R.string.custom_bubble_fluffy_desc
            ChatBubbleStyle.CLASSIC -> R.string.custom_bubble_classic_desc
            ChatBubbleStyle.TINTED -> R.string.custom_bubble_tinted_desc
            ChatBubbleStyle.WARM -> R.string.custom_bubble_warm_desc
        }
    )
    GroupedItem(
        index = index,
        count = count,
        onClick = onClick,
        role = Role.RadioButton,
        color = if (selected) cs.secondaryContainer else cs.surfaceContainer
    ) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            // Two small bubbles: sent on top right, received below left, in this style's colours.
            Column(Modifier.width(76.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.CenterEnd) {
                    Box(
                        Modifier
                            .width(50.dp)
                            .height(20.dp)
                            .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp, bottomEnd = 12.dp, bottomStart = 4.dp))
                            .background(out.container)
                    )
                }
                Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.CenterStart) {
                    Box(
                        Modifier
                            .width(42.dp)
                            .height(18.dp)
                            .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp, bottomEnd = 12.dp, bottomStart = 4.dp))
                            .background(inc.container)
                    )
                }
            }
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(
                    stringResource(style.labelRes),
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Medium
                )
                Text(
                    description,
                    style = MaterialTheme.typography.bodySmall,
                    color = cs.onSurfaceVariant
                )
            }
            if (selected) {
                Icon(Icons.Filled.CheckCircle, null, tint = cs.primary)
            }
        }
    }
}
