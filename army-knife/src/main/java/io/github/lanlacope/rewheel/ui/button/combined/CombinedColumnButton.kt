package io.github.lanlacope.rewheel.ui.button.combined

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

/**
 * A [Column] with combined-clickable features.
 *
 * @param onClick called when this column is clicked
 * @param onLongClick will be called when this column is long-clicked
 * @param onDoubleClick will be called when this column is  double-clicked
 * @param innerPadding The padding applied between the bounds of the [Column] and layout's children.
 * @param modifier The modifier to be applied to the Column.
 * @param verticalArrangement The vertical arrangement of the layout's children.
 * @param horizontalAlignment The horizontal alignment of the layout's children.
 * @param content The content of the [Column]
 *
 * @see androidx.compose.foundation.layout.Column
 * @see androidx.compose.foundation.combinedClickable
 * @see io.github.lanlacope.rewheel.ui.button.ColumnButton
 */
@Composable
inline fun CombinedColumnButton(
    modifier: Modifier = Modifier,
    noinline onClick: (() -> Unit)? = null,
    noinline onLongClick: (() -> Unit)? = null,
    noinline onDoubleClick: (() -> Unit)? = null,
    innerPadding: PaddingValues = PaddingValues(),
    verticalArrangement: Arrangement.Vertical = Arrangement.Top,
    horizontalAlignment: Alignment.Horizontal = Alignment.Start,
    content: @Composable ColumnScope.() -> Unit,
) {
    Column(
        modifier = modifier
            .combinedClickable(
                onClick = onClick ?: { },
                onLongClick = onLongClick,
                onDoubleClick = onDoubleClick
            )
            .padding(paddingValues = innerPadding),

        verticalArrangement = verticalArrangement,
        horizontalAlignment = horizontalAlignment,
        content = content
    )
}