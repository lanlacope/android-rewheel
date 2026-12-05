package io.github.lanlacope.rewheel.ui.button.combined

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.combinedClickable
import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

/**
 * A [Box] with combined-clickable features.
 *
 * @param onClick called when this box is clicked
 * @param onLongClick will be called when this box is long-clicked
 * @param onDoubleClick will be called when this box is  double-clicked
 * @param innerPadding The padding applied between the bounds of the [Box] and layout's children.
 * @param modifier The modifier to be applied to the layout.
 * @param contentAlignment The default alignment inside the Box.
 * @param propagateMinConstraints Whether the incoming min constraints should be passed to content.
 * @param content The content of the [Box].
 *
 * @see androidx.compose.foundation.layout.Box
 * @see androidx.compose.foundation.combinedClickable
 * @see io.github.lanlacope.rewheel.ui.button.BoxButton
 */
@Composable
inline fun CombinedBoxButton(
    modifier: Modifier = Modifier,
    noinline onClick: (() -> Unit)? = null,
    noinline onLongClick: (() -> Unit)? = null,
    noinline onDoubleClick: (() -> Unit)? = null,
    innerPadding: PaddingValues = PaddingValues(),
    contentAlignment: Alignment = Alignment.TopStart,
    propagateMinConstraints: Boolean = false,
    content: @Composable BoxScope.() -> Unit,
) {
    Box(
        modifier = modifier
            .combinedClickable(
                onClick = onClick ?: { },
                onLongClick = onLongClick,
                onDoubleClick = onDoubleClick
            )
            .padding(paddingValues = innerPadding),
        contentAlignment = contentAlignment,
        propagateMinConstraints = propagateMinConstraints,
        content = content
    )
}

/**
 * A [Box] with no content that can participate in layout, and with clickable features.
 *
 * @param onClick called when this box is clicked
 * @param onLongClick will be called when this box is long-clicked
 * @param onDoubleClick will be called when this box is  double-clicked
 * @param modifier The modifier to be applied to the layout.
 *
 * @see androidx.compose.foundation.layout.Box
 * @see androidx.compose.foundation.combinedClickable
 * @see io.github.lanlacope.rewheel.ui.button.BoxButton
 */
@Composable
fun CombinedBoxButton(
    onClick: (() -> Unit)? = null,
    onLongClick: (() -> Unit)? = null,
    onDoubleClick: (() -> Unit)? = null,
    modifier: Modifier,
) {
    Box(
        modifier = modifier
            .combinedClickable(
                onClick = onClick ?: { },
                onLongClick = onLongClick,
                onDoubleClick = onDoubleClick
            )
    )
}