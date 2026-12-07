package io.github.lanlacope.rewheel.ui.busy

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.gestures.FlingBehavior
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyScopeMarker
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import io.github.lanlacope.rewheel.ui.lazy.pager.LazyHorizontalPager
import io.github.lanlacope.rewheel.ui.lazy.pager.LazyPagerScope
import io.github.lanlacope.rewheel.ui.lazy.pager.LazyVerticalPager

// TODO: stateの対応
// TODO: スクロールの対応

/**
 * @param modifier Modifier to be applied for the inner layout
 * @param state State controlling the scroll position
 * @param contentPadding The inner padding to be added for the whole content(not for each individual item)
 * @param reverseLayout reverse the direction of scrolling and layout
 * @param isVertical The layout orientation of the list
 * @param flingBehavior fling behavior to be used for flinging
 * @param userScrollEnabled Whether scrolling via the user gestures is allowed.
 * @param beyondBoundsItemCount Number of items to layout before and after the visible items
 * @param horizontalAlignment The alignment to align items horizontally. Required when isVertical is true
 * @param verticalArrangement The vertical arrangement for items. Required when isVertical is true
 * @param verticalAlignment The alignment to align items vertically. Required when isVertical is false
 * @param horizontalArrangement The horizontal arrangement for items. Required when isVertical is false
 * @param content The content of the list
 *
 * @see androidx.compose.foundation.lazy.LazyList
 */
@Composable
internal fun BusyList(
    modifier: Modifier,
    // state: LazyListState = rememberLazyListState(),
    contentPadding: PaddingValues,
    reverseLayout: Boolean,
    isVertical: Boolean,
    flingBehavior: FlingBehavior,
    userScrollEnabled: Boolean,
    beyondBoundsItemCount: Int = 0,
    horizontalAlignment: Alignment.Horizontal = Alignment.Start,
    verticalArrangement: Arrangement.Vertical = Arrangement.Top,
    verticalAlignment: Alignment.Vertical = Alignment.Top,
    horizontalArrangement: Arrangement.Horizontal = Arrangement.Start,
    content: BusyListScope.() -> Unit,
) {
    val scope = remember { BusyListScopeImpl() }
    scope.items.clear()
    scope.content()

    Box(modifier = modifier) {
        if (isVertical) {
            Column(
                modifier = Modifier
                    .then(
                        if (userScrollEnabled) Modifier.verticalScroll(rememberScrollState()) // TODO
                        else Modifier
                    ),
                verticalArrangement = verticalArrangement,
                horizontalAlignment = horizontalAlignment
            ) {
                if (!reverseLayout) {
                    for (itemContent in scope.items) {
                        Box(
                            modifier = Modifier.padding(contentPadding)
                        ) {
                            itemContent(BusyItemScopeImpl())
                        }
                    }
                } else {
                    for (itemContent in scope.items.reversed()) {
                        Box(modifier = Modifier.padding(contentPadding)) {
                            itemContent(BusyItemScopeImpl())
                        }
                    }
                }
            }
        } else {
            Row(
                modifier = Modifier
                    .then(
                        if (userScrollEnabled) Modifier.horizontalScroll(rememberScrollState()) // TODO
                        else Modifier
                    ),
                horizontalArrangement = horizontalArrangement,
                verticalAlignment = verticalAlignment
            ) {
                if (!reverseLayout) {
                    for (itemContent in scope.items) {
                        Box(modifier = Modifier.padding(contentPadding)) {
                            itemContent(BusyItemScopeImpl())
                        }
                    }
                } else {
                    for (itemContent in scope.items.reversed()) {
                        Box(modifier = Modifier.padding(contentPadding)) {
                            itemContent(BusyItemScopeImpl())
                        }
                    }
                }
            }
        }
    }
}

/**
 * Receiver scope which is used by [BusyColumn] and [BusyRow].
 * @see androidx.compose.foundation.lazy.LazyListScope
 * @see io.github.lanlacope.rewheel.ui.busy.BusyListScopeImpl
 */
@LazyScopeMarker
// @JvmDefaultWithCompatibility
interface BusyListScope {

    /**
     * Adds a single item.
     *
     * @param key a stable and unique key representing the item. Using the same key for multiple
     *   items in the list is not allowed. Type of the key should be saveable via Bundle on Android.
     *   If null is passed the position in the list will represent the key. When you specify the key
     *   the scroll position will be maintained based on the key, which means if you add/remove
     *   items before the current visible item the item with the given key will be kept as the first
     *   visible one. This can be overridden by calling 'requestScrollToItem' on the
     *   'LazyListState'.
     * @param contentType the type of the content of this item. The item compositions of the same
     *   type could be reused more efficiently. Note that null is a valid type and items of such
     *   type will be considered compatible.
     * @param content the content of the item
     *
     * @see androidx.compose.foundation.lazy.LazyListScope.item
     * @see io.github.lanlacope.rewheel.ui.busy.BusyListScopeImpl.item
     */
    fun item(
        key: Any? = null,
        contentType: Any? = null,
        content: @Composable BusyItemScope.() -> Unit,
    ) {
        error("The method is not implemented")
    }

    /**
     * Adds a [count] of items.
     *
     * @param count the items count
     * @param key a factory of stable and unique keys representing the item. Using the same key for
     *   multiple items in the list is not allowed. Type of the key should be saveable via Bundle on
     *   Android. If null is passed the position in the list will represent the key. When you
     *   specify the key the scroll position will be maintained based on the key, which means if you
     *   add/remove items before the current visible item the item with the given key will be kept
     *   as the first visible one. This can be overridden by calling 'requestScrollToItem' on the
     *   'LazyListState'.
     * @param contentType a factory of the content types for the item. The item compositions of the
     *   same type could be reused more efficiently. Note that null is a valid type and items of
     *   such type will be considered compatible.
     * @param itemContent the content displayed by a single item
     *
     * @see androidx.compose.foundation.lazy.LazyListScope.items
     * @see io.github.lanlacope.rewheel.ui.busy.BusyListScopeImpl.items
     */
    fun items(
        count: Int,
        key: ((index: Int) -> Any)? = null,
        contentType: (index: Int) -> Any? = { null },
        itemContent: @Composable BusyItemScope.(index: Int) -> Unit,
    ) {
        error("The method is not implemented")
    }

    @Deprecated("This feature is not implemented yet", level = DeprecationLevel.ERROR)
    @ExperimentalFoundationApi
    fun stickyHeader(
        key: Any? = null,
        contentType: Any? = null,
        content: @Composable BusyItemScope.() -> Unit,
    )
}

/**
 * A basic implementation of [BusyListScope]
 */
@Stable
internal class BusyListScopeImpl : BusyListScope {

    /** Holder */
    val items = mutableListOf<@Composable BusyItemScope.() -> Unit>()

    /**
     * A basic implementation of [BusyListScope.item]
     */
    override fun item(
        key: Any?,
        contentType: Any?,
        content: @Composable BusyItemScope.() -> Unit,
    ) {
        items.add(content)
    }

    /**
     * A basic implementation of [BusyListScope.items]
     */
    override fun items(
        count: Int,
        key: ((index: Int) -> Any)?,
        contentType: (index: Int) -> Any?,
        itemContent: @Composable BusyItemScope.(index: Int) -> Unit,
    ) {
        for (i in 0 until count) {
            items.add { itemContent(i) }
        }
    }

    @Deprecated("This feature is not implemented yet", level = DeprecationLevel.ERROR)
    @ExperimentalFoundationApi
    override fun stickyHeader(
        key: Any?,
        contentType: Any?,
        content: @Composable() (BusyItemScope.() -> Unit),
    ) {
        error("The method is not implemented")
    }
}
