package com.example.constructor.ui.constructor.model

import com.example.constructor.domain.model.Category

data class CategoryItem(
    val id: Int = 0,
    val title: String = "Рамы",
    val selected: Boolean = false,
    val category: Category = Category.POWER_RACK,
)