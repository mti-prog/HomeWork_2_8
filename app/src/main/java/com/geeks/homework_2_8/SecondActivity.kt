package com.geeks.homework_2_8

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.geeks.homework_2_8.adapters.CategoryAdapter
import com.geeks.homework_2_8.adapters.FoodAdapters
import com.geeks.homework_2_8.clickers.CategoryOnClickListener
import com.geeks.homework_2_8.databinding.ActivitySecondActivityBinding
import com.geeks.homework_2_8.items.CategoryItem
import com.geeks.homework_2_8.items.FoodItem

class SecondActivity() : AppCompatActivity(), CategoryOnClickListener {
    private lateinit var binding: ActivitySecondActivityBinding
    private lateinit var categoryAdapter: CategoryAdapter
    private lateinit var foodAdapter: FoodAdapters
    private var category = arrayListOf<CategoryItem>()
    private var foodItems = arrayListOf<FoodItem>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySecondActivityBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        loadDataCategory()
        loadDataFood(categoryItem = category[0])

        foodAdapter = FoodAdapters(foodItems)
        binding.rvFood.layoutManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
        binding.rvFood.adapter = foodAdapter

        categoryAdapter = CategoryAdapter(category, this)
        binding.rvCategory.setLayoutManager(
            LinearLayoutManager(
                this,
                LinearLayoutManager.HORIZONTAL,
                false
            )
        )
        binding.rvCategory.setAdapter(categoryAdapter)

    }

    private fun loadDataCategory() {
        val burger = CategoryItem(R.drawable.ic_gray_hamburger, "Burger")
        val pizza = CategoryItem(R.drawable.ic_gray_pizza, "Pizza")
        val chicken = CategoryItem(R.drawable.ic_gray_chicken, "Chicken")
        category.add(burger)
        category.add(pizza)
        category.add(chicken)
    }

    private fun loadDataFood(categoryItem: CategoryItem) {
        foodItems.clear()
        when (categoryItem.title.toString()) {
            "Pizza" -> {
                foodItems.add(
                    FoodItem(
                        "https://png.pngtree.com/png-vector/20240829/ourmid/pngtree-delicious-and-testy-cheese-burger-png-image_13659847.png",
                        "Peperoni",
                        "12$",
                        3.5f
                    )
                )
                foodItems.add(
                    FoodItem(
                        "https://png.pngtree.com/png-vector/20240829/ourmid/pngtree-delicious-and-testy-cheese-burger-png-image_13659847.png",
                        "Margherita",
                        "14$",
                        4.0f
                    )
                )
                foodItems.add(
                    FoodItem(
                        "https://png.pngtree.com/png-vector/20240829/ourmid/pngtree-delicious-and-testy-cheese-burger-png-image_13659847.png",
                        "A Margherita",
                        "14$",
                        4.0f
                    )
                )
                foodItems.add(
                    FoodItem(
                        "https://png.pngtree.com/png-vector/20240829/ourmid/pngtree-delicious-and-testy-cheese-burger-png-image_13659847.png",
                        "B Margherita",
                        "14$",
                        4.0f
                    )
                )
                foodItems.add(
                    FoodItem(
                        "https://png.pngtree.com/png-vector/20240829/ourmid/pngtree-delicious-and-testy-cheese-burger-png-image_13659847.png",
                        "C Margherita",
                        "14$",
                        4.0f
                    )
                )
                foodItems.add(
                    FoodItem(
                        "https://png.pngtree.com/png-vector/20240829/ourmid/pngtree-delicious-and-testy-cheese-burger-png-image_13659847.png",
                        "D Margherita",
                        "14$",
                        4.0f
                    )
                )
                foodItems.add(
                    FoodItem(
                        "https://png.pngtree.com/png-vector/20240829/ourmid/pngtree-delicious-and-testy-cheese-burger-png-image_13659847.png",
                        "E Margherita",
                        "14$",
                        4.0f
                    )
                )
                foodItems.add(
                    FoodItem(
                        "https://png.pngtree.com/png-vector/20240829/ourmid/pngtree-delicious-and-testy-cheese-burger-png-image_13659847.png",
                        "F Margherita",
                        "14$",
                        4.0f
                    )
                )
                foodItems.add(
                    FoodItem(
                        "https://png.pngtree.com/png-vector/20240829/ourmid/pngtree-delicious-and-testy-cheese-burger-png-image_13659847.png",
                        "G Margherita",
                        "14$",
                        4.0f
                    )
                )
            }

            "Burger" -> {
                foodItems.add(
                    FoodItem(
                        "https://png.pngtree.com/png-vector/20240829/ourmid/pngtree-delicious-and-testy-cheese-burger-png-image_13659847.png",
                        "Cheeseburger",
                        "24$",
                        4.5f
                    )
                )
                foodItems.add(
                    FoodItem(
                        "https://png.pngtree.com/png-vector/20240829/ourmid/pngtree-delicious-and-testy-cheese-burger-png-image_13659847.png",
                        "Double Burger",
                        "30$",
                        4.7f
                    )
                )
                foodItems.add(
                    FoodItem(
                        "https://png.pngtree.com/png-vector/20240829/ourmid/pngtree-delicious-and-testy-cheese-burger-png-image_13659847.png",
                        "A Burger",
                        "30$",
                        4.7f
                    )
                )
                foodItems.add(
                    FoodItem(
                        "https://png.pngtree.com/png-vector/20240829/ourmid/pngtree-delicious-and-testy-cheese-burger-png-image_13659847.png",
                        "B Burger",
                        "30$",
                        4.7f
                    )
                )
                foodItems.add(
                    FoodItem(
                        "https://png.pngtree.com/png-vector/20240829/ourmid/pngtree-delicious-and-testy-cheese-burger-png-image_13659847.png",
                        "C Burger",
                        "30$",
                        4.7f
                    )
                )
                foodItems.add(
                    FoodItem(
                        "https://png.pngtree.com/png-vector/20240829/ourmid/pngtree-delicious-and-testy-cheese-burger-png-image_13659847.png",
                        "D Burger",
                        "30$",
                        4.7f
                    )
                )
                foodItems.add(
                    FoodItem(
                        "https://png.pngtree.com/png-vector/20240829/ourmid/pngtree-delicious-and-testy-cheese-burger-png-image_13659847.png",
                        "E Burger",
                        "30$",
                        4.7f
                    )
                )
                foodItems.add(
                    FoodItem(
                        "https://png.pngtree.com/png-vector/20240829/ourmid/pngtree-delicious-and-testy-cheese-burger-png-image_13659847.png",
                        "F Burger",
                        "30$",
                        4.7f
                    )
                )
                foodItems.add(
                    FoodItem(
                        "https://png.pngtree.com/png-vector/20240829/ourmid/pngtree-delicious-and-testy-cheese-burger-png-image_13659847.png",
                        "G Burger",
                        "30$",
                        4.7f
                    )
                )
                foodItems.add(
                    FoodItem(
                        "https://png.pngtree.com/png-vector/20240829/ourmid/pngtree-delicious-and-testy-cheese-burger-png-image_13659847.png",
                        "h Burger",
                        "30$",
                        4.7f
                    )
                )
            }

            "Chicken" -> {
                foodItems.add(
                    FoodItem(
                        "https://png.pngtree.com/png-vector/20240829/ourmid/pngtree-delicious-and-testy-cheese-burger-png-image_13659847.png",
                        "Fried Chicken",
                        "32$",
                        2.5f
                    )
                )
                foodItems.add(
                    FoodItem(
                        "https://png.pngtree.com/png-vector/20240829/ourmid/pngtree-delicious-and-testy-cheese-burger-png-image_13659847.png",
                        "Grilled Chicken",
                        "28$",
                        3.8f
                    )
                )
                foodItems.add(
                    FoodItem(
                        "https://png.pngtree.com/png-vector/20240829/ourmid/pngtree-delicious-and-testy-cheese-burger-png-image_13659847.png",
                        "H Chicken",
                        "28$",
                        3.8f
                    )
                )
                foodItems.add(
                    FoodItem(
                        "https://png.pngtree.com/png-vector/20240829/ourmid/pngtree-delicious-and-testy-cheese-burger-png-image_13659847.png",
                        "G Chicken",
                        "28$",
                        3.8f
                    )
                )
                foodItems.add(
                    FoodItem(
                        "https://png.pngtree.com/png-vector/20240829/ourmid/pngtree-delicious-and-testy-cheese-burger-png-image_13659847.png",
                        "F Chicken",
                        "28$",
                        3.8f
                    )
                )
                foodItems.add(
                    FoodItem(
                        "https://png.pngtree.com/png-vector/20240829/ourmid/pngtree-delicious-and-testy-cheese-burger-png-image_13659847.png",
                        "E Chicken",
                        "28$",
                        3.8f
                    )
                )
                foodItems.add(
                    FoodItem(
                        "https://png.pngtree.com/png-vector/20240829/ourmid/pngtree-delicious-and-testy-cheese-burger-png-image_13659847.png",
                        "D Chicken",
                        "28$",
                        3.8f
                    )
                )
                foodItems.add(
                    FoodItem(
                        "https://png.pngtree.com/png-vector/20240829/ourmid/pngtree-delicious-and-testy-cheese-burger-png-image_13659847.png",
                        "C Chicken",
                        "28$",
                        3.8f
                    )
                )
                foodItems.add(
                    FoodItem(
                        "https://png.pngtree.com/png-vector/20240829/ourmid/pngtree-delicious-and-testy-cheese-burger-png-image_13659847.png",
                        "B Chicken",
                        "28$",
                        3.8f
                    )
                )
                foodItems.add(
                    FoodItem(
                        "https://png.pngtree.com/png-vector/20240829/ourmid/pngtree-delicious-and-testy-cheese-burger-png-image_13659847.png",
                        "A Chicken",
                        "28$",
                        3.8f
                    )
                )
            }
        }
        foodAdapter.notifyDataSetChanged()
    }

    override fun onClick(categoryItem: CategoryItem) {
        loadDataFood(categoryItem)
        foodAdapter.setSelectedItem(-1)
    }

}