package com.raywenderlich.podplay.adapter

import android.app.Activity
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.raywenderlich.podplay.R
import com.raywenderlich.podplay.viewModel.PodcastSummaryViewData

class PodcastListAdapter(
    private var podcastSummaryViewList: List<PodcastSummaryViewData>,
    private val listener: PodcastListAdapterListener,
    private val parentActivity: Activity
) : RecyclerView.Adapter<PodcastListAdapter.PodcastViewHolder>() {

    // REQUIRED VIEW HOLDER - (Initial State Is Empty):
    class PodcastViewHolder(itemView: android.view.View) : RecyclerView.ViewHolder(itemView) {
        val podcastImageView: ImageView = itemView.findViewById(R.id.podcastImageView)
        val podcastNameTextView: TextView = itemView.findViewById(R.id.podcastNameTextView)
        val podcastDateTextView: TextView = itemView.findViewById(R.id.podcastDateTextView)
    }

    // REQUIRED METHODS:
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PodcastViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.search_item, parent, false)
        return PodcastViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: PodcastViewHolder,
        position: Int
    ) {
        // UI binding Here:
        val podcast = podcastSummaryViewList[position]
        // For now, just show the name (you can later inflate a custom layout)

        holder.podcastNameTextView.text = podcast.name
        holder.podcastDateTextView.text = podcast.lastUpdated

        // Load image using Glide
        Glide.with(holder.itemView)
            .load(podcast.imageUrl)
            .placeholder(R.drawable.ic_launcher_background) // temporary placeholder while loading
            .error(R.drawable.ic_launcher_foreground)       // fallback if image fails
            .into(holder.podcastImageView)

        holder.itemView.setOnClickListener {
            listener.onShowDetails(podcast)
        }
    }

    override fun getItemCount() = podcastSummaryViewList.size

    // THIS IS THE INTERFACE YOUR ACTIVITY IMPLEMENTS
    interface PodcastListAdapterListener {
        fun onShowDetails(podcastSummaryViewData: PodcastSummaryViewData)
    }

    fun updateData(newList: List<PodcastSummaryViewData>) {
        val diffResult = DiffUtil.calculateDiff(object : DiffUtil.Callback() {
            override fun getOldListSize() = podcastSummaryViewList.size
            override fun getNewListSize() = newList.size
            override fun areItemsTheSame(oldItemPosition: Int, newItemPosition: Int) =
                podcastSummaryViewList[oldItemPosition].feedUrl == newList[newItemPosition].feedUrl

            override fun areContentsTheSame(oldItemPosition: Int, newItemPosition: Int) =
                podcastSummaryViewList[oldItemPosition] == newList[newItemPosition]
        })
        podcastSummaryViewList = newList
        diffResult.dispatchUpdatesTo(this)
    }
}