package com.example.constructor.domain.model


data class AttachmentPoint(
    //val id: Int = -1,
    val position: EquipmentPosition = EquipmentPosition(),
    val rotation: EquipmentPosition = EquipmentPosition(),
    val zone: Zone? = null
)