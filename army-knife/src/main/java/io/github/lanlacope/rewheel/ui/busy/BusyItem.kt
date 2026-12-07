package io.github.lanlacope.rewheel.ui.busy

import androidx.annotation.FloatRange
import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.VisibilityThreshold
import androidx.compose.animation.core.spring
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.LazyScopeMarker
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.IntOffset
import io.github.lanlacope.rewheel.ui.button.BoxButton

/**
 * Adds a list of items.
 *
 * @param items the data list
 * @param key a factory of stable and unique keys representing the item. Using the same key for
 *   multiple items in the list is not allowed. Type of the key should be saveable via Bundle on
 *   Android. If null is passed the position in the list will represent the key. When you specify
 *   the key the scroll position will be maintained based on the key, which means if you add/remove
 *   items before the current visible item the item with the given key will be kept as the first
 *   visible one. This can be overridden by calling 'requestScrollToItem' on the 'LazyListState'.
 * @param contentType a factory of the content types for the item. The item compositions of the same
 *   type could be reused more efficiently. Note that null is a valid type and items of such type
 *   will be considered compatible.
 * @param itemContent the content displayed by a single item
 *
 * @see androidx.compose.foundation.lazy.items
 */
inline fun <T> BusyListScope.items(
    items: List<T>,
    noinline key: ((item: T) -> Any)? = null,
    noinline contentType: (item: T) -> Any? = { null },
    crossinline itemContent: @Composable BusyItemScope.(item: T) -> Unit,
) = items(
    count = items.size,
    key = if (key != null) { index: Int -> key(items[index]) } else null,
    contentType = { index: Int -> contentType(items[index]) }
) {
    itemContent(items[it])
}

/**
 * Adds a list of items where the content of an item is aware of its index.
 *
 * @param items the data list
 * @param key a factory of stable and unique keys representing the item. Using the same key for
 *   multiple items in the list is not allowed. Type of the key should be saveable via Bundle on
 *   Android. If null is passed the position in the list will represent the key. When you specify
 *   the key the scroll position will be maintained based on the key, which means if you add/remove
 *   items before the current visible item the item with the given key will be kept as the first
 *   visible one. This can be overridden by calling 'requestScrollToItem' on the 'LazyListState'.
 * @param contentType a factory of the content types for the item. The item compositions of the same
 *   type could be reused more efficiently. Note that null is a valid type and items of such type
 *   will be considered compatible.
 * @param itemContent the content displayed by a single item
 *
 * @see androidx.compose.foundation.lazy.itemsIndexed
 */
inline fun <T> BusyListScope.itemsIndexed(
    items: List<T>,
    noinline key: ((index: Int, item: T) -> Any)? = null,
    crossinline contentType: (index: Int, item: T) -> Any? = { _, _ -> null },
    crossinline itemContent: @Composable BusyItemScope.(index: Int, item: T) -> Unit,
) = items(
    count = items.size,
    key = if (key != null) { index: Int -> key(index, items[index]) } else null,
    contentType = { index -> contentType(index, items[index]) }
) {
    itemContent(it, items[it])
}

/**
 * Adds an array of items.
 *
 * @param items the data array
 * @param key a factory of stable and unique keys representing the item. Using the same key for
 *   multiple items in the list is not allowed. Type of the key should be saveable via Bundle on
 *   Android. If null is passed the position in the list will represent the key. When you specify
 *   the key the scroll position will be maintained based on the key, which means if you add/remove
 *   items before the current visible item the item with the given key will be kept as the first
 *   visible one. This can be overridden by calling 'requestScrollToItem' on the 'LazyListState'.
 * @param contentType a factory of the content types for the item. The item compositions of the same
 *   type could be reused more efficiently. Note that null is a valid type and items of such type
 *   will be considered compatible.
 * @param itemContent the content displayed by a single item
 *
 * @see androidx.compose.foundation.lazy.items
 */
inline fun <T> BusyListScope.items(
    items: Array<T>,
    noinline key: ((item: T) -> Any)? = null,
    noinline contentType: (item: T) -> Any? = { null },
    crossinline itemContent: @Composable BusyItemScope.(item: T) -> Unit,
) = items(
    count = items.size,
    key = if (key != null) { index: Int -> key(items[index]) } else null,
    contentType = { index: Int -> contentType(items[index]) }
) {
    itemContent(items[it])
}

/**
 * Adds an array of items where the content of an item is aware of its index.
 *
 * @param items the data array
 * @param key a factory of stable and unique keys representing the item. Using the same key for
 *   multiple items in the list is not allowed. Type of the key should be saveable via Bundle on
 *   Android. If null is passed the position in the list will represent the key. When you specify
 *   the key the scroll position will be maintained based on the key, which means if you add/remove
 *   items before the current visible item the item with the given key will be kept as the first
 *   visible one. This can be overridden by calling 'requestScrollToItem' on the 'LazyListState'.
 * @param contentType a factory of the content types for the item. The item compositions of the same
 *   type could be reused more efficiently. Note that null is a valid type and items of such type
 *   will be considered compatible.
 * @param itemContent the content displayed by a single item
 *
 * @see androidx.compose.foundation.lazy.itemsIndexed
 */
inline fun <T> BusyListScope.itemsIndexed(
    items: Array<T>,
    noinline key: ((index: Int, item: T) -> Any)? = null,
    crossinline contentType: (index: Int, item: T) -> Any? = { _, _ -> null },
    crossinline itemContent: @Composable BusyItemScope.(index: Int, item: T) -> Unit,
) = items(
    count = items.size,
    key = if (key != null) { index: Int -> key(index, items[index]) } else null,
    contentType = { index -> contentType(index, items[index]) }
) {
    itemContent(it, items[it])
}


/**
 * Adds a list of [items] with clickable features.
 *
 * @param onClick the callback to be called when a list item is clicked.
 * @param items the data list
 * @param key a factory of stable and unique keys representing the item. Using the same key for
 *   multiple items in the list is not allowed. Type of the key should be saveable via Bundle on
 *   Android. If null is passed the position in the list will represent the key. When you specify
 *   the key the scroll position will be maintained based on the key, which means if you add/remove
 *   items before the current visible item the item with the given key will be kept as the first
 *   visible one. This can be overridden by calling 'requestScrollToItem' on the 'LazyListState'.
 * @param contentType a factory of the content types for the item. The item compositions of the same
 *   type could be reused more efficiently. Note that null is a valid type and items of such type
 *   will be considered compatible.
 * @param itemContent the content displayed by a single item
 *
 * @see androidx.compose.foundation.lazy.items
 * @see androidx.compose.foundation.clickable
 */
inline fun <T> BusyListScope.items(
    items: List<T>,
    crossinline onClick: ((item: T) -> Unit),
    noinline key: ((item: T) -> Any)? = null,
    noinline contentType: (item: T) -> Any? = { null },
    crossinline itemContent: @Composable BusyItemScope.(item: T) -> Unit,
) = items(
    count = items.size,
    key = if (key != null) { index: Int -> key(items[index]) } else null,
    contentType = { index: Int -> contentType(items[index]) }
) {
    BoxButton(onClick = { onClick(items[it]) }) {
        itemContent(items[it])
    }
}

/**
 * Adds a list of [items] with clickable features, where the content of an item is aware of its index.
 *
 * @param onClick the callback to be called when a list item is clicked.
 * @param items the data list
 * @param key a factory of stable and unique keys representing the item. Using the same key for
 *   multiple items in the list is not allowed. Type of the key should be saveable via Bundle on
 *   Android. If null is passed the position in the list will represent the key. When you specify
 *   the key the scroll position will be maintained based on the key, which means if you add/remove
 *   items before the current visible item the item with the given key will be kept as the first
 *   visible one. This can be overridden by calling 'requestScrollToItem' on the 'LazyListState'.
 * @param contentType a factory of the content types for the item. The item compositions of the same
 *   type could be reused more efficiently. Note that null is a valid type and items of such type
 *   will be considered compatible.
 * @param itemContent the content displayed by a single item
 *
 * @see androidx.compose.foundation.lazy.itemsIndexed
 * @see androidx.compose.foundation.clickable
 */
inline fun <T> BusyListScope.itemsIndexed(
    items: List<T>,
    crossinline onClick: ((index: Int, item: T) -> Unit),
    noinline key: ((index: Int, item: T) -> Any)? = null,
    crossinline contentType: (index: Int, item: T) -> Any? = { _, _ -> null },
    crossinline itemContent: @Composable BusyItemScope.(index: Int, item: T) -> Unit,
) = items(
    count = items.size,
    key = if (key != null) { index: Int -> key(index, items[index]) } else null,
    contentType = { index -> contentType(index, items[index]) }
) {
    BoxButton(onClick = { onClick(it, items[it]) }) {
        itemContent(it, items[it])
    }
}

/**
 * Adds an array of [items] with clickable features.
 *
 * @param onClick the callback to be called when a list item is clicked.
 * @param items the data array
 * @param key a factory of stable and unique keys representing the item. Using the same key for
 *   multiple items in the list is not allowed. Type of the key should be saveable via Bundle on
 *   Android. If null is passed the position in the list will represent the key. When you specify
 *   the key the scroll position will be maintained based on the key, which means if you add/remove
 *   items before the current visible item the item with the given key will be kept as the first
 *   visible one. This can be overridden by calling 'requestScrollToItem' on the 'LazyListState'.
 * @param contentType a factory of the content types for the item. The item compositions of the same
 *   type could be reused more efficiently. Note that null is a valid type and items of such type
 *   will be considered compatible.
 * @param itemContent the content displayed by a single item
 *
 * @see androidx.compose.foundation.lazy.items
 * @see androidx.compose.foundation.clickable
 */
inline fun <T> BusyListScope.items(
    items: Array<T>,
    crossinline onClick: ((item: T) -> Unit),
    noinline key: ((item: T) -> Any)? = null,
    noinline contentType: (item: T) -> Any? = { null },
    crossinline itemContent: @Composable BusyItemScope.(item: T) -> Unit,
) = items(
    count = items.size,
    key = if (key != null) { index: Int -> key(items[index]) } else null,
    contentType = { index: Int -> contentType(items[index]) }
) {
    BoxButton(onClick = { onClick(items[it]) }) {
        itemContent(items[it])
    }
}

/**
 * Adds an array of [items] with clickable features, where the content of an item is aware of its index.
 *
 * @param onClick the callback to be called when a list item is clicked.
 * @param items the data array
 * @param key a factory of stable and unique keys representing the item. Using the same key for
 *   multiple items in the list is not allowed. Type of the key should be saveable via Bundle on
 *   Android. If null is passed the position in the list will represent the key. When you specify
 *   the key the scroll position will be maintained based on the key, which means if you add/remove
 *   items before the current visible item the item with the given key will be kept as the first
 *   visible one. This can be overridden by calling 'requestScrollToItem' on the 'LazyListState'.
 * @param contentType a factory of the content types for the item. The item compositions of the same
 *   type could be reused more efficiently. Note that null is a valid type and items of such type
 *   will be considered compatible.
 * @param itemContent the content displayed by a single item
 *
 * @see androidx.compose.foundation.lazy.itemsIndexed
 * @see androidx.compose.foundation.clickable
 */
inline fun <T> BusyListScope.itemsIndexed(
    items: Array<T>,
    crossinline onClick: ((index: Int, item: T) -> Unit),
    noinline key: ((index: Int, item: T) -> Any)? = null,
    crossinline contentType: (index: Int, item: T) -> Any? = { _, _ -> null },
    crossinline itemContent: @Composable BusyItemScope.(index: Int, item: T) -> Unit,
) = items(
    count = items.size,
    key = if (key != null) { index: Int -> key(index, items[index]) } else null,
    contentType = { index -> contentType(index, items[index]) }
) {
    BoxButton(onClick = { onClick(it, items[it]) }) {
        itemContent(it, items[it])
    }
}

/**
 * Adds a list of [items] with animation.
 *
 * @param items the data list
 * @param key a factory of stable and unique keys representing the item. Using the same key for
 *   multiple items in the list is not allowed. Type of the key should be saveable via Bundle on
 *   Android. If null is passed the position in the list will represent the key. When you specify
 *   the key the scroll position will be maintained based on the key, which means if you add/remove
 *   items before the current visible item the item with the given key will be kept as the first
 *   visible one. This can be overridden by calling 'requestScrollToItem' on the 'LazyListState'.
 * @param contentType a factory of the content types for the item. The item compositions of the same
 *   type could be reused more efficiently. Note that null is a valid type and items of such type
 *   will be considered compatible.
 * @param itemContent the content displayed by a single item
 *
 * @see androidx.compose.foundation.lazy.items
 * @see io.github.lanlacope.rewheel.ui.busy.BusyItemScope.animateItem
 */
inline fun <T> BusyListScope.animatedItems(
    items: List<T>,
    noinline key: ((item: T) -> Any)? = null,
    noinline contentType: (item: T) -> Any? = { null },
    crossinline itemContent: @Composable BusyItemScope.(item: T) -> Unit,
) = items(
    count = items.size,
    key = if (key != null) { index: Int -> key(items[index]) } else null,
    contentType = { index: Int -> contentType(items[index]) }
) {
    Box(modifier = Modifier.animateItem()) {
        itemContent(items[it])
    }
}

/**
 * Adds a list of [items] with animation, where the content of an item is aware of its index.
 *
 * @param items the data list
 * @param key a factory of stable and unique keys representing the item. Using the same key for
 *   multiple items in the list is not allowed. Type of the key should be saveable via Bundle on
 *   Android. If null is passed the position in the list will represent the key. When you specify
 *   the key the scroll position will be maintained based on the key, which means if you add/remove
 *   items before the current visible item the item with the given key will be kept as the first
 *   visible one. This can be overridden by calling 'requestScrollToItem' on the 'LazyListState'.
 * @param contentType a factory of the content types for the item. The item compositions of the same
 *   type could be reused more efficiently. Note that null is a valid type and items of such type
 *   will be considered compatible.
 * @param itemContent the content displayed by a single item
 *
 * @see androidx.compose.foundation.lazy.itemsIndexed
 * @see io.github.lanlacope.rewheel.ui.busy.BusyItemScope.animateItem
 */
inline fun <T> BusyListScope.animatedItemsIndexed(
    items: List<T>,
    noinline key: ((index: Int, item: T) -> Any)? = null,
    crossinline contentType: (index: Int, item: T) -> Any? = { _, _ -> null },
    crossinline itemContent: @Composable BusyItemScope.(index: Int, item: T) -> Unit,
) = items(
    count = items.size,
    key = if (key != null) { index: Int -> key(index, items[index]) } else null,
    contentType = { index -> contentType(index, items[index]) }
) {
    Box(modifier = Modifier.animateItem()) {
        itemContent(it, items[it])
    }
}

/**
 * Adds an array of [items] with animation.
 *
 * @param items the data array
 * @param key a factory of stable and unique keys representing the item. Using the same key for
 *   multiple items in the list is not allowed. Type of the key should be saveable via Bundle on
 *   Android. If null is passed the position in the list will represent the key. When you specify
 *   the key the scroll position will be maintained based on the key, which means if you add/remove
 *   items before the current visible item the item with the given key will be kept as the first
 *   visible one. This can be overridden by calling 'requestScrollToItem' on the 'LazyListState'.
 * @param contentType a factory of the content types for the item. The item compositions of the same
 *   type could be reused more efficiently. Note that null is a valid type and items of such type
 *   will be considered compatible.
 * @param itemContent the content displayed by a single item
 *
 * @see androidx.compose.foundation.lazy.items
 * @see io.github.lanlacope.rewheel.ui.busy.BusyItemScope.animateItem
 */
inline fun <T> BusyListScope.animatedItems(
    items: Array<T>,
    noinline key: ((item: T) -> Any)? = null,
    noinline contentType: (item: T) -> Any? = { null },
    crossinline itemContent: @Composable BusyItemScope.(item: T) -> Unit,
) = items(
    count = items.size,
    key = if (key != null) { index: Int -> key(items[index]) } else null,
    contentType = { index: Int -> contentType(items[index]) }
) {
    Box(modifier = Modifier.animateItem()) {
        itemContent(items[it])
    }
}

/**
 * Adds an array of [items] with animation, where the content of an item is aware of its index.
 *
 * @param items the data array
 * @param key a factory of stable and unique keys representing the item. Using the same key for
 *   multiple items in the list is not allowed. Type of the key should be saveable via Bundle on
 *   Android. If null is passed the position in the list will represent the key. When you specify
 *   the key the scroll position will be maintained based on the key, which means if you add/remove
 *   items before the current visible item the item with the given key will be kept as the first
 *   visible one. This can be overridden by calling 'requestScrollToItem' on the 'LazyListState'.
 * @param contentType a factory of the content types for the item. The item compositions of the same
 *   type could be reused more efficiently. Note that null is a valid type and items of such type
 *   will be considered compatible.
 * @param itemContent the content displayed by a single item
 *
 * @see androidx.compose.foundation.lazy.itemsIndexed
 * @see io.github.lanlacope.rewheel.ui.busy.BusyItemScope.animateItem
 */
inline fun <T> BusyListScope.animatedItemsIndexed(
    items: Array<T>,
    noinline key: ((index: Int, item: T) -> Any)? = null,
    crossinline contentType: (index: Int, item: T) -> Any? = { _, _ -> null },
    crossinline itemContent: @Composable BusyItemScope.(index: Int, item: T) -> Unit,
) = items(
    count = items.size,
    key = if (key != null) { index: Int -> key(index, items[index]) } else null,
    contentType = { index -> contentType(index, items[index]) }
) {
    Box(modifier = Modifier.animateItem()) {
        itemContent(it, items[it])
    }
}

/**
 * Adds a list of [items] with animation and clickable features.
 *
 * @param onClick the callback to be called when a list item is clicked.
 * @param items the data list
 * @param key a factory of stable and unique keys representing the item. Using the same key for
 *   multiple items in the list is not allowed. Type of the key should be saveable via Bundle on
 *   Android. If null is passed the position in the list will represent the key. When you specify
 *   the key the scroll position will be maintained based on the key, which means if you add/remove
 *   items before the current visible item the item with the given key will be kept as the first
 *   visible one. This can be overridden by calling 'requestScrollToItem' on the 'LazyListState'.
 * @param contentType a factory of the content types for the item. The item compositions of the same
 *   type could be reused more efficiently. Note that null is a valid type and items of such type
 *   will be considered compatible.
 * @param itemContent the content displayed by a single item
 *
 * @see androidx.compose.foundation.lazy.items
 * @see androidx.compose.foundation.clickable
 * @see io.github.lanlacope.rewheel.ui.busy.BusyItemScope.animateItem
 */
inline fun <T> BusyListScope.animatedItems(
    items: List<T>,
    crossinline onClick: ((item: T) -> Unit),
    noinline key: ((item: T) -> Any)? = null,
    noinline contentType: (item: T) -> Any? = { null },
    crossinline itemContent: @Composable BusyItemScope.(item: T) -> Unit,
) = items(
    count = items.size,
    key = if (key != null) { index: Int -> key(items[index]) } else null,
    contentType = { index: Int -> contentType(items[index]) }
) {
    BoxButton(modifier = Modifier.animateItem(),
        onClick = { onClick(items[it]) }) {
        itemContent(items[it])
    }
}

/**
 * Adds a list of [items] with animation and clickable features, where the content of an item is aware of its index.
 *
 * @param onClick the callback to be called when a list item is clicked.
 * @param items the data list
 * @param key a factory of stable and unique keys representing the item. Using the same key for
 *   multiple items in the list is not allowed. Type of the key should be saveable via Bundle on
 *   Android. If null is passed the position in the list will represent the key. When you specify
 *   the key the scroll position will be maintained based on the key, which means if you add/remove
 *   items before the current visible item the item with the given key will be kept as the first
 *   visible one. This can be overridden by calling 'requestScrollToItem' on the 'LazyListState'.
 * @param contentType a factory of the content types for the item. The item compositions of the same
 *   type could be reused more efficiently. Note that null is a valid type and items of such type
 *   will be considered compatible.
 * @param itemContent the content displayed by a single item
 *
 * @see androidx.compose.foundation.lazy.itemsIndexed
 * @see androidx.compose.foundation.clickable
 * @see io.github.lanlacope.rewheel.ui.busy.BusyItemScope.animateItem
 */
inline fun <T> BusyListScope.animatedItemsIndexed(
    items: List<T>,
    crossinline onClick: ((index: Int, item: T) -> Unit),
    noinline key: ((index: Int, item: T) -> Any)? = null,
    crossinline contentType: (index: Int, item: T) -> Any? = { _, _ -> null },
    crossinline itemContent: @Composable BusyItemScope.(index: Int, item: T) -> Unit,
) = items(
    count = items.size,
    key = if (key != null) { index: Int -> key(index, items[index]) } else null,
    contentType = { index -> contentType(index, items[index]) }
) {
    BoxButton(modifier = Modifier.animateItem(),
        onClick = { onClick(it, items[it]) }) {
        itemContent(it, items[it])
    }
}

/**
 * Adds an array of [items] with animation and clickable features.
 *
 * @param onClick the callback to be called when a list item is clicked.
 * @param items the data array
 * @param key a factory of stable and unique keys representing the item. Using the same key for
 *   multiple items in the list is not allowed. Type of the key should be saveable via Bundle on
 *   Android. If null is passed the position in the list will represent the key. When you specify
 *   the key the scroll position will be maintained based on the key, which means if you add/remove
 *   items before the current visible item the item with the given key will be kept as the first
 *   visible one. This can be overridden by calling 'requestScrollToItem' on the 'LazyListState'.
 * @param contentType a factory of the content types for the item. The item compositions of the same
 *   type could be reused more efficiently. Note that null is a valid type and items of such type
 *   will be considered compatible.
 * @param itemContent the content displayed by a single item
 *
 * @see androidx.compose.foundation.lazy.items
 * @see androidx.compose.foundation.clickable
 * @see io.github.lanlacope.rewheel.ui.busy.BusyItemScope.animateItem
 */
inline fun <T> BusyListScope.animatedItems(
    items: Array<T>,
    crossinline onClick: ((item: T) -> Unit),
    noinline key: ((item: T) -> Any)? = null,
    noinline contentType: (item: T) -> Any? = { null },
    crossinline itemContent: @Composable BusyItemScope.(item: T) -> Unit,
) = items(
    count = items.size,
    key = if (key != null) { index: Int -> key(items[index]) } else null,
    contentType = { index: Int -> contentType(items[index]) }
) {
    BoxButton(modifier = Modifier.animateItem(),
        onClick = { onClick(items[it]) }) {
        itemContent(items[it])
    }
}

/**
 * Adds an array of [items] with animation and clickable features, where the content of an item is aware of its index.
 *
 * @param onClick the callback to be called when a list item is clicked.
 * @param items the data array
 * @param key a factory of stable and unique keys representing the item. Using the same key for
 *   multiple items in the list is not allowed. Type of the key should be saveable via Bundle on
 *   Android. If null is passed the position in the list will represent the key. When you specify
 *   the key the scroll position will be maintained based on the key, which means if you add/remove
 *   items before the current visible item the item with the given key will be kept as the first
 *   visible one. This can be overridden by calling 'requestScrollToItem' on the 'LazyListState'.
 * @param contentType a factory of the content types for the item. The item compositions of the same
 *   type could be reused more efficiently. Note that null is a valid type and items of such type
 *   will be considered compatible.
 * @param itemContent the content displayed by a single item
 *
 * @see androidx.compose.foundation.lazy.itemsIndexed
 * @see androidx.compose.foundation.clickable
 * @see io.github.lanlacope.rewheel.ui.busy.BusyItemScope.animateItem
 */
inline fun <T> BusyListScope.animatedItemsIndexed(
    items: Array<T>,
    crossinline onClick: ((index: Int, item: T) -> Unit),
    noinline key: ((index: Int, item: T) -> Any)? = null,
    crossinline contentType: (index: Int, item: T) -> Any? = { _, _ -> null },
    crossinline itemContent: @Composable BusyItemScope.(index: Int, item: T) -> Unit,
) = items(
    count = items.size,
    key = if (key != null) { index: Int -> key(index, items[index]) } else null,
    contentType = { index -> contentType(index, items[index]) }
) {
    BoxButton(modifier = Modifier.animateItem(),
        onClick = { onClick(it, items[it]) }) {
        itemContent(it, items[it])
    }
}

/**
 * Receiver scope being used by the item content parameter of [BusyColumn]/[BusyRow]
 *
 * @see androidx.compose.foundation.lazy.LazyItemScope
 */
@Stable
@LazyScopeMarker
interface BusyItemScope {

    /**
     * Have the content fill the [Constraints.maxWidth] and [Constraints.maxHeight] of the parent
     * measurement constraints by setting the [minimum width][Constraints.minWidth] to be equal to
     * the [maximum width][Constraints.maxWidth] multiplied by [fraction] and the
     * [minimum height][Constraints.minHeight] to be equal to the
     * [maximum height][Constraints.maxHeight] multiplied by [fraction]. Note that, by default, the
     * [fraction] is 1, so the modifier will make the content fill the whole available space.
     * [fraction] must be between `0` and `1`.
     *
     * Regular [androidx.compose.foundation.layout.fillMaxSize] can't work inside the scrolling
     * layouts as the items are measured with [Constraints.Infinity] as the constraints for the main
     * axis.
     *
     * @see androidx.compose.foundation.lazy.LazyItemScope.fillParentMaxSize
     */
    fun Modifier.fillParentMaxSize(
        @FloatRange(from = 0.0, to = 1.0)
        fraction: Float = 1f,
    ): Modifier

    /**
     * Have the content fill the [Constraints.maxWidth] of the parent measurement constraints by
     * setting the [minimum width][Constraints.minWidth] to be equal to the
     * [maximum width][Constraints.maxWidth] multiplied by [fraction]. Note that, by default, the
     * [fraction] is 1, so the modifier will make the content fill the whole parent width.
     * [fraction] must be between `0` and `1`.
     *
     * Regular [androidx.compose.foundation.layout.fillMaxWidth] can't work inside the scrolling
     * horizontally layouts as the items are measured with [Constraints.Infinity] as the constraints
     * for the main axis.
     *
     * @see androidx.compose.foundation.lazy.LazyItemScope.fillParentMaxWidth
     */
    fun Modifier.fillParentMaxWidth(
        @FloatRange(from = 0.0, to = 1.0)
        fraction: Float = 1f,
    ): Modifier

    /**
     * Have the content fill the [Constraints.maxHeight] of the incoming measurement constraints by
     * setting the [minimum height][Constraints.minHeight] to be equal to the
     * [maximum height][Constraints.maxHeight] multiplied by [fraction]. Note that, by default, the
     * [fraction] is 1, so the modifier will make the content fill the whole parent height.
     * [fraction] must be between `0` and `1`.
     *
     * Regular [androidx.compose.foundation.layout.fillMaxHeight] can't work inside the scrolling
     * vertically layouts as the items are measured with [Constraints.Infinity] as the constraints
     * for the main axis.
     *
     * @see androidx.compose.foundation.lazy.LazyItemScope.fillParentMaxHeight
     */
    fun Modifier.fillParentMaxHeight(
        @FloatRange(from = 0.0, to = 1.0)
        fraction: Float = 1f,
    ): Modifier

    /**
     * This modifier animates the item appearance (fade in), disappearance (fade out) and placement
     * changes (such as an item reordering).
     *
     * You should also provide a key via [LazyListScope.item]/[LazyListScope.items] for this
     * modifier to enable animations.
     *
     * @param fadeInSpec an animation specs to use for animating the item appearance. When null is
     *   provided the item will be appearing without animations.
     * @param placementSpec an animation specs that will be used to animate the item placement.
     *   Aside from item reordering all other position changes caused by events like arrangement or
     *   alignment changes will also be animated. When null is provided no animations will happen.
     * @param fadeOutSpec an animation specs to use for animating the item disappearance. When null
     *   is provided the item will be disappearance without animations.
     *
     * @see androidx.compose.foundation.lazy.LazyItemScope.animateItem
     */
    fun Modifier.animateItem(
        fadeInSpec: FiniteAnimationSpec<Float>? = spring(stiffness = Spring.StiffnessMediumLow),
        placementSpec: FiniteAnimationSpec<IntOffset>? = spring(
            stiffness = Spring.StiffnessMediumLow,
            visibilityThreshold = IntOffset.VisibilityThreshold
        ),
        fadeOutSpec: FiniteAnimationSpec<Float>? =
            spring(stiffness = Spring.StiffnessMediumLow),
    ): Modifier = this
}


/**
 * A basic implementation of [BusyItemScope]
 */
internal class BusyItemScopeImpl : BusyItemScope {

    /**
     * A basic implementation of [BusyItemScope.fillParentMaxSize]]
     */
    override fun Modifier.fillParentMaxSize(fraction: Float): Modifier {
        return this.fillMaxSize(fraction)
    }

    /**
     * A basic implementation of [BusyItemScope.fillParentMaxWidth]
     */
    override fun Modifier.fillParentMaxWidth(fraction: Float): Modifier {
        return this.fillMaxWidth(fraction)
    }

    /**
     * A basic implementation of [BusyItemScope.fillParentMaxHeight]
     */
    override fun Modifier.fillParentMaxHeight(fraction: Float): Modifier {
        return this.fillMaxHeight(fraction)
    }
}