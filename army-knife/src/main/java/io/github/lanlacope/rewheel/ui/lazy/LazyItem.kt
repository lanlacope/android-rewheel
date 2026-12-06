package io.github.lanlacope.rewheel.ui.lazy

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.lazy.LazyItemScope
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import io.github.lanlacope.rewheel.ui.button.BoxButton
import io.github.lanlacope.rewheel.ui.lazy.items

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
 * @see androidx.compose.foundation.lazy.LazyListScope.items
 * @see androidx.compose.foundation.clickable
 */
inline fun <T> LazyListScope.items(
    items: List<T>,
    crossinline onClick: ((item: T) -> Unit),
    noinline key: ((item: T) -> Any)? = null,
    noinline contentType: (item: T) -> Any? = { null },
    crossinline itemContent: @Composable LazyItemScope.(item: T) -> Unit,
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
 * @see androidx.compose.foundation.lazy.LazyListScope.itemsIndexed
 * @see androidx.compose.foundation.clickable
 */
inline fun <T> LazyListScope.itemsIndexed(
    items: List<T>,
    crossinline onClick: ((index: Int, item: T) -> Unit),
    noinline key: ((index: Int, item: T) -> Any)? = null,
    crossinline contentType: (index: Int, item: T) -> Any? = { _, _ -> null },
    crossinline itemContent: @Composable LazyItemScope.(index: Int, item: T) -> Unit,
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
 * @see androidx.compose.foundation.lazy.LazyListScope.items
 * @see androidx.compose.foundation.clickable
 */
inline fun <T> LazyListScope.items(
    items: Array<T>,
    crossinline onClick: ((item: T) -> Unit),
    noinline key: ((item: T) -> Any)? = null,
    noinline contentType: (item: T) -> Any? = { null },
    crossinline itemContent: @Composable LazyItemScope.(item: T) -> Unit,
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
 * @see androidx.compose.foundation.lazy.LazyListScope.itemsIndexed
 * @see androidx.compose.foundation.clickable
 */
inline fun <T> LazyListScope.itemsIndexed(
    items: Array<T>,
    crossinline onClick: ((index: Int, item: T) -> Unit),
    noinline key: ((index: Int, item: T) -> Any)? = null,
    crossinline contentType: (index: Int, item: T) -> Any? = { _, _ -> null },
    crossinline itemContent: @Composable LazyItemScope.(index: Int, item: T) -> Unit,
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
 * @see androidx.compose.foundation.lazy.LazyListScope.items
 * @see androidx.compose.foundation.lazy.LazyItemScope.animateItem
 */
inline fun <T> LazyListScope.animatedItems(
    items: List<T>,
    noinline key: ((item: T) -> Any)? = null,
    noinline contentType: (item: T) -> Any? = { null },
    crossinline itemContent: @Composable LazyItemScope.(item: T) -> Unit,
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
 * @see androidx.compose.foundation.lazy.LazyListScope.itemsIndexed
 * @see androidx.compose.foundation.lazy.LazyItemScope.animateItem
 */
inline fun <T> LazyListScope.animatedItemsIndexed(
    items: List<T>,
    noinline key: ((index: Int, item: T) -> Any)? = null,
    crossinline contentType: (index: Int, item: T) -> Any? = { _, _ -> null },
    crossinline itemContent: @Composable LazyItemScope.(index: Int, item: T) -> Unit,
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
 * @see androidx.compose.foundation.lazy.LazyListScope.items
 * @see androidx.compose.foundation.lazy.LazyItemScope.animateItem
 */
inline fun <T> LazyListScope.animatedItems(
    items: Array<T>,
    noinline key: ((item: T) -> Any)? = null,
    noinline contentType: (item: T) -> Any? = { null },
    crossinline itemContent: @Composable LazyItemScope.(item: T) -> Unit,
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
 * @see androidx.compose.foundation.lazy.LazyListScope.itemsIndexed
 * @see androidx.compose.foundation.lazy.LazyItemScope.animateItem
 */
inline fun <T> LazyListScope.animatedItemsIndexed(
    items: Array<T>,
    noinline key: ((index: Int, item: T) -> Any)? = null,
    crossinline contentType: (index: Int, item: T) -> Any? = { _, _ -> null },
    crossinline itemContent: @Composable LazyItemScope.(index: Int, item: T) -> Unit,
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
 * @see androidx.compose.foundation.lazy.LazyListScope.items
 * @see androidx.compose.foundation.clickable
 * @see androidx.compose.foundation.lazy.LazyItemScope.animateItem
 */
inline fun <T> LazyListScope.animatedItems(
    items: List<T>,
    crossinline onClick: ((item: T) -> Unit),
    noinline key: ((item: T) -> Any)? = null,
    noinline contentType: (item: T) -> Any? = { null },
    crossinline itemContent: @Composable LazyItemScope.(item: T) -> Unit,
) = items(
    count = items.size,
    key = if (key != null) { index: Int -> key(items[index]) } else null,
    contentType = { index: Int -> contentType(items[index]) }
) {
    BoxButton(
        modifier = Modifier.animateItem(),
        onClick = { onClick(items[it]) }
    ) {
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
 * @see androidx.compose.foundation.lazy.LazyListScope.itemsIndexed
 * @see androidx.compose.foundation.clickable
 * @see androidx.compose.foundation.lazy.LazyItemScope.animateItem
 */
inline fun <T> LazyListScope.animatedItemsIndexed(
    items: List<T>,
    crossinline onClick: ((index: Int, item: T) -> Unit),
    noinline key: ((index: Int, item: T) -> Any)? = null,
    crossinline contentType: (index: Int, item: T) -> Any? = { _, _ -> null },
    crossinline itemContent: @Composable LazyItemScope.(index: Int, item: T) -> Unit,
) = items(
    count = items.size,
    key = if (key != null) { index: Int -> key(index, items[index]) } else null,
    contentType = { index -> contentType(index, items[index]) }
) {
    BoxButton(
        modifier = Modifier.animateItem(),
        onClick = { onClick(it, items[it]) }
    ) {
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
 * @see androidx.compose.foundation.lazy.LazyListScope.items
 * @see androidx.compose.foundation.clickable
 * @see androidx.compose.foundation.lazy.LazyItemScope.animateItem
 */
inline fun <T> LazyListScope.animatedItems(
    items: Array<T>,
    crossinline onClick: ((item: T) -> Unit),
    noinline key: ((item: T) -> Any)? = null,
    noinline contentType: (item: T) -> Any? = { null },
    crossinline itemContent: @Composable LazyItemScope.(item: T) -> Unit,
) = items(
    count = items.size,
    key = if (key != null) { index: Int -> key(items[index]) } else null,
    contentType = { index: Int -> contentType(items[index]) }
) {
    BoxButton(
        modifier = Modifier.animateItem(),
        onClick = { onClick(items[it]) }
    ) {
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
 * @see androidx.compose.foundation.lazy.LazyListScope.itemsIndexed
 * @see androidx.compose.foundation.clickable
 * @see androidx.compose.foundation.lazy.LazyItemScope.animateItem
 */
inline fun <T> LazyListScope.animatedItemsIndexed(
    items: Array<T>,
    crossinline onClick: ((index: Int, item: T) -> Unit),
    noinline key: ((index: Int, item: T) -> Any)? = null,
    crossinline contentType: (index: Int, item: T) -> Any? = { _, _ -> null },
    crossinline itemContent: @Composable LazyItemScope.(index: Int, item: T) -> Unit,
) = items(
    count = items.size,
    key = if (key != null) { index: Int -> key(index, items[index]) } else null,
    contentType = { index -> contentType(index, items[index]) }
) {
    BoxButton(
        modifier = Modifier.animateItem(),
        onClick = { onClick(it, items[it]) }
    ) {
        itemContent(it, items[it])
    }
}