package com.example.constructor.data.repository

import com.example.constructor.domain.model.AttachmentPoint
import com.example.constructor.domain.model.CategoryType
import com.example.constructor.domain.model.ConfiguredEquipment
import com.example.constructor.domain.model.ConstructorConfiguration
import com.example.constructor.domain.model.Equipment
import com.example.constructor.domain.model.findConflict
import com.example.constructor.domain.repository.ConstructorRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update

class ConstructorRepositoryImpl: ConstructorRepository {
    private val configuration = MutableStateFlow(ConstructorConfiguration())

    override fun getConfiguration(): Flow<ConstructorConfiguration> {
        return configuration
    }

    override fun getCurrentConfiguration(): ConstructorConfiguration {
        return configuration.value
    }

    override fun addEquipment(equipment: Equipment, attachmentPoint: AttachmentPoint) {
        configuration.update { state ->
            state.copy(
                baseEquipment = if (equipment.category == CategoryType.POWER_RACK) equipment else state.baseEquipment,
                equipment = state.equipment.filter { it.equipment.id != equipment.id } +
                        ConfiguredEquipment(equipment, attachmentPoint)
            )
        }
    }

    override fun deleteEquipment(equipment: Equipment) {
        configuration.update { state ->
            if(equipment.category == CategoryType.POWER_RACK)
                ConstructorConfiguration()
            else{
                state.copy(
                    equipment = state.equipment.filter { it.equipment.id != equipment.id }
                )
            }
        }
    }

    override fun resetConfiguration() {
        configuration.value = ConstructorConfiguration()
    }
}