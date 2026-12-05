package io.github.lanlacope.rewheel.ui.canvas

import androidx.annotation.FloatRange
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.DrawScope.Companion.DefaultBlendMode
import androidx.compose.ui.graphics.drawscope.DrawStyle
import androidx.compose.ui.graphics.drawscope.Fill

/**
 * Draws a triangle with the given offset and size. If no offset from the top left is provided,
 * it is drawn starting from the origin of the current translation. If no size is provided, the
 * size of the current environment is used.
 *
 * if equilateral:
 *
 * `private fun heightFromWidth(width: Float) = width * 2f / sqrt(3f)`
 *
 * `private fun widthFromHeight(height: Float) = height * sqrt(3f) / 2f`
 *
 * @param brush The color or fill to be applied to the triangle
 * @param topLeft Offset from the local origin of 0, 0 relative to the current translation
 * @param size Dimensions of the triangle to draw
 * @param alpha Opacity to be applied to the [brush] from 0.0f to 1.0f representing fully
 *   transparent to fully opaque respectively
 * @param style Whether or not the triangle is stroked or filled in
 * @param colorFilter ColorFilter to apply to the [brush] when drawn into the destination
 * @param blendMode Blending algorithm to apply to destination
 */

fun DrawScope.drawTri(
    brush: Brush,
    topLeft: Offset = Offset.Zero,
    size: Size = this.size.offsetSize(topLeft),
    @FloatRange(from = 0.0, to = 1.0) alpha: Float = 1.0f,
    style: DrawStyle = Fill,
    colorFilter: ColorFilter? = null,
    blendMode: BlendMode = DefaultBlendMode
) {
    drawPath(
        path = trianglePath(topLeft, size),
        brush = brush,
        alpha = alpha,
        style = style,
        colorFilter = colorFilter,
        blendMode = blendMode
    )
}

/**
 * Draws a triangle with the given offset and size. If no offset from the top left is provided,
 * it is drawn starting from the origin of the current translation. If no size is provided, the
 * size of the current environment is used.
 *
 * if equilateral:
 *
 * `private fun heightFromWidth(width: Float) = width * 2f / sqrt(3f)`
 *
 * `private fun widthFromHeight(height: Float) = height * sqrt(3f) / 2f`
 *
 * @param color The color to be applied to the rectangle
 * @param topLeft Offset from the local origin of 0, 0 relative to the current translation
 * @param size Dimensions of the triangle to draw
 * @param alpha Opacity to be applied to the [color] from 0.0f to 1.0f representing fully
 *   transparent to fully opaque respectively
 * @param style Whether or not the triangle is stroked or filled in
 * @param colorFilter ColorFilter to apply to the [color] when drawn into the destination
 * @param blendMode Blending algorithm to apply to destination
 */
fun DrawScope.drawTri(
    color: Color,
    topLeft: Offset = Offset.Zero,
    size: Size = this.size.offsetSize(topLeft),
    @FloatRange(from = 0.0, to = 1.0) alpha: Float = 1.0f,
    style: DrawStyle = Fill,
    colorFilter: ColorFilter? = null,
    blendMode: BlendMode = DefaultBlendMode
) {
    drawPath(
        path = trianglePath(topLeft, size),
        color = color,
        alpha = alpha,
        style = style,
        colorFilter = colorFilter,
        blendMode = blendMode
    )
}

fun DrawScope.drawTriFromCenter(
    brush: Brush,
    center: Offset = this.center,
    size: Size = this.size,
    @FloatRange(from = 0.0, to = 1.0) alpha: Float = 1.0f,
    style: DrawStyle = Fill,
    colorFilter: ColorFilter? = null,
    blendMode: BlendMode = DefaultBlendMode,
) {
    drawTri(
        brush = brush,
        topLeft = Offset(
            x = center.x - size.width / 2f,
            y = center.y - size.height / 2f,
        ),
        size = size,
        alpha = alpha,
        style = style,
        colorFilter = colorFilter,
        blendMode = blendMode,
    )
}

fun DrawScope.drawTriFromCenter(
    color: Color,
    center: Offset = this.center,
    size: Size = this.size,
    @FloatRange(from = 0.0, to = 1.0) alpha: Float = 1.0f,
    style: DrawStyle = Fill,
    colorFilter: ColorFilter? = null,
    blendMode: BlendMode = DefaultBlendMode,
) {
    drawTri(
        color = color,
        topLeft = Offset(
            x = center.x - size.width / 2f,
            y = center.y - size.height / 2f,
        ),
        size = size,
        alpha = alpha,
        style = style,
        colorFilter = colorFilter,
        blendMode = blendMode,
    )
}

/** Helper method to draw a triangle with the given offset and size */
private fun trianglePath(topLeft: Offset, size: Size): Path =
    Path().apply {
        moveTo(topLeft.x + size.width / 2f, topLeft.y)
        lineTo(topLeft.x + size.width, topLeft.y + size.height)
        lineTo(topLeft.x, topLeft.y + size.height)
        close()
    }

/** Helper method to offset the provided size with the offset in box width and height */
private fun Size.offsetSize(offset: Offset): Size =
    Size(this.width - offset.x, this.height - offset.y)