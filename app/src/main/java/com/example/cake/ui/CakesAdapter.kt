package com.example.cake.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.cake.databinding.ItemCakesBinding
import com.example.cake.model.CakesResponseItem
import com.example.cake.R

class CakesAdapter (private val cakes: List<CakesResponseItem>): RecyclerView.Adapter<CakesAdapter.CakesViewHolder> (){
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CakesAdapter.CakesViewHolder {
        val binding = ItemCakesBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CakesViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CakesViewHolder, position: Int) {
        holder.binding.apply{
            val cakesItems = cakes[position]
            tvName.text = cakesItems.title
            tvDescription.text= cakesItems.desc

            Glide.with(holder.itemView.context)
                .load(cakesItems.image)
                .placeholder(R.mipmap.ic_launcher)
                .circleCrop()
                .into(imageView)
        }
    }

    override fun getItemCount(): Int {
        return cakes.size
    }

    class CakesViewHolder(val binding: ItemCakesBinding):
            RecyclerView.ViewHolder(binding.root)
}
