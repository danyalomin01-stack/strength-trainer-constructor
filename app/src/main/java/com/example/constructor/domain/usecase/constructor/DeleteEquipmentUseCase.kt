package com.example.constructor.domain.usecase.constructor

import com.example.constructor.domain.model.Equipment
import com.example.constructor.domain.repository.ConstructorRepository

class DeleteEquipmentUseCase(
    private val repository: ConstructorRepository
) {
    operator fun invoke(equipment: Equipment){
        repository.deleteEquipment(equipment)
    }
}