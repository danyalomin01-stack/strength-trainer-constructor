package com.example.constructor.domain.usecase.equipment

import com.example.constructor.domain.model.CategoryType
import com.example.constructor.domain.model.ConstructorConfiguration
import com.example.constructor.domain.model.Equipment
import com.example.constructor.domain.repository.EquipmentRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class GetEquipmentUseCase(
    private val repository: EquipmentRepository
) {
    operator fun invoke(category: CategoryType,configuration: ConstructorConfiguration): List<Equipment>{
        if(category == CategoryType.POWER_RACK) {
            return repository.getEquipmentList().filter { item ->
                item.category == category
            }
        }
        val rackId = configuration.baseEquipment?.id ?: return emptyList()
        return repository.getEquipmentList().filter {item ->
            item.category == category && rackId in item.compatibleRackIds
        }
    }
}