package com.example.constructor.domain.usecase.constructor

import com.example.constructor.domain.model.ConfiguredEquipment
import com.example.constructor.domain.model.ConstructorConfiguration
import com.example.constructor.domain.repository.ConstructorRepository
import kotlinx.coroutines.flow.Flow

class GetConfigurationUseCase(
    private val repository: ConstructorRepository
) {
    operator fun invoke(): Flow<ConstructorConfiguration>{
        return repository.getConfiguration()
    }
}