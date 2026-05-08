package com.techarena.hub.data.model

import androidx.annotation.StringRes
import com.techarena.hub.R

enum class ProductCategory(@field:StringRes val titleRes: Int) {
    FURNITURE(R.string.category_furniture),
    PERIPHERALS(R.string.category_peripherals),
    MONITORS(R.string.category_monitors),
    AUDIO(R.string.category_audio),
    ACCESSORIES(R.string.category_accessories),
    STREAMING(R.string.category_streaming),
}
