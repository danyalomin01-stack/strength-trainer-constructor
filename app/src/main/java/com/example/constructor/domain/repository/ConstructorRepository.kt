package com.example.constructor.domain.repository

import com.example.constructor.domain.model.AttachmentPoint
import com.example.constructor.domain.model.ConfiguredEquipment
import com.example.constructor.domain.model.ConstructorConfiguration
import com.example.constructor.domain.model.Equipment
import kotlinx.coroutines.flow.Flow

interface ConstructorRepository {
    fun getConfiguration(): Flow<ConstructorConfiguration>
    fun getCurrentConfiguration(): ConstructorConfiguration
    fun addEquipment(equipment: Equipment, attachmentPoint: AttachmentPoint)
    fun deleteEquipment(equipment: Equipment)
    fun resetConfiguration()
}