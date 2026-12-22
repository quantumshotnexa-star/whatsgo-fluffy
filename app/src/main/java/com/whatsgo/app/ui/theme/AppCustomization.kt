package com.whatsgo.app.ui.theme

import androidx.annotation.StringRes
import androidx.compose.material3.ColorScheme
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.graphics.Color
import com.whatsgo.app.R

/** How the chat list is drawn on the home screen. */
enum class HomeListStyle(@StringRes val labelRes: Int) {
    ROUNDED_CARDS(R.string.custom_list_cards),
    PLAIN_LIST(R.string.custom_list_plain)
}

/** The colour scheme of message bubbles. All colours come from the one app palette. */
enum class ChatBubbleStyle(@StringRes val labelRes: Int) {
    /** FluffyChat look: soft primary container for sent, neutral for received. */
    FLUFFY(R.string.custom_bubble_fluffy),
    /** Rounded, with a stronger primary bubble for sent messages. */
    CLASSIC(R.string.custom_bubble_classic),
    /** Rounded, with a secondary container tint. */
    TINTED(R.string.custom_bubble_tinted),
    /** Soft, with a tertiary container tint. */
    WARM(R.string.custom_bubble_warm)
}

/** Colour of the message input bar. All tones come from the one app palette. */
enum class ChatInputTone(@StringRes val labelRes: Int) {
    SURFACE(R.string.custom_tone_surface),
    PRIMARY(R.string.custom_tone_primary),
    SECONDARY(R.string.custom_tone_secondary),
    TERTIARY(R.string.custom_tone_tertiary)
}

data class TonePair(val container: Color, val content: Color)

data class AppCustomization(
    val homeListStyle: HomeListStyle = HomeListStyle.ROUNDED_CARDS,
    val bubbleStyle: ChatBubbleStyle = ChatBubbleStyle.FLUFFY,
    val inputBarTone: ChatInputTone = ChatInputTone.SURFACE
)

val LocalAppCustomization = compositionLocalOf { AppCustomization() }

/** Sent bubble colours for [style], taken from [cs]. */
fun ChatBubbleStyle.outgoingColors(cs: ColorScheme): TonePair = when (this) {
    ChatBubbleStyle.FLUFFY -> TonePair(cs.primaryContainer, cs.onPrimaryContainer)
    ChatBubbleStyle.CLASSIC -> TonePair(cs.primary, cs.onPrimary)
    ChatBubbleStyle.TINTED -> TonePair(cs.secondaryContainer, cs.onSecondaryContainer)
    ChatBubbleStyle.WARM -> TonePair(cs.tertiaryContainer, cs.onTertiaryContainer)
}

/** Received bubble colours for [style], taken from [cs]. */
fun ChatBubbleStyle.incomingColors(cs: ColorScheme): TonePair = when (this) {
    ChatBubbleStyle.FLUFFY -> TonePair(cs.surfaceContainerHighest, cs.onSurface)
    ChatBubbleStyle.CLASSIC -> TonePair(cs.surfaceContainerHigh, cs.onSurface)
    ChatBubbleStyle.TINTED -> TonePair(cs.secondaryContainer, cs.onSecondaryContainer)
    ChatBubbleStyle.WARM -> TonePair(cs.tertiaryContainer, cs.onTertiaryContainer)
}

/** Input bar colours for [tone], taken from [cs]. */
fun ChatInputTone.colors(cs: ColorScheme): TonePair = when (this) {
    ChatInputTone.SURFACE -> TonePair(cs.surfaceContainerHigh, cs.onSurface)
    ChatInputTone.PRIMARY -> TonePair(cs.primaryContainer, cs.onPrimaryContainer)
    ChatInputTone.SECONDARY -> TonePair(cs.secondaryContainer, cs.onSecondaryContainer)
    ChatInputTone.TERTIARY -> TonePair(cs.tertiaryContainer, cs.onTertiaryContainer)
}
