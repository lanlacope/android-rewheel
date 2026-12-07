package io.github.lanlacope.rewheel.ui.dialog

import android.os.Build
import android.view.Window
import android.view.WindowManager
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.ui.window.SecureFlagPolicy
import androidx.core.view.WindowCompat

/**
 * Helper method to get the screen height
 * @return the screen height at Dp
 */
@Composable
private fun screenHeight(): Dp {
    val windowInfo =  LocalWindowInfo.current
    return windowInfo.containerDpSize.height
}

/**
 * Helper method to get the ime height
 * @return the ime height at Dp
 */
@Composable
private fun imeHeight(): Dp = WindowInsets.ime.asPaddingValues().calculateBottomPadding()

private val PREDICTIVE_HEIGHT: Dp = 60.dp

@Composable
fun GrowDialog(
    expanded: Boolean,
    onDismissRequest: () -> Unit,
    properties: GrowDialogProperties = GrowDialogProperties(),
    content: @Composable () -> Unit,
) {
    if (expanded) {
        Dialog(
            onDismissRequest = onDismissRequest,
            properties = properties.properties
        ) {
            Column(
                modifier = Modifier
                    .fillMaxHeight()
                    .then(
                        if (properties.dismissOnClickOutside) {
                            Modifier.clickable(
                                onClick = onDismissRequest,
                                indication = null,
                                interactionSource = remember { MutableInteractionSource() }
                            )
                        } else Modifier
                    ),
                verticalArrangement = Arrangement.Bottom,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                val screenHeight = screenHeight()
                var bottomSpaceHeight by remember(screenHeight) { mutableStateOf(screenHeight / 3) }

                val imeHeight = imeHeight()
                val predictiveHeight = PREDICTIVE_HEIGHT

                if (imeHeight > screenHeight / 3) {
                    if (!(imeHeight < bottomSpaceHeight && (bottomSpaceHeight - imeHeight) < predictiveHeight)) {
                        bottomSpaceHeight = imeHeight
                    }
                }

                Surface(
                    modifier = Modifier
                        .heightIn(max = screenHeight - bottomSpaceHeight)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            onClick = { /* do nothing */ },
                        ),
                    content = content
                )
                Spacer(modifier = Modifier.height(bottomSpaceHeight))
            }
        }
    }
}

@Composable
fun GrowDialog(
    title: String,
    expanded: Boolean,
    onConfirm: () -> Unit,
    confirmText: String,
    properties: GrowDialogProperties = GrowDialogProperties(),
    content: @Composable () -> Unit
) {
    if (expanded) {
        Dialog(
            onDismissRequest = onConfirm,
            properties = properties.properties
        ) {
            Column(
                modifier = Modifier
                    .fillMaxHeight()
                    .then(
                        if (properties.dismissOnClickOutside) {
                            Modifier.clickable(
                                onClick = onConfirm,
                                indication = null,
                                interactionSource = remember { MutableInteractionSource() }
                            )
                        } else Modifier
                    ),
                verticalArrangement = Arrangement.Bottom,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                val screenHeight = screenHeight()
                var bottomSpaceHeight by remember(screenHeight) { mutableStateOf(screenHeight / 3) }

                val imeHeight = imeHeight()
                val predictiveHeight = PREDICTIVE_HEIGHT

                if (imeHeight > screenHeight / 3) {
                    if (!(imeHeight < bottomSpaceHeight && (bottomSpaceHeight - imeHeight) < predictiveHeight)) {
                        bottomSpaceHeight = imeHeight
                    }
                }

                Surface(
                    modifier = Modifier
                        .heightIn(max = screenHeight - bottomSpaceHeight)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            onClick = { /* do nothing */ },
                        )
                ) {
                    Column(modifier = Modifier.fillMaxWidth()) {

                        Text(
                            modifier = Modifier.padding(
                                paddingValues = PaddingValues(
                                    start = 8.dp,
                                    top = 8.dp
                                )
                            ),
                            text = title,
                            style = TextStyle(fontSize = 24.sp)
                        )

                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .weight(weight = 1f, fill = false),
                            content = content
                        )

                        TextButton(
                            modifier = Modifier.align(Alignment.End),
                            onClick = onConfirm
                        ) {
                            Text(text = confirmText)
                        }
                    }
                }
                Spacer(modifier = Modifier.height(bottomSpaceHeight))
            }
        }
    }
}

@Composable
fun GrowDialog(
    title: String,
    expanded: Boolean,
    onConfirm: () -> Unit,
    confirmText: String,
    onCancel: () -> Unit,
    cancelText: String,
    properties: GrowDialogProperties = GrowDialogProperties(),
    content: @Composable () -> Unit
) {
    if (expanded) {
        Dialog(
            onDismissRequest = onCancel,
            properties = properties.properties
        ) {
            Column(
                modifier = Modifier
                    .fillMaxHeight()
                    .then(
                        if (properties.dismissOnClickOutside) {
                            Modifier.clickable(
                                onClick = onCancel,
                                indication = null,
                                interactionSource = remember { MutableInteractionSource() }
                            )
                        } else Modifier
                    ),
                verticalArrangement = Arrangement.Bottom,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                val screenHeight = screenHeight()
                var bottomSpaceHeight by remember(screenHeight) { mutableStateOf(screenHeight / 3) }

                val imeHeight = imeHeight()
                val predictiveHeight = PREDICTIVE_HEIGHT

                if (imeHeight > screenHeight / 3) {
                    if (!(imeHeight < bottomSpaceHeight && (bottomSpaceHeight - imeHeight) < predictiveHeight)) {
                        bottomSpaceHeight = imeHeight
                    }
                }

                Surface(
                    modifier = Modifier
                        .heightIn(max = screenHeight - bottomSpaceHeight)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            onClick = { /* do nothing */ },
                        )
                    ) {
                    Column(modifier = Modifier.fillMaxWidth()) {

                        Text(
                            modifier = Modifier.padding(
                                paddingValues = PaddingValues(
                                    start = 8.dp,
                                    top = 8.dp
                                )
                            ),
                            text = title,
                            style = TextStyle(fontSize = 24.sp)
                        )

                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .weight(weight = 1f, fill = false),
                            content = content
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End
                        ) {
                            TextButton(
                                onClick = onCancel
                            ) {
                                Text(text = cancelText)
                            }

                            TextButton(
                                onClick = onConfirm
                            ) {
                                Text(text = confirmText)
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(bottomSpaceHeight))
            }
        }
    }
}

/**
 * Properties used to customize the behavior of a [GrowDialog].
 *
 * @property dismissOnBackPress whether the dialog can be dismissed by pressing the back or escape
 *   buttons. If true, pressing the back button will call onDismissRequest.
 * @property dismissOnClickOutside whether the dialog can be dismissed by clicking outside the
 *   dialog's bounds. If true, clicking outside the dialog will call onDismissRequest.
 * @property securePolicy Policy for setting [WindowManager.LayoutParams.FLAG_SECURE] on the
 *   dialog's window.
 * @property usePlatformDefaultWidth Whether the width of the dialog's content should be limited to
 *   the platform default, which is smaller than the screen width. It is recommended to use
 *   [decorFitsSystemWindows] set to `false` when [usePlatformDefaultWidth] is false to support
 *   using the entire screen and avoiding UI glitches on some devices when the IME animates in.
 * @property decorFitsSystemWindows Sets [WindowCompat.setDecorFitsSystemWindows] value. Set to
 *   `false` to use WindowInsets. If `false`, the
 *   [soft input mode][WindowManager.LayoutParams.softInputMode] will be changed to
 *   [WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE] on [Build.VERSION_CODES.R] and below and
 *   [WindowManager.LayoutParams.SOFT_INPUT_ADJUST_NOTHING] on [Build.VERSION_CODES.S] and above.
 *   [Window.isFloating] will be `false` when `decorFitsSystemWindows` is `false`.
 * @property properties [DialogProperties]
 */
class GrowDialogProperties(
    dismissOnBackPress: Boolean = true,
    dismissOnClickOutside: Boolean = true,
    securePolicy: SecureFlagPolicy = SecureFlagPolicy.Inherit,
    usePlatformDefaultWidth: Boolean = true,
    decorFitsSystemWindows: Boolean = false
) {
    private val dialogProperties = DialogProperties(
        dismissOnBackPress = dismissOnBackPress,
        dismissOnClickOutside = dismissOnClickOutside,
        securePolicy = securePolicy,
        usePlatformDefaultWidth = usePlatformDefaultWidth,
        decorFitsSystemWindows = decorFitsSystemWindows
    )

    val properties: DialogProperties get() = dialogProperties

    val dismissOnBackPress: Boolean get() = dialogProperties.dismissOnBackPress
    val dismissOnClickOutside: Boolean get() = dialogProperties.dismissOnClickOutside
    val securePolicy: SecureFlagPolicy get() = dialogProperties.securePolicy
    val usePlatformDefaultWidth: Boolean get() = dialogProperties.usePlatformDefaultWidth
    val decorFitsSystemWindows: Boolean get() = dialogProperties.decorFitsSystemWindows
}