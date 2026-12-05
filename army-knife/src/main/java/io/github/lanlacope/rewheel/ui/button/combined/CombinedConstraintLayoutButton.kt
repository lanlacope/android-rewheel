package io.github.lanlacope.rewheel.ui.button.combined

import androidx.compose.animation.core.AnimationSpec
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.constraintlayout.compose.MotionLayout
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.ConstraintLayoutScope
import androidx.constraintlayout.solver.widgets.Optimizer

/**
 * A [ConstraintLayout] with combined-clickable features.
 *
 * @param onClick called when this layout is clicked
 * @param onLongClick will be called when this layout is long-clicked
 * @param onDoubleClick will be called when this layout is  double-clicked
 * @param innerPadding The padding applied between the bounds of the [ConstraintLayout] and layout's children.
 * @param modifier Modifier to apply to this layout node.
 * @param optimizationLevel Optimization flags for ConstraintLayout. The default is
 *   [Optimizer.OPTIMIZATION_STANDARD].
 * @param animateChangesSpec Null by default. Otherwise, ConstraintLayout will animate the layout if
 *   there were any changes on the constraints during recomposition using the given [AnimationSpec].
 *   If there's a change while the layout is still animating, the current animation will complete
 *   before animating to the latest changes. For more control in the animation consider using
 *   [MotionLayout] instead.
 * @param finishedAnimationListener Lambda called whenever an animation due to [animateChangesSpec]
 *   finishes.
 * @param content Content of this layout node.
 *
 * @see androidx.constraintlayout.compose.ConstraintLayout
 * @see androidx.compose.foundation.combinedClickable
 * @see io.github.lanlacope.rewheel.ui.button.ConstraintLayoutButton
 */
@Composable
inline fun CombinedConstraintLayoutButton(
    modifier: Modifier = Modifier,
    noinline onClick: (() -> Unit)? = null,
    noinline onLongClick: (() -> Unit)? = null,
    noinline onDoubleClick: (() -> Unit)? = null,
    innerPadding: PaddingValues = PaddingValues(),
    optimizationLevel: Int = Optimizer.OPTIMIZATION_STANDARD,
    animateChangesSpec: AnimationSpec<Float>? = null,
    noinline finishedAnimationListener: (() -> Unit)? = null,
    crossinline content: @Composable ConstraintLayoutScope.() -> Unit,
) {
    ConstraintLayout(
        modifier = modifier
            .combinedClickable(
                onClick = onClick ?: { },
                onLongClick = onLongClick,
                onDoubleClick = onDoubleClick
            )
            .padding(paddingValues = innerPadding),
        optimizationLevel = optimizationLevel,
        animateChangesSpec = animateChangesSpec,
        finishedAnimationListener = finishedAnimationListener,
        content = content
    )
}