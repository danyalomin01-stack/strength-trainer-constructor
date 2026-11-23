package com.example.constructor.domain.usecase.constructor

import com.example.constructor.domain.repository.ConstructorRepository


class ResetConfigurationUseCase(
    private val repository: ConstructorRepository
) {
    operator fun invoke(){
        repository.resetConfiguration()
    }
}