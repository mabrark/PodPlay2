package com.raywenderlich.podplay.ui

import android.app.AlertDialog
import android.app.SearchManager
import android.os.Bundle
import android.view.Menu
import androidx.appcompat.widget.SearchView
import android.content.Intent
import android.view.View
import androidx.activity.addCallback
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.raywenderlich.podplay.R
import com.raywenderlich.podplay.adapter.PodcastListAdapter
import com.raywenderlich.podplay.viewModel.PodcastSummaryViewData
import com.raywenderlich.podplay.viewModel.PodcastViewModel
import com.raywenderlich.podplay.viewModel.SearchViewModel
import com.raywenderlich.podplay.databinding.ActivityPodcastBinding
import com.raywenderlich.podplay.repository.ItunesRepo
import com.raywenderlich.podplay.repository.PodcastRepo
import com.raywenderlich.podplay.service.ItunesService
import com.raywenderlich.podplay.service.RssFeedService
import kotlinx.coroutines.launch

class PodcastActivity : AppCompatActivity(),
      PodcastListAdapter.PodcastListAdapterListener {

    companion object {
        private const val TAG_DETAILS_FRAGMENT = "DetailsFragment"
    }

    private lateinit var binding: ActivityPodcastBinding

    // Search (List Screen)
    private val searchViewModel by viewModels<SearchViewModel>()

    // Details (Detail Screen)
    private val podcastViewModel by viewModels<PodcastViewModel>()

    private lateinit var adapter: PodcastListAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityPodcastBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        setupRecyclerView()

        // Initialize Setup Repo
        searchViewModel.repo = ItunesRepo(ItunesService.instance)
        podcastViewModel.podcastRepo = PodcastRepo(RssFeedService.instance)

        handleIntent(intent)
        addBackStackListener()

        // CHANGE: Handle back press with OnBackPressedDispatcher gesture
        onBackPressedDispatcher.addCallback(this) {
            if (adapter.itemCount > 0) {
                clearSearchResults()
            } else {
                // Let the system handle the back press normally
                isEnabled = false
                onBackPressedDispatcher.onBackPressed()
            }
        }
    }

    // ---------------------------
    // MENU / SEARCH
    // ---------------------------
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_search, menu)

        val searchView = menu?.findItem(R.id.search_item)?.actionView as SearchView
        val searchManager = getSystemService(SEARCH_SERVICE) as SearchManager

        searchView.setSearchableInfo(
            searchManager.getSearchableInfo(componentName)
        )

        // Optional: handle query submit directly from search icon
        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                query?.let { performSearch(it) }
                searchView.clearFocus()
                return true
            }

            override fun onQueryTextChange(newText: String?) = false
        })

        // IMPORTANT: Hide list when details fragment is visible (rotation fix)
        if (supportFragmentManager.backStackEntryCount > 0) {
            binding.recyclerView.visibility = View.INVISIBLE
        }

        return true
    }

    // ---------------------------
    // RECYCLER VIEW
    // ---------------------------
    private fun setupRecyclerView() {
        adapter = PodcastListAdapter(emptyList(), this, this)
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
    }

    // ---------------------------
    // SEARCH
    // ---------------------------
    private fun handleIntent(intent: Intent) {
        if (Intent.ACTION_SEARCH == intent.action) {
            val query = intent.getStringExtra(SearchManager.QUERY) ?: return
            // search wired connected here.
            performSearch(query)
        }
    }

    private fun performSearch(term: String) {
        // Show the ProgressBar while loading
        binding.progressBar.visibility = View.VISIBLE

        // Launch a coroutine for background search
        lifecycleScope.launch {
            try {
                val results = searchViewModel.search(term) // calls your ViewModel
                adapter.updateData(results)                // updates RecyclerView
            } catch (e: Exception) {
                e.printStackTrace()
                showError("Unable to load search results. Please try again.")
            } finally {
                binding.progressBar.visibility = View.GONE
            }
        }
    }

    // ---------------------------
    // DETAILS NAVIGATION
    // ---------------------------
    override fun onShowDetails(podcastSummaryViewData: PodcastSummaryViewData) {
        binding.progressBar.visibility = View.VISIBLE

        lifecycleScope.launch {
            try {
                val podcast = podcastViewModel.getPodcast(podcastSummaryViewData)

                if (podcast != null) {
                    showDetailsFragment()
                } else {
                    showError("Error loading podcast")
                }
            } catch (e: Exception) {
                e.printStackTrace()
                showError("Error loading podcast")
            } finally {
                binding.progressBar.visibility = View.GONE
            }
        }
    }

    private fun createPodcastDetailsFragment(): PodcastDetailsFragment {
        return supportFragmentManager.findFragmentByTag(TAG_DETAILS_FRAGMENT)
                as? PodcastDetailsFragment
            ?: PodcastDetailsFragment.newInstance()
    }

    private fun showDetailsFragment() {
        val fragment = createPodcastDetailsFragment()

        supportFragmentManager.beginTransaction()
            .add(
                R.id.podcastDetailsContainer,
                fragment,
                TAG_DETAILS_FRAGMENT
            )
            .addToBackStack(TAG_DETAILS_FRAGMENT)
            .commit()

        binding.recyclerView.visibility = View.INVISIBLE
    }

    // ---------------------------
    // BACK STACK HANDLING
    // ---------------------------

    private fun addBackStackListener() {
        supportFragmentManager.addOnBackStackChangedListener {
            if (supportFragmentManager.backStackEntryCount == 0) {
                binding.recyclerView.visibility = View.VISIBLE
            }
        }
    }

    // ---------------------------
    // HELPERS
    // ---------------------------
    // CHANGE: Clear search results on back press
    private fun clearSearchResults() {
        adapter.updateData(emptyList())
        binding.progressBar.visibility = View.GONE
    }

    private fun showError(message: String) {
        AlertDialog.Builder(this)
            .setMessage(message)
            .setPositiveButton(getString(R.string.ok_button), null)
            .create()
            .show()
    }
}