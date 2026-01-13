package com.raywenderlich.podplay.viewModel

data class PodcastSummaryViewData(
       var name: String? = "",
       var lastUpdated: String? = "",
       var imageUrl: String? = "",
       var feedUrl: String? = ""
)