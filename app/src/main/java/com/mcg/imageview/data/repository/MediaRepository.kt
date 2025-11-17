package com.mcg.imageview.data.repository

import com.mcg.imageview.R
import com.mcg.imageview.data.model.MediaItem
import com.mcg.imageview.util.MediaType
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

interface IMediaRepository {
    fun getMediaItems(): Flow<List<MediaItem>>
}

class MediaRepository : IMediaRepository {
    override fun getMediaItems(): Flow<List<MediaItem>> = flow {
        val mockData = listOf(
            MediaItem(1, R.drawable.local_image_1, MediaType.IMAGE),
            MediaItem(1, R.drawable.local_image_1, MediaType.IMAGE),
            MediaItem(3, R.drawable.local_image_2, MediaType.IMAGE),
            MediaItem(1, R.drawable.local_image_1, MediaType.IMAGE),
        )
        emit(mockData)
    }
}