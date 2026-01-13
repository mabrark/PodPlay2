package com.raywenderlich.podplay.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.bumptech.glide.Glide
import com.raywenderlich.podplay.R
import com.raywenderlich.podplay.databinding.FragmentPodcastDetailsBinding
import com.raywenderlich.podplay.viewModel.PodcastViewModel

class PodcastDetailsFragment: Fragment() {
      private lateinit var binding: FragmentPodcastDetailsBinding
      private val podcastViewModel: PodcastViewModel by activityViewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setHasOptionsMenu(true)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentPodcastDetailsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        updateControls()
    }

    private fun updateControls() {
        val data = podcastViewModel.activePodcastViewData ?: return
        binding.feedTitleTextView.text = data.feedTitle
        binding.feedDescTextView.text = data.feedDesc

        Glide.with(binding.feedImageView)
            .load(data.imageUrl)
            .into(binding.feedImageView)
    }

    @Deprecated("Deprecated in Java")
    override fun onCreateOptionsMenu(menu: Menu, inflater: MenuInflater) {
        inflater.inflate(R.menu.menu_details, menu)
    }

    companion object {
        fun newInstance() = PodcastDetailsFragment()
    }
}