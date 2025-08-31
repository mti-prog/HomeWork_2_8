package com.geeks.homework_2_8.adapters

import android.content.res.ColorStateList
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.geeks.homework_2_8.R
import com.geeks.homework_2_8.clickers.CategoryOnClickListener
import com.geeks.homework_2_8.databinding.CategoryItemBinding
import com.geeks.homework_2_8.items.CategoryItem

class CategoryAdapter(private val category: ArrayList<CategoryItem>, val clickListener : CategoryOnClickListener) :
    RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder>() {
    private var selectedPosition = -1


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        var binding =
            CategoryItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CategoryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        holder.bind(category[position])
        if (position == selectedPosition) {
            holder.binding.tvFoodCate.setTextColor(Color.RED)
            holder.binding.ivFoodCate.setImageTintList(ColorStateList.valueOf(Color.RED))
            holder.binding.getRoot().background = ContextCompat.getDrawable(
                holder.itemView.context,
                R.drawable.background_red_category
            )
        } else {
            holder.binding.tvFoodCate.setTextColor(Color.GRAY)
            holder.binding.ivFoodCate.setImageTintList(ColorStateList.valueOf(Color.GRAY))
            holder.binding.getRoot().background = ContextCompat.getDrawable(
                holder.binding.root.context,
                R.drawable.frame_def
            )
        }

        holder.itemView.setOnClickListener(View.OnClickListener { v: View? ->
            val prev: Int = selectedPosition
            selectedPosition = holder.adapterPosition
            notifyItemChanged(prev)
            notifyItemChanged(selectedPosition)
            clickListener.onClick(category[selectedPosition])
        })
    }

    override fun getItemCount(): Int {
        return category.size
    }



    inner class CategoryViewHolder(var binding: CategoryItemBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(item: CategoryItem) {
            binding.tvFoodCate.text = item.title
            binding.ivFoodCate.setImageResource(item.image)
            itemView.setOnClickListener {
                clickListener.onClick(item)
            }
        }
    }
}

