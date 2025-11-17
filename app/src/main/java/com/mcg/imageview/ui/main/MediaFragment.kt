package com.mcg.imageview.ui.main

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.mcg.imageview.R
import com.mcg.imageview.data.model.MediaItem
import com.mcg.imageview.databinding.FragmentMediaBinding
import com.mcg.imageview.util.MediaType
import kotlinx.coroutines.launch

class MediaFragment : Fragment() {

    private var _binding: FragmentMediaBinding? = null
    private val binding get() = _binding!!

    private val viewModel: MediaViewModel by lazy {
        ViewModelProvider(this)[MediaViewModel::class.java]
    }

    private val mediaAdapter = MediaAdapter { item ->
        handleMediaClick(item)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMediaBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.mediaRecyclerView.adapter = mediaAdapter

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.mediaItems.collect { items ->
                    mediaAdapter.submitList(items)
                }
            }
        }
    }

    private fun handleMediaClick(item: MediaItem) {
        val bundle = bundleOf("resourceId" to item.resourceId)

        when (item.type) {
            MediaType.IMAGE -> {
                findNavController().navigate(
                    R.id.action_mediaFragment_to_imagePreviewFragment,
                    bundle
                )
            }
            MediaType.VIDEO -> {
                findNavController().navigate(
                    R.id.action_mediaFragment_to_videoPlayerFragment,
                    bundle
                )
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}