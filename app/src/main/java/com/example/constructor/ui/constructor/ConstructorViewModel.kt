package com.example.constructor.ui.constructor

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.constructor.domain.model.AttachmentPoint
import com.example.constructor.domain.model.Bounds3D
import com.example.constructor.domain.model.CategoryType
import com.example.constructor.domain.model.Dimensions
import com.example.constructor.domain.model.Equipment
import com.example.constructor.domain.usecase.constructor.AddEquipmentUseCase
import com.example.constructor.domain.usecase.constructor.CalculateAssemblyDimensionsUseCase
import com.example.constructor.domain.usecase.constructor.CalculateEquipmentCountUseCase
import com.example.constructor.domain.usecase.constructor.CalculateTotalPriceUseCase
import com.example.constructor.domain.usecase.constructor.DeleteEquipmentUseCase
import com.example.constructor.domain.usecase.constructor.GetConfigurationUseCase
import com.example.constructor.domain.usecase.constructor.ResetConfigurationUseCase
import com.example.constructor.domain.usecase.equipment.GetCategoriesUseCase
import com.example.constructor.domain.usecase.equipment.GetEquipmentUseCase
import com.example.constructor.ui.constructor.model.CategoryItem
import com.example.constructor.ui.constructor.model.EquipmentItem
import com.example.constructor.ui.constructor.model.AttachmentOption
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ConstructorViewModel(
    private val addEquipmentUseCase: AddEquipmentUseCase,
    private val deleteEquipmentUseCase: DeleteEquipmentUseCase,
    private val calculateTotalPriceUseCase: CalculateTotalPriceUseCase,
    private val calculateEquipmentCountUseCase: CalculateEquipmentCountUseCase,
    private val getCategoriesUseCase: GetCategoriesUseCase,
    private val getEquipmentUseCase: GetEquipmentUseCase,
    private val getConfigurationUseCase: GetConfigurationUseCase,
    private val resetConfigurationUseCase: ResetConfigurationUseCase,
    private val calculateAssemblyDimensionsUseCase: CalculateAssemblyDimensionsUseCase
): ViewModel() {
    private val _uiState: MutableStateFlow<ConstructorUiState> = MutableStateFlow(ConstructorUiState())
    val uiState: StateFlow<ConstructorUiState> = _uiState.asStateFlow()
    var showAttachmentOptions by mutableStateOf(false)
    private var boundsByItemId = mutableMapOf<Int, Bounds3D>()


    init{
        observeConfiguration()
        updateEquipmentList(CategoryType.POWER_RACK)
    }

    private fun loadCategories(category: CategoryType){
        _uiState.update { state ->
            state.copy(
                listCategories = getCategoriesUseCase().map {
                    CategoryItem(
                        category = it,
                        selected = it.category == category
                    )
                }
            )
        }
    }
    fun updateEquipmentList(category: CategoryType){
        loadCategories(category)
        val equipmentList = getEquipmentUseCase(category,_uiState.value.configuration)
        _uiState.update { state ->
            state.copy(
                listItems = equipmentList.map { equipment ->
                    EquipmentItem(
                        equipment = equipment,
                        selected = state.configuration.equipment.any{
                            it.equipment.id == equipment.id
                        },
                        image = EquipmentImages.images[equipment.id] ?: EquipmentImages.placeholder,
                        position = equipment.listPosition[0],
                        attachmentOptions = equipment.listPosition.map {
                            AttachmentOption(
                                attachmentPoint = it
                            )
                        }
                    )
                },
            )
        }
    }

    fun updateBounds(itemId: Int, bounds: Bounds3D) {
        val isInstalled = _uiState.value.configuration.equipment
            .any { it.equipment.id == itemId }

        if (!isInstalled) return
        boundsByItemId[itemId] = bounds
        recalculateDimensions()
    }

    private fun recalculateDimensions() {
        var result: Pair<Dimensions, Bounds3D>? = null

        for (bounds in boundsByItemId.values) {
            result = calculateAssemblyDimensionsUseCase(bounds, result?.second)
        }

        val dimensions = result?.first ?: Dimensions()

        _uiState.update { state ->
            state.copy(
                bottomBarUiState = state.bottomBarUiState.copy(
                    totalDimensions = dimensions,
                ),
            )
        }
    }

    fun addEquipment(equipment: Equipment, attachmentPoint: AttachmentPoint): Equipment? {
        _uiState.update { state ->
            state.copy(
                itemSelected = state.itemSelected.copy(
                    attachmentOptions = state.itemSelected.attachmentOptions.map {
                        it.copy(
                            selected = it.attachmentPoint == attachmentPoint
                        )
                    }
                )
            )
        }
        return addEquipmentUseCase(equipment,attachmentPoint)
    }

    fun deleteEquipment(equipment: Equipment) {
        deleteEquipmentUseCase(equipment)
    }
    private fun observeConfiguration(){
        viewModelScope.launch {
            getConfigurationUseCase().collect { configuration ->
                _uiState.update { state ->
                    state.copy(
                        configuration = configuration,
                        bottomBarUiState = state.bottomBarUiState.copy(
                            totalAmount = calculateTotalPriceUseCase(),
                            quantity = calculateEquipmentCountUseCase()
                        ),
                        listItems = state.listItems.map { item ->
                            item.copy(
                                selected = configuration.equipment.any{
                                    item.equipment.id == it.equipment.id
                                }
                            )
                        }
                    )
                }
                val installedIds = configuration.equipment
                    .map { it.equipment.id }
                    .toSet()

                if (boundsByItemId.keys.retainAll(installedIds)) {
                    recalculateDimensions()
                }
            }
        }
    }

    fun updateItemSelectedList(item: EquipmentItem){
        _uiState.update { state ->
            state.copy(
                itemSelected = item
            )
        }
        updateShowAttachmentOptions()
    }

    fun updateShowAttachmentOptions(){
        showAttachmentOptions = !showAttachmentOptions
    }

    fun reset(){
        if(showAttachmentOptions) showAttachmentOptions = !showAttachmentOptions
        resetConfigurationUseCase()
        _uiState.value = ConstructorUiState()
        updateEquipmentList(CategoryType.POWER_RACK)
        boundsByItemId = mutableMapOf()
    }
}


