package com.example.constructor.domain.model

data class ConstructorConfiguration(
    val baseEquipment: Equipment? = null,
    val equipment: List<ConfiguredEquipment> = emptyList()
)