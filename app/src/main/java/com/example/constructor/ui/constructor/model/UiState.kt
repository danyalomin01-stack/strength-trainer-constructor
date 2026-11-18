package com.example.constructor.ui.constructor.model

import com.example.constructor.ui.constructor.BottomBarUiState
import com.example.constructor.ui.constructor.CategoryItem
import com.example.constructor.ui.constructor.EquipmentItem
import com.example.constructor.ui.constructor.SceneModel

data class UiState(
    val listCategories: List<CategoryItem> = categoryList,
    val listItems: List<EquipmentItem> = emptyList(),
    val listModels: List<SceneModel> = emptyList(),
    val bottomBarUiState: BottomBarUiState = BottomBarUiState(),
    val itemSelected: EquipmentItem = EquipmentItem()
)
