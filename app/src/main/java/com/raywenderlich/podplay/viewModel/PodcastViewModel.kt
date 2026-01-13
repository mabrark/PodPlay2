package com.raywenderlich.podplay.viewModel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.raywenderlich.podplay.repository.PodcastRepo

class PodcastViewModel(application: Application) : AndroidViewModel(application) {
      var podcastRepo: PodcastRepo? = null
      var activePodcastViewData: PodcastViewData? = null

    data class PodcastViewData(
        val feedTitle: String?,
        val feedDesc: String?,
        val imageUrl: String?
    )

    suspend fun getPodcast(summary: PodcastSummaryViewData): PodcastViewData? {
        val repo = podcastRepo ?: return null
        val feedUrl = summary.feedUrl ?: return null
        val podcast = repo.getPodcast(feedUrl)
        podcast?.feedTitle = summary.name ?: ""
        podcast?.imageUrl = summary.imageUrl ?: ""

        activePodcastViewData = PodcastViewData(
            podcast?.feedTitle,
            podcast?.feedDesc,
            podcast?.imageUrl
        )
        return activePodcastViewData
    }
}