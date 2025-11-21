package com.example.swiggyapplicationmachinecoding.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.swiggyapplicationmachinecoding.data.modals.Search
import com.example.swiggyapplicationmachinecoding.databinding.MoviesItemLayoutBinding

class MoviesAdapter(val data: List<Search>) :
    RecyclerView.Adapter<MoviesAdapter.MovieItemViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MovieItemViewHolder {
        val binding = MoviesItemLayoutBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return MovieItemViewHolder(binding)
    }
    //100 -> 10 -> 14

    override fun onBindViewHolder(holder: MovieItemViewHolder, position: Int) {
        val item = data[position]
        holder.bind(data = item)
    }

    override fun getItemCount(): Int = data.size

    class MovieItemViewHolder(val binding: MoviesItemLayoutBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(data: Search) {
            binding.movieNameTv.text = data.title
        }
    }
}


