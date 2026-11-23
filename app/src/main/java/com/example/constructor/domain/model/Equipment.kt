package com.example.constructor.domain.model

data class Equipment(
    val id: Int = -1,
    val name: String = "",
    val description: String = "",
    val price: Double = 0.0,
    val category: CategoryType = CategoryType.POWER_RACK,
    val modelInstance: String = "",
    val scaleToUnits: Float = 0f,
    val listPosition: List<AttachmentPoint> = emptyList(),
    val dimensions: Dimensions = Dimensions(),
    val compatibleRackIds: List<Int> = emptyList(),
)
