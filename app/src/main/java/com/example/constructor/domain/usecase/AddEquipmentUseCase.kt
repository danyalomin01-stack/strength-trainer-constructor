package com.example.constructor.domain.usecase

import com.example.constructor.domain.model.Equipment
import com.example.constructor.domain.repository.ConstructorRepository


class AddEquipmentUseCase(
    private val repository: ConstructorRepository
) {
    operator fun invoke(equipment: Equipment){

    }
}