package io.github.lanlacope.rewheel.ui.lazy.pager

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * The vertically scrolling list that only composes and lays out the currently visible pages. The
 * [content] block defines a DSL which allows you to emit pages of different types. For example you
 * can use [LazyPagerScope.page] to add a single page and [LazyPagerScope.pages] to add a list of
 * pages.
 *
 * @param modifier the modifier to apply to this layout.
 * @param state the state object to be used to control or observe the pager's state.
 * @param contentPadding a padding around the whole content. This will add padding for the. content
 *   after it has been clipped, which is not possible via [modifier] param. You can use it to add a
 *   padding before the first page or after the last one. If you want to add a spacing between each
 *   page use [verticalArrangement].
 * @param loadSidePage load side page
 * @param reverseLayout reverse the direction of scrolling and layout. When `true`, pages are laid
 *   out in the reverse order and [LazyListState.firstVisibleItemIndex] == 0 means that column is
 *   scrolled to the bottom. Note that [reverseLayout] does not change the behavior of
 *   [verticalArrangement], e.g. with [Arrangement.Top] (top) 123### (bottom) becomes (top) 321###
 *   (bottom).
 * @param verticalArrangement The vertical arrangement of the layout's children. This allows to add
 *   a spacing between pages and specify the arrangement of the pages when we have not enough of
 *   them to fill the whole minimum size.
 * @param horizontalAlignment the horizontal alignment applied to the pages.
 * @param userScrollEnabled whether the scrolling via the user gestures or accessibility actions is
 *   allowed. You can still scroll programmatically using the state even when it is disabled
 * @param loadSidePage whether to load pages adjacent to the visible pages. When `false`,
 *   content padding prevents adjacent pages from being loaded.
 * @param content a block which describes the content. Inside this block you can use methods like
 *   [LazyPagerScope.page] to add a single page or [LazyPagerScope.pages] to add a list of pages.
 *
 * @see androidx.compose.foundation.lazy.LazyColumn
 * @see androidx.compose.foundation.pager.VerticalPager
 */
@Composable
fun LazyVerticalPager(
    modifier: Modifier = Modifier,
    state: LazyListState = rememberLazyListState(),
    contentPadding: PaddingValues = PaddingValues(all = 0.dp),
    userScrollEnabled: Boolean = true,
    loadSidePage: Boolean = true,
    reverseLayout: Boolean = false,
    verticalArrangement: Arrangement.Vertical =
        if (loadSidePage) Arrangement.spacedBy(10.dp) else Arrangement.Center,
    horizontalAlignment: Alignment.Horizontal = Alignment.Start,
    content: LazyPagerScope.() -> Unit,
) {
    LazyPager(
        modifier = modifier,
        state = state,
        contentPadding = contentPadding,
        isVertical = true,
        userScrollEnabled = userScrollEnabled,
        reverseLayout = reverseLayout,
        horizontalAlignment = horizontalAlignment,
        verticalArrangement = verticalArrangement,
        content = content
    )
}