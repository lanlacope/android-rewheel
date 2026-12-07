package io.github.lanlacope.rewheel.ui.lazy.pager

import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.DecayAnimationSpec
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.VisibilityThreshold
import androidx.compose.animation.core.exponentialDecay
import androidx.compose.animation.core.spring
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.gestures.FlingBehavior
import androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider
import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.gestures.snapping.snapFlingBehavior
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyItemScope
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection

/**
 * @param modifier Modifier to be applied for the inner layout
 * @param state State controlling the scroll position
 * @param contentPadding The inner padding to be added for the whole content(not for each individual page)
 * @param reverseLayout reverse the direction of scrolling and layout
 * @param isVertical The layout orientation of the list
 * @param userScrollEnabled Whether scrolling via the user gestures is allowed.
 * @param horizontalAlignment The alignment to align items horizontally. Required when isVertical is true
 * @param verticalArrangement The vertical arrangement for items. Required when isVertical is true
 * @param verticalAlignment The alignment to align items vertically. Required when isVertical is false
 * @param horizontalArrangement The horizontal arrangement for items. Required when isVertical is false
 * @param content The content of the list
 *
 * @see androidx.compose.foundation.lazy.LazyList
 * @see androidx.compose.foundation.pager.Pager
 */
@Composable
internal fun LazyPager(
    modifier: Modifier,
    state: LazyListState,
    contentPadding: PaddingValues,
    reverseLayout: Boolean,
    isVertical: Boolean,
    userScrollEnabled: Boolean,
    horizontalAlignment: Alignment.Horizontal = Alignment.Start,
    verticalArrangement: Arrangement.Vertical = Arrangement.Top,
    verticalAlignment: Alignment.Vertical = Alignment.Top,
    horizontalArrangement: Arrangement.Horizontal = Arrangement.Start,
    content: LazyPagerScope.() -> Unit,
) {
    val flingBehavior = rememberLazyPagerFlingBehavior(state = state)

    if (isVertical) {
        LazyColumn(
            modifier = modifier.fillMaxSize(),
            state = state,
            contentPadding = contentPadding,
            reverseLayout = reverseLayout,
            horizontalAlignment = horizontalAlignment,
            verticalArrangement = verticalArrangement,
            flingBehavior = flingBehavior,
            userScrollEnabled = userScrollEnabled
        ) {
            content(LazyPagerScopeImpl(this))
        }
    } else {
        LazyRow(
            modifier = modifier.fillMaxSize(),
            state = state,
            contentPadding = contentPadding,
            reverseLayout = reverseLayout,
            verticalAlignment = verticalAlignment,
            horizontalArrangement = horizontalArrangement,
            flingBehavior = flingBehavior,
            userScrollEnabled = userScrollEnabled
        ) {
            content(LazyPagerScopeImpl(this))
        }
    }
}

/**
 * Receiver scope which is used by [LazyVerticalPager] and [LazyHorizontalPager].
 * @see androidx.compose.foundation.lazy.LazyListScope
 * @see io.github.lanlacope.rewheel.ui.lazy.pager.LazyPagerScopeImpl
 */
interface LazyPagerScope {

    /**
     * Adds a single page.
     *
     * @param key a stable and unique key representing the page. Using the same key for multiple
     *   pages in the list is not allowed. Type of the key should be saveable via Bundle on Android.
     *   If null is passed the position in the list will represent the key. When you specify the key
     *   the scroll position will be maintained based on the key, which means if you add/remove
     *   pages before the current visible page the page with the given key will be kept as the first
     *   visible one. This can be overridden by calling 'requestScrollTopage' on the
     *   'LazyListState'.
     * @param contentType the type of the content of this page. The page compositions of the same
     *   type could be reused more efficiently. Note that null is a valid type and pages of such
     *   type will be considered compatible.
     * @param content the content of the page
     *
     * @see androidx.compose.foundation.lazy.LazyListScope.item
     * @see io.github.lanlacope.rewheel.ui.lazy.pager.LazyPagerScopeImpl.page
     */
    fun page(
        key: Any?,
        contentType: Any?,
        content: @Composable() (LazyItemScope.() -> Unit),
    ) {
        error("The method is not implemented")
    }

    /**
     * Adds a [count] of pages.
     *
     * @param count the pages count
     * @param key a factory of stable and unique keys representing the page. Using the same key for
     *   multiple pages in the list is not allowed. Type of the key should be saveable via Bundle on
     *   Android. If null is passed the position in the list will represent the key. When you
     *   specify the key the scroll position will be maintained based on the key, which means if you
     *   add/remove pages before the current visible page the page with the given key will be kept
     *   as the first visible one. This can be overridden by calling 'requestScrollTopage' on the
     *   'LazyListState'.
     * @param contentType a factory of the content types for the page. The page compositions of the
     *   same type could be reused more efficiently. Note that null is a valid type and pages of
     *   such type will be considered compatible.
     * @param itemContent the content displayed by a single page
     *
     * @see androidx.compose.foundation.lazy.LazyListScope.items
     * @see io.github.lanlacope.rewheel.ui.lazy.pager.LazyPagerScopeImpl.pages
     */
    fun pages(
        count: Int,
        key: ((index: Int) -> Any)?,
        contentType: (index: Int) -> Any?,
        itemContent: @Composable() (LazyItemScope.(index: Int) -> Unit),
    ) {
        error("The method is not implemented")
    }

    @Deprecated("This feature is not implemented yet", level = DeprecationLevel.ERROR)
    @ExperimentalFoundationApi
    fun stickyHeader(
        key: Any?,
        contentType: Any?,
        content: @Composable() (LazyItemScope.() -> Unit),
    )
}

/**
 * A basic implementation of [LazyPagerScope]
 */
internal class LazyPagerScopeImpl(
    private val lazyListScope: LazyListScope,
) : LazyPagerScope, LazyListScope by lazyListScope {

    /** A basic implementation of [LazyPagerScope.page] */
    override fun page(
        key: Any?,
        contentType: Any?,
        content: @Composable LazyItemScope.() -> Unit,
    ) {
        lazyListScope.item(key, contentType, content)
    }

    /** A basic implementation of [LazyPagerScope.pages] */
    override fun pages(
        count: Int,
        key: ((index: Int) -> Any)?,
        contentType: (index: Int) -> Any?,
        itemContent: @Composable() (LazyItemScope.(index: Int) -> Unit),
    ) {
        lazyListScope.items(count, key, contentType, itemContent)
    }

    @Deprecated("This feature is not implemented yet", level = DeprecationLevel.ERROR)
    @ExperimentalFoundationApi
    override fun stickyHeader(
        key: Any?,
        contentType: Any?,
        content: @Composable() (LazyItemScope.() -> Unit),
    ) {
        error("The method is not implemented")
    }
}

/**
 * Helper method to control scrolling page in the [LazyPager]
 * @see androidx.compose.foundation.pager.PagerDefaults.flingBehavior
 */
@Composable
internal fun rememberLazyPagerFlingBehavior(
    state: LazyListState,
    decayAnimationSpec: DecayAnimationSpec<Float> = remember {
        exponentialDecay(frictionMultiplier = 20.0f)
    },
    snapAnimationSpec: AnimationSpec<Float> = spring(
        stiffness = Spring.StiffnessLow,
        visibilityThreshold = Int.VisibilityThreshold.toFloat()
    ),
): FlingBehavior {
    val density = LocalDensity.current
    val layoutDirection = LocalLayoutDirection.current

    return remember(state, decayAnimationSpec, snapAnimationSpec, density, layoutDirection) {
        val snapLayoutInfoProvider = SnapLayoutInfoProvider(
            lazyListState = state,
            snapPosition = SnapPosition.Start
        )

        snapFlingBehavior(
            snapLayoutInfoProvider = snapLayoutInfoProvider,
            decayAnimationSpec = decayAnimationSpec,
            snapAnimationSpec = snapAnimationSpec
        )
    }
}