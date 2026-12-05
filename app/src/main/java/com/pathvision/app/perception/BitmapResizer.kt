package com.pathvision.app.perception

import android.graphics.Bitmap

object BitmapResizer {

    fun scaleSquare(source: Bitmap, size: Int): Bitmap {
        if (source.width == size && source.height == size) return source
        return Bitmap.createScaledBitmap(source, size.coerceAtLeast(1), size.coerceAtLeast(1), true)
    }
}