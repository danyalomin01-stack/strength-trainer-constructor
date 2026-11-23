package com.example.constructor.data.di

import com.example.constructor.domain.repository.ConstructorRepository
import com.example.constructor.domain.repository.EquipmentRepository
import com.example.constructor.domain.usecase.constructor.AddEquipmentUseCase
import com.example.constructor.domain.usecase.constructor.CalculateAssemblyDimensionsUseCase
import com.example.constructor.domain.usecase.constructor.CalculateEquipmentCountUseCase
import com.example.constructor.domain.usecase.constructor.CalculateTotalPriceUseCase
import com.example.constructor.domain.usecase.constructor.DeleteEquipmentUseCase
import com.example.constructor.domain.usecase.constructor.GetConfigurationUseCase
import com.example.constructor.domain.usecase.constructor.ResetConfigurationUseCase
import com.example.constructor.domain.usecase.equipment.GetCategoriesUseCase
import com.example.constructor.domain.usecase.equipment.GetEquipmentUseCase

interface AppContainer {
    val constructorRepository: ConstructorRepository
    val equipmentRepository: EquipmentRepository
    val addEquipmentUseCase: AddEquipmentUseCase
    val deleteEquipmentUseCase: DeleteEquipmentUseCase
    val calculateTotalPriceUseCase: CalculateTotalPriceUseCase
    val calculateEquipmentCountUseCase: CalculateEquipmentCountUseCase
    val calculateAssemblyDimensionsUseCase: CalculateAssemblyDimensionsUseCase
    val getCategoriesUseCase: GetCategoriesUseCase
    val getEquipmentUseCase: GetEquipmentUseCase
    val getConfigurationUseCase: GetConfigurationUseCase
    val resetConfigurationUseCase: ResetConfigurationUseCase
}
