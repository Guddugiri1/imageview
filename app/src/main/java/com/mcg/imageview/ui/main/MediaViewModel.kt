package com.mcg.imageview.ui.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mcg.imageview.data.model.MediaItem
import com.mcg.imageview.data.repository.MediaRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MediaViewModel(
    private val repository: MediaRepository = MediaRepository()
) : ViewModel() {

    private val _mediaItems = MutableStateFlow<List<MediaItem>>(emptyList())
    val mediaItems: StateFlow<List<MediaItem>> = _mediaItems

    init {
        loadMedia()
    }

    private fun loadMedia() {
        viewModelScope.launch {
            repository.getMediaItems().collect { items ->
                _mediaItems.value = items
            }
        }
    }
}