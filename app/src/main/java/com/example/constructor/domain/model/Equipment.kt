package com.example.constructor.domain.model

data class Equipment(
    val id: Int,
    val name: String,
    val description: String,
    val price: Double,
    val category: Category,
    val attachmentPoints: List<AttachmentPoint>
)
