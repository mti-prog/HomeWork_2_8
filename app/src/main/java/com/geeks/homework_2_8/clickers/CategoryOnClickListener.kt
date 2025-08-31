package com.geeks.homework_2_8.clickers

import com.geeks.homework_2_8.items.CategoryItem

interface CategoryOnClickListener {
    fun onClick(categoryItem: CategoryItem)
}