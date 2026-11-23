package com.example.constructor.domain.usecase.equipment

import com.example.constructor.domain.model.Category
import com.example.constructor.domain.repository.EquipmentRepository
import kotlinx.coroutines.flow.Flow

class GetCategoriesUseCase(
    private val repository: EquipmentRepository
) {
    operator fun invoke(): List<Category>{
        return repository.getCategoryList()
    }
}