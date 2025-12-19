package com.xt.baseproject.presentation.component

import androidx.compose.foundation.MarqueeAnimationMode
import androidx.compose.foundation.MarqueeSpacing
import androidx.compose.foundation.basicMarquee
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * A highly reusable text component that automatically scrolls (marquees)
 * when the content exceeds the available width.
 *
 * Updated to match the specific [Modifier.basicMarquee] signature provided.
 *
 * @param text The text content to display.
 * @param modifier The modifier to be applied to the Text layout.
 * @param style Style configuration for the text such as font family, weight, etc.
 * @param color The color to be applied to the text.
 * @param textAlign The alignment of the text within the lines of the paragraph.
 * @param iterations The number of times to animate the marquee. [Int.MAX_VALUE] for infinite.
 * @param spacingDp The spacing between the end of the text and the start of the text in the next cycle.
 * @param velocity The speed of the animation in Dp per second.
 * @param repeatDelayMillis The delay in milliseconds before the animation repeats.
 * @param animationMode Defines when the animation should occur (e.g., [MarqueeAnimationMode.Immediately]).
 */
@Composable
fun MarqueeText(
    text: String,
    modifier: Modifier = Modifier,
    style: TextStyle = LocalTextStyle.current,
    color: Color = Color.Unspecified,
    textAlign: TextAlign? = null,
    iterations: Int = Int.MAX_VALUE,
    spacingDp: Dp = 30.dp,
    velocity: Dp = 30.dp,
    repeatDelayMillis: Int = 1200,
    animationMode: MarqueeAnimationMode = MarqueeAnimationMode.Immediately
) {
    Text(
        text = text,
        modifier = modifier
            .basicMarquee(
                iterations = iterations,
                animationMode = animationMode,
                repeatDelayMillis = repeatDelayMillis,
                initialDelayMillis = if (animationMode == MarqueeAnimationMode.Immediately) repeatDelayMillis else 0,
                spacing = MarqueeSpacing(spacingDp),
                velocity = velocity
            ),
        style = style,
        color = color,
        textAlign = textAlign,
        maxLines = 1, // Marquee requires single line to make sense horizontally
        softWrap = false // Disable wrapping to force overflow for marquee logic
    )
}
