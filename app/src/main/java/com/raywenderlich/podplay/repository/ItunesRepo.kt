package com.raywenderlich.podplay.repository

import com.raywenderlich.podplay.service.ItunesService
import com.raywenderlich.podplay.service.PodcastResponse
import retrofit2.Response

class ItunesRepo(
    private val itunesService: ItunesService
) {
      suspend fun searchByTerm(term: String): Response<PodcastResponse> =
        itunesService.searchPodcastByTerm(term)
}