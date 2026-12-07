package io.github.lanlacope.rewheel.ui.lazy.pager

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.lazy.LazyItemScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/**
 * Adds a list of [pages].
 *
 * @param items the data list
 * @param key a factory of stable and unique keys representing the page. Using the same key for
 *   multiple pages in the list is not allowed. Type of the key should be saveable via Bundle on
 *   Android. If null is passed the position in the list will represent the key. When you specify
 *   the key the scroll position will be maintained based on the key, which means if you add/remove
 *   pages before the current visible page the page with the given key will be kept as the first
 *   visible one. This can be overridden by calling 'requestScrollTopage' on the 'LazyListState'.
 * @param contentType a factory of the content types for the page. The page compositions of the same
 *   type could be reused more efficiently. Note that null is a valid type and pages of such type
 *   will be considered compatible.
 * @param itemContent the content displayed by a single page
 *
 * @see androidx.compose.foundation.lazy.items
 * @see io.github.lanlacope.rewheel.ui.lazy.pager.LazyPagerScope.pages
 */
inline fun <T> LazyPagerScope.pages(
    items: List<T>,
    noinline key: ((item: T) -> Any)? = null,
    noinline contentType: (item: T) -> Any? = { null },
    crossinline itemContent: @Composable LazyItemScope.(item: T) -> Unit,
) = pages(
    count = items.size,
    key = if (key != null) { index: Int -> key(items[index]) } else null,
    contentType = { index: Int -> contentType(items[index]) }
) {
    Box(modifier = Modifier.fillParentMaxSize()) {
        itemContent(items[it])
    }
}

/**
 * Adds a list of [pages] where the content of a page is aware of its index.
 *
 * @param items the data list
 * @param key a factory of stable and unique keys representing the page. Using the same key for
 *   multiple pages in the list is not allowed. Type of the key should be saveable via Bundle on
 *   Android. If null is passed the position in the list will represent the key. When you specify
 *   the key the scroll position will be maintained based on the key, which means if you add/remove
 *   pages before the current visible page the page with the given key will be kept as the first
 *   visible one. This can be overridden by calling 'requestScrollTopage' on the 'LazyListState'.
 * @param contentType a factory of the content types for the page. The page compositions of the same
 *   type could be reused more efficiently. Note that null is a valid type and pages of such type
 *   will be considered compatible.
 * @param itemContent the content displayed by a single page
 *
 * @see androidx.compose.foundation.lazy.itemsIndexed
 * @see io.github.lanlacope.rewheel.ui.lazy.pager.LazyPagerScope.pages
 */
inline fun <T> LazyPagerScope.pagesIndexed(
    items: List<T>,
    noinline key: ((index: Int, item: T) -> Any)? = null,
    crossinline contentType: (index: Int, item: T) -> Any? = { _, _ -> null },
    crossinline itemContent: @Composable LazyItemScope.(index: Int, item: T) -> Unit,
) = pages(
    count = items.size,
    key = if (key != null) { index: Int -> key(index, items[index]) } else null,
    contentType = { index -> contentType(index, items[index]) }
) {
    Box(modifier = Modifier.fillParentMaxSize()) {
        itemContent(it, items[it])
    }
}

/**
 * Adds an array of [pages].
 *
 * @param items the data array
 * @param key a factory of stable and unique keys representing the page. Using the same key for
 *   multiple pages in the list is not allowed. Type of the key should be saveable via Bundle on
 *   Android. If null is passed the position in the list will represent the key. When you specify
 *   the key the scroll position will be maintained based on the key, which means if you add/remove
 *   pages before the current visible page the page with the given key will be kept as the first
 *   visible one. This can be overridden by calling 'requestScrollTopage' on the 'LazyListState'.
 * @param contentType a factory of the content types for the page. The page compositions of the same
 *   type could be reused more efficiently. Note that null is a valid type and pages of such type
 *   will be considered compatible.
 * @param itemContent the content displayed by a single page
 *
 * @see androidx.compose.foundation.lazy.items
 * @see io.github.lanlacope.rewheel.ui.lazy.pager.LazyPagerScope.pages
 */
inline fun <T> LazyPagerScope.pages(
    items: Array<T>,
    noinline key: ((item: T) -> Any)? = null,
    noinline contentType: (item: T) -> Any? = { null },
    crossinline itemContent: @Composable LazyItemScope.(item: T) -> Unit,
) = pages(
    count = items.size,
    key = if (key != null) { index: Int -> key(items[index]) } else null,
    contentType = { index: Int -> contentType(items[index]) }
) {
    Box(modifier = Modifier.fillParentMaxSize()) {
        itemContent(items[it])
    }
}

/**
 * Adds an array of [pages] where the content of a page is aware of its index.
 *
 * @param items the data array
 * @param key a factory of stable and unique keys representing the page. Using the same key for
 *   multiple pages in the list is not allowed. Type of the key should be saveable via Bundle on
 *   Android. If null is passed the position in the list will represent the key. When you specify
 *   the key the scroll position will be maintained based on the key, which means if you add/remove
 *   pages before the current visible page the page with the given key will be kept as the first
 *   visible one. This can be overridden by calling 'requestScrollTopage' on the 'LazyListState'.
 * @param contentType a factory of the content types for the page. The page compositions of the same
 *   type could be reused more efficiently. Note that null is a valid type and pages of such type
 *   will be considered compatible.
 * @param itemContent the content displayed by a single page
 *
 * @see androidx.compose.foundation.lazy.itemsIndexed
 * @see io.github.lanlacope.rewheel.ui.lazy.pager.LazyPagerScope.pages
 */
inline fun <T> LazyPagerScope.pagesIndexed(
    items: Array<T>,
    noinline key: ((index: Int, item: T) -> Any)? = null,
    crossinline contentType: (index: Int, item: T) -> Any? = { _, _ -> null },
    crossinline itemContent: @Composable LazyItemScope.(index: Int, item: T) -> Unit,
) = pages(
    count = items.size,
    key = if (key != null) { index: Int -> key(index, items[index]) } else null,
    contentType = { index -> contentType(index, items[index]) }
) {
    Box(modifier = Modifier.fillParentMaxSize()) {
        itemContent(it, items[it])
    }
}


/**
 * Adds a list of [pages] with animation.
 *
 * @param items the data list
 * @param key a factory of stable and unique keys representing the page. Using the same key for
 *   multiple pages in the list is not allowed. Type of the key should be saveable via Bundle on
 *   Android. If null is passed the position in the list will represent the key. When you specify
 *   the key the scroll position will be maintained based on the key, which means if you add/remove
 *   pages before the current visible page the page with the given key will be kept as the first
 *   visible one. This can be overridden by calling 'requestScrollTopage' on the 'LazyListState'.
 * @param contentType a factory of the content types for the page. The page compositions of the same
 *   type could be reused more efficiently. Note that null is a valid type and pages of such type
 *   will be considered compatible.
 * @param itemContent the content displayed by a single page
 *
 * @see io.github.lanlacope.rewheel.ui.lazy.animatedItems
 * @see io.github.lanlacope.rewheel.ui.lazy.pager.LazyPagerScope.pages
 */
inline fun <T> LazyPagerScope.animatedPages(
    items: List<T>,
    noinline key: ((item: T) -> Any)? = null,
    noinline contentType: (item: T) -> Any? = { null },
    crossinline itemContent: @Composable LazyItemScope.(item: T) -> Unit,
) = pages(
    count = items.size,
    key = if (key != null) { index: Int -> key(items[index]) } else null,
    contentType = { index: Int -> contentType(items[index]) }
) {
    Box(
        modifier = Modifier
            .animateItem()
            .fillParentMaxSize()
    ) {
        itemContent(items[it])
    }
}

/**
 * Adds a list of [pages] with animation, where the content of a page is aware of its index.
 *
 * @param items the data list
 * @param key a factory of stable and unique keys representing the page. Using the same key for
 *   multiple pages in the list is not allowed. Type of the key should be saveable via Bundle on
 *   Android. If null is passed the position in the list will represent the key. When you specify
 *   the key the scroll position will be maintained based on the key, which means if you add/remove
 *   pages before the current visible page the page with the given key will be kept as the first
 *   visible one. This can be overridden by calling 'requestScrollTopage' on the 'LazyListState'.
 * @param contentType a factory of the content types for the page. The page compositions of the same
 *   type could be reused more efficiently. Note that null is a valid type and pages of such type
 *   will be considered compatible.
 * @param itemContent the content displayed by a single page
 *
 * @see io.github.lanlacope.rewheel.ui.lazy.animatedItemsIndexed
 * @see io.github.lanlacope.rewheel.ui.lazy.pager.LazyPagerScope.pages
 */
inline fun <T> LazyPagerScope.animatedPagesIndexed(
    items: List<T>,
    noinline key: ((index: Int, item: T) -> Any)? = null,
    crossinline contentType: (index: Int, item: T) -> Any? = { _, _ -> null },
    crossinline itemContent: @Composable LazyItemScope.(index: Int, item: T) -> Unit,
) = pages(
    count = items.size,
    key = if (key != null) { index: Int -> key(index, items[index]) } else null,
    contentType = { index -> contentType(index, items[index]) }
) {
    Box(
        modifier = Modifier
            .animateItem()
            .fillParentMaxSize()
    ) {
        itemContent(it, items[it])
    }
}

/**
 * Adds an array of [pages] with animation.
 *
 * @param items the data array
 * @param key a factory of stable and unique keys representing the page. Using the same key for
 *   multiple pages in the list is not allowed. Type of the key should be saveable via Bundle on
 *   Android. If null is passed the position in the list will represent the key. When you specify
 *   the key the scroll position will be maintained based on the key, which means if you add/remove
 *   pages before the current visible page the page with the given key will be kept as the first
 *   visible one. This can be overridden by calling 'requestScrollTopage' on the 'LazyListState'.
 * @param contentType a factory of the content types for the page. The page compositions of the same
 *   type could be reused more efficiently. Note that null is a valid type and pages of such type
 *   will be considered compatible.
 * @param itemContent the content displayed by a single page
 *
 * @see io.github.lanlacope.rewheel.ui.lazy.animatedItems
 * @see io.github.lanlacope.rewheel.ui.lazy.pager.LazyPagerScope.pages
 */
inline fun <T> LazyPagerScope.animatedPages(
    items: Array<T>,
    noinline key: ((item: T) -> Any)? = null,
    noinline contentType: (item: T) -> Any? = { null },
    crossinline itemContent: @Composable LazyItemScope.(item: T) -> Unit,
) = pages(
    count = items.size,
    key = if (key != null) { index: Int -> key(items[index]) } else null,
    contentType = { index: Int -> contentType(items[index]) }
) {
    Box(
        modifier = Modifier
            .animateItem()
            .fillParentMaxSize()
    ) {
        itemContent(items[it])
    }
}

/**
 * Adds an array of [pages] with animation, where the content of a page is aware of its index.
 *
 * @param items the data array
 * @param key a factory of stable and unique keys representing the page. Using the same key for
 *   multiple pages in the list is not allowed. Type of the key should be saveable via Bundle on
 *   Android. If null is passed the position in the list will represent the key. When you specify
 *   the key the scroll position will be maintained based on the key, which means if you add/remove
 *   pages before the current visible page the page with the given key will be kept as the first
 *   visible one. This can be overridden by calling 'requestScrollTopage' on the 'LazyListState'.
 * @param contentType a factory of the content types for the page. The page compositions of the same
 *   type could be reused more efficiently. Note that null is a valid type and pages of such type
 *   will be considered compatible.
 * @param itemContent the content displayed by a single page
 *
 * @see io.github.lanlacope.rewheel.ui.lazy.animatedItemsIndexed
 * @see io.github.lanlacope.rewheel.ui.lazy.pager.LazyPagerScope.pages
 */
inline fun <T> LazyPagerScope.animatedPagesIndexed(
    items: Array<T>,
    noinline key: ((index: Int, item: T) -> Any)? = null,
    crossinline contentType: (index: Int, item: T) -> Any? = { _, _ -> null },
    crossinline itemContent: @Composable LazyItemScope.(index: Int, item: T) -> Unit,
) = pages(
    count = items.size,
    key = if (key != null) { index: Int -> key(index, items[index]) } else null,
    contentType = { index -> contentType(index, items[index]) }
) {
    Box(
        modifier = Modifier
            .animateItem()
            .fillParentMaxSize()
    ) {
        itemContent(it, items[it])
    }
}