package com.example.constructor.domain.model

data class Category(
    val id: Int = 0,
    val title: String = "Рамы",
    val category: CategoryType = CategoryType.POWER_RACK,
)
