package com.dicoding.asclepius.ui.news

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.dicoding.asclepius.data.Result
import com.dicoding.asclepius.databinding.FragmentNewsBinding
import com.dicoding.asclepius.ui.ViewModelFactory
import com.dicoding.asclepius.utils.DisplayUtils
import com.dicoding.asclepius.utils.openUrl


class NewsFragment : Fragment() {

    private lateinit var binding: FragmentNewsBinding
    private lateinit var newsAdapter: NewsAdapter

    private val viewModel: NewsViewModel by viewModels {
        ViewModelFactory.getInstance(requireActivity())
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentNewsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { _, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            val layoutParams = binding.topToolbar.layoutParams as ViewGroup.MarginLayoutParams
            layoutParams.topMargin = systemBars.top + DisplayUtils.convertDpToPixel(requireContext())
            binding.topToolbar.layoutParams = layoutParams

            insets
        }

        setupRecyclerViews()
        observeViewModel()

        binding.errorNews.btnRetry.setOnClickListener {
            viewModel.refresh()
        }
    }

    private fun setupRecyclerViews() {
        newsAdapter = NewsAdapter(
            onItemClick = ::navigateToDetail
        )

        with(binding.rvNews) {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = newsAdapter
        }
    }

    private fun navigateToDetail(url: String) {
        context?.openUrl(url)
    }

    private fun observeViewModel() {
        // === 1. OBSERVE NEWS STATE ===
        viewModel.newsEvents.observe(viewLifecycleOwner) { result ->
            with(binding) {
                shimmerNews.shimmerViewFinished.isVisible = result is Result.Loading
                rvNews.isVisible = result is Result.Success
                errorNews.root.isVisible = result is Result.Error

                when (result) {
                    is Result.Success -> {
                        newsAdapter.submitList(result.data)
                    }

                    is Result.Error -> {
                        errorNews.tvErrorMessage.text = result.error
                    }

                    else -> {}
                }
            }
        }
    }

}