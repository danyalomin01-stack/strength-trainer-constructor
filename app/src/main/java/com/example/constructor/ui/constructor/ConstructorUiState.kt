package com.example.constructor.ui.constructor

import com.example.constructor.domain.model.ConstructorConfiguration
import com.example.constructor.ui.constructor.model.BottomBarUiState
import com.example.constructor.ui.constructor.model.CategoryItem
import com.example.constructor.ui.constructor.model.EquipmentItem

data class ConstructorUiState(
    val listCategories: List<CategoryItem> = emptyList(),
    val listItems: List<EquipmentItem> = emptyList(),
    val configuration: ConstructorConfiguration = ConstructorConfiguration(),
    val bottomBarUiState: BottomBarUiState = BottomBarUiState(),
    val itemSelected: EquipmentItem = EquipmentItem()
)
