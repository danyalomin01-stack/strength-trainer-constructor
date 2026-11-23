package com.example.constructor.domain.usecase.constructor

import com.example.constructor.domain.model.ConstructorConfiguration
import com.example.constructor.domain.repository.ConstructorRepository

class CalculateTotalPriceUseCase(
    private val repository: ConstructorRepository
) {
    operator fun invoke(): Double{
        return repository.getCurrentConfiguration().equipment.sumOf { it.equipment.price }
    }
}