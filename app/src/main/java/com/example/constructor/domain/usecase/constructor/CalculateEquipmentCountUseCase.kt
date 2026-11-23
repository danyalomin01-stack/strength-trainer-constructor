package com.example.constructor.domain.usecase.constructor

import com.example.constructor.domain.model.ConstructorConfiguration
import com.example.constructor.domain.repository.ConstructorRepository

class CalculateEquipmentCountUseCase(
    private val repository: ConstructorRepository
) {
    operator fun invoke(): Int{
        return repository.getCurrentConfiguration().equipment.size
    }
}