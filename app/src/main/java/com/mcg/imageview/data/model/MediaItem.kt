package com.mcg.imageview.data.model

import com.mcg.imageview.util.MediaType

data class MediaItem(
    val id: Int,
    val resourceId: Int,
    val type: MediaType
)