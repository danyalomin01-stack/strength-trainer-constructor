package com.example.constructor.ui.constructor.model

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.constructor.ConstructorApplication
import com.example.constructor.domain.usecase.constructor.AddEquipmentUseCase
import com.example.constructor.domain.usecase.constructor.GetConfigurationUseCase
import com.example.constructor.domain.usecase.constructor.ResetConfigurationUseCase
import com.example.constructor.domain.usecase.equipment.GetCategoriesUseCase
import com.example.constructor.domain.usecase.equipment.GetEquipmentUseCase
import com.example.constructor.ui.constructor.ConstructorViewModel

object ConstructorViewModelFactory {
    val Factory = viewModelFactory {
        initializer {
            val application = constructorApplication()
            val container = application.container
            ConstructorViewModel(
                addEquipmentUseCase = container.addEquipmentUseCase,
                getCategoriesUseCase = container.getCategoriesUseCase,
                getEquipmentUseCase = container.getEquipmentUseCase,
                getConfigurationUseCase = container.getConfigurationUseCase,
                resetConfigurationUseCase = container.resetConfigurationUseCase,
                deleteEquipmentUseCase = container.deleteEquipmentUseCase,
                calculateTotalPriceUseCase = container.calculateTotalPriceUseCase,
                calculateEquipmentCountUseCase = container.calculateEquipmentCountUseCase,
                calculateAssemblyDimensionsUseCase = container.calculateAssemblyDimensionsUseCase
            )
        }
    }
}

fun CreationExtras.constructorApplication(): ConstructorApplication =
    (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as ConstructorApplication)