package com.example.constructor.data.di

import com.example.constructor.domain.repository.ConstructorRepository
import com.example.constructor.domain.repository.EquipmentRepository
import kotlin.getValue
import com.example.constructor.data.repository.ConstructorRepositoryImpl
import com.example.constructor.data.repository.EquipmentRepositoryImpl
import com.example.constructor.domain.usecase.constructor.AddEquipmentUseCase
import com.example.constructor.domain.usecase.constructor.CalculateAssemblyDimensionsUseCase
import com.example.constructor.domain.usecase.constructor.CalculateEquipmentCountUseCase
import com.example.constructor.domain.usecase.constructor.CalculateTotalPriceUseCase
import com.example.constructor.domain.usecase.constructor.DeleteEquipmentUseCase
import com.example.constructor.domain.usecase.constructor.GetConfigurationUseCase
import com.example.constructor.domain.usecase.constructor.ResetConfigurationUseCase
import com.example.constructor.domain.usecase.equipment.GetCategoriesUseCase
import com.example.constructor.domain.usecase.equipment.GetEquipmentUseCase

class AppDataContainer: AppContainer {
    override val constructorRepository: ConstructorRepository by lazy {
        ConstructorRepositoryImpl()
    }
    override val equipmentRepository: EquipmentRepository by lazy {
        EquipmentRepositoryImpl()
    }
    override val getCategoriesUseCase by lazy {
        GetCategoriesUseCase(equipmentRepository)
    }
    override val getEquipmentUseCase by lazy {
        GetEquipmentUseCase(equipmentRepository)
    }
     override val addEquipmentUseCase by lazy {
         AddEquipmentUseCase(constructorRepository)
     }
    override val deleteEquipmentUseCase by lazy {
        DeleteEquipmentUseCase(constructorRepository)
    }
    override val calculateTotalPriceUseCase by lazy {
        CalculateTotalPriceUseCase(constructorRepository)
    }
    override val calculateEquipmentCountUseCase by lazy {
        CalculateEquipmentCountUseCase(constructorRepository)
    }
    override val calculateAssemblyDimensionsUseCase by lazy {
        CalculateAssemblyDimensionsUseCase()
    }

     override val getConfigurationUseCase by lazy {
         GetConfigurationUseCase(constructorRepository)
     }
     override val resetConfigurationUseCase by lazy {
         ResetConfigurationUseCase(constructorRepository)
     }
}