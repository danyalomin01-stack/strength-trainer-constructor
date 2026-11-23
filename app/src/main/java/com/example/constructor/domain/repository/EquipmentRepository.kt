package com.example.constructor.domain.repository

import com.example.constructor.domain.model.Category
import com.example.constructor.domain.model.Equipment
import kotlinx.coroutines.flow.Flow

interface EquipmentRepository {
    fun getCategoryList(): List<Category>
    fun getEquipmentList(): List<Equipment>
}