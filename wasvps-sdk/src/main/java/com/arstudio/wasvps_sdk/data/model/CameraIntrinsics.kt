package com.arstudio.wasvps_sdk.data.model

internal data class CameraIntrinsics(
    val fx: Float = 0f,
    val fy: Float = 0f,
    val cx: Float = 0f,
    val cy: Float = 0f,
    val width: Int = 0,
    val height: Int = 0
) {
    /** Intrinsics of the same whole frame resized to [photoWidth] x [photoHeight]. */
    fun resizedTo(photoWidth: Int, photoHeight: Int): CameraIntrinsics {
        val scaleX = if (width > 0) photoWidth.toFloat() / width else 1f
        val scaleY = if (height > 0) photoHeight.toFloat() / height else 1f
        return CameraIntrinsics(
            fx = fx * scaleX,
            fy = fy * scaleY,
            cx = cx * scaleX,
            cy = cy * scaleY,
            width = photoWidth,
            height = photoHeight
        )
    }

    companion object {
        val DEFAULT = CameraIntrinsics(0f, 0f, 0f, 0f, 0, 0)
    }
}
