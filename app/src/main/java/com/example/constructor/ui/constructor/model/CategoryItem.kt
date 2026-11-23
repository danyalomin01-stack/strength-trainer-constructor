package com.example.constructor.ui.constructor.model

import com.example.constructor.domain.model.Category

data class CategoryItem(
    val category: Category,
    val selected: Boolean = false
)