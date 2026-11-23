package com.example.constructor.ui.constructor.model

import com.example.constructor.domain.model.Dimensions

data class BottomBarUiState(
    val totalAmount: Double = 0.0,
    val quantity: Int = 0,
    val totalDimensions: Dimensions = Dimensions()
)