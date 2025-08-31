package com.geeks.homework_2_8.adapters

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.geeks.homework_2_8.R
import com.geeks.homework_2_8.databinding.RvFoodItemBinding
import com.geeks.homework_2_8.items.FoodItem

class FoodAdapters(private var food: ArrayList<FoodItem>) :
    RecyclerView.Adapter<FoodAdapters.FoodViewHolder>() {
        private var selectedItem = -1

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FoodViewHolder {
        var binding = RvFoodItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return FoodViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FoodViewHolder, position: Int) {
        holder.bind(food[position])
        if (position == selectedItem){
            holder.binding.getRoot().background =
                ContextCompat.getDrawable(holder.itemView.context, R.drawable.background_red_food)
            holder.binding.tvNameFood.setTextColor(Color.WHITE)
            holder.binding.tvPriceFood.setTextColor(Color.WHITE)
        }else{
            holder.binding.getRoot().background =
                ContextCompat.getDrawable(holder.itemView.context, R.drawable.frame_def)
            holder.binding.tvNameFood.setTextColor(Color.GRAY)
            holder.binding.tvPriceFood.setTextColor(Color.GRAY)
        }
        holder.itemView.setOnClickListener { v ->
            val prevItem = selectedItem
            selectedItem = holder.adapterPosition
            notifyItemChanged(prevItem)
            notifyItemChanged(selectedItem)
        }
    }

    override fun getItemCount(): Int{
        return food.size
    }
    fun setSelectedItem(position: Int) {
        selectedItem = position
        notifyDataSetChanged()
    }

    inner class FoodViewHolder(var binding: RvFoodItemBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(foodItem: FoodItem) {
            Glide.with(binding.root).load(foodItem.image).into(binding.ivFood)
            binding.tvNameFood.text = foodItem.title
            binding.tvPriceFood.text = foodItem.price
            binding.rbFood.rating = foodItem.rating

        }

    }
}