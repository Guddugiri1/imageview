package com.mcg.imageview.ui.preview

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.mcg.imageview.databinding.FragmentImagePreviewBinding
import androidx.navigation.fragment.findNavController

class ImagePreviewFragment : Fragment() {

    private var _binding: FragmentImagePreviewBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentImagePreviewBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val resourceId = arguments?.getInt("resourceId", 0) ?: 0

        if (resourceId != 0) {
            binding.fullscreenImageView.setImageResource(resourceId)
            binding.fullscreenImageView.scaleType = android.widget.ImageView.ScaleType.FIT_CENTER
        }

        binding.closeButton.setOnClickListener {
            findNavController().popBackStack()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
