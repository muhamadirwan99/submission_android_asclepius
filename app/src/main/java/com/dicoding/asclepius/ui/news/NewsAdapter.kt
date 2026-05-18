package com.dicoding.asclepius.ui.news

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.bitmap.CenterCrop
import com.bumptech.glide.load.resource.bitmap.RoundedCorners
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.dicoding.asclepius.R
import com.dicoding.asclepius.data.local.entity.NewsEntity
import com.dicoding.asclepius.databinding.ItemNewsBinding
import com.dicoding.asclepius.utils.formatDateForDisplay

class NewsAdapter(
    private val onItemClick: (String) -> Unit,
) : ListAdapter<NewsEntity, NewsAdapter.MyViewHolder>(DIFF_CALLBACK) {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MyViewHolder {
        val binding = ItemNewsBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return MyViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: MyViewHolder,
        position: Int
    ) {
        val news = getItem(position)
        holder.bind(news, onItemClick)
    }

    class MyViewHolder(val binding: ItemNewsBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(news: NewsEntity, onItemClick: (String) -> Unit) {
            with(binding) {
                tvTitle.text = news.title
                tvDate.text = news.publishedAt?.formatDateForDisplay()
                tvDescription.text = news.description
            }

            Glide.with(itemView.context)
                .load(news.urlToImage)
                .placeholder(R.drawable.ic_place_holder)
                .error(R.drawable.ic_launcher_foreground)
                .transform(CenterCrop(), RoundedCorners(16))
                .transition(DrawableTransitionOptions.withCrossFade())
                .into(binding.imgItemPhoto)

            itemView.setOnClickListener {
                onItemClick(news.url ?: "")
            }
        }
    }

    companion object {
        val DIFF_CALLBACK = object : DiffUtil.ItemCallback<NewsEntity>() {
            override fun areItemsTheSame(
                oldItem: NewsEntity,
                newItem: NewsEntity
            ): Boolean {
                return oldItem.title == newItem.title
            }

            override fun areContentsTheSame(
                oldItem: NewsEntity,
                newItem: NewsEntity
            ): Boolean {
                return oldItem == newItem
            }
        }
    }
}