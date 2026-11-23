package com.example.constructor.ui.constructor

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.core.R
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.constructor.data.repository.ConstructorRepositoryImpl
import com.example.constructor.data.repository.EquipmentRepositoryImpl
import com.example.constructor.domain.model.AttachmentPoint
import com.example.constructor.domain.model.Bounds3D
import com.example.constructor.domain.model.Category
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
import com.example.constructor.ui.constructor.model.BottomBarUiState
import com.example.constructor.ui.constructor.model.CategoryItem
import com.example.constructor.ui.constructor.model.EquipmentItem
import com.example.constructor.ui.constructor.model.PositionItem
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.collections.copy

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
                        listPosition = equipment.listPosition.map {
                            PositionItem(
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

    fun removeBounds(itemId: Int) {
        boundsByItemId.remove(itemId)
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
                    listPosition = state.itemSelected.listPosition.map {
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























//    fun updateSelectedCategory(item: CategoryItem){
//        _uiState.update {state->
//            state.copy(
//                listCategories = state.listCategories.map {
//                    it.copy(selected = it.category==item.category)
//                },
//            )
//        }
//        updateListItems(item)
//    }
//    private fun updateListItems(item: CategoryItem){
//        _uiState.update { state ->
//            state.copy(
//                listItems = listItems.filter {
//                    it.category == item.category
//                }
//            )
//        }
//    }
//    fun updateShowAttachmentOptions(){
//        showAttachmentOptions = !showAttachmentOptions
//    }
//    fun updateItemSelectedList(item: EquipmentItem){
//        _uiState.update { state ->
//            state.copy(
//                itemSelected = item
//            )
//        }
//        updateShowAttachmentOptions()
//    }
//    fun addSceneModel(item: EquipmentItem, position: Position){
//        //if(_uiState.value.listModels.any{it.item.id==item.id}) return
//        if(_uiState.value.configuration.any{it.position==position}) return
//
//        listItems = updateItemSelectedList(listItems,item,true)
//
//        _uiState.update { state ->
//            state.copy(
//                configuration = state.configuration + SceneModel(item,position),
//                bottomBarUiState = state.bottomBarUiState.copy(
//                    totalAmount = state.bottomBarUiState.totalAmount + item.price,
//                    quantity = state.bottomBarUiState.quantity + 1
//                ),
//                listItems = updateItemSelectedList(state.listItems,item,true),
//
//            )
//        }
//    }
//    fun deleteSceneModel(item: EquipmentItem){
//        if(_uiState.value.configuration.none{it.item.id==item.id}) return
//
//        listItems = updateItemSelectedList(listItems,item,false)
//
//        _uiState.update { state ->
//            state.copy(
//                configuration = state.configuration.filter { it.item.id != item.id },
//                bottomBarUiState = state.bottomBarUiState.copy(
//                    totalAmount = state.bottomBarUiState.totalAmount - item.price,
//                    quantity = state.bottomBarUiState.quantity - 1
//                ),
//                listItems = updateItemSelectedList(state.listItems,item,false)
//            )
//        }
//    }
////    fun changePosition(item: EquipmentItem, position: Position): Pair<EquipmentItem, Boolean>{
////        _uiState.value.listModels.forEach{
////            if(it.item.id==item.id && it.position==position) return Pair(item,true)
////            if(it.position==position) return Pair(it.item,false)
////        }
////
////        if(_uiState.value.listModels.none{it.item.id == item.id}){
////            listItems = updateItemSelectedList(listItems,item,true)
////            _uiState.update { state ->
////                state.copy(
////                    listModels = state.listModels + SceneModel(item,position),
////                    bottomBarUiState = state.bottomBarUiState.copy(
////                        totalAmount = state.bottomBarUiState.totalAmount + item.price,
////                        quantity = state.bottomBarUiState.quantity + 1
////                    ),
////                    listItems = updateItemSelectedList(state.listItems,item,true),
////                    itemSelected = state.itemSelected.copy(
////                        listPosition = state.itemSelected.listPosition.map {
////                            it.copy(selected = it.position==position)
////                        }
////                    )
////                    )
////            }
////        }
////        else{
////            _uiState.update { state ->
////                state.copy(
////                    listModels = state.listModels.map {
////                        if (it.item.id == item.id)
////                            it.copy(position = position)
////                        else
////                            it
////                    },
////                    itemSelected = state.itemSelected.copy(
////                        listPosition = state.itemSelected.listPosition.map {
////                            it.copy(selected = it.position==position)
////                        }
////                    )
////                )
////            }
////        }
////        return Pair(item,true)
////    }
//    fun changePosition(item: EquipmentItem, position: Position): EquipmentItem? {
//        val state = _uiState.value
//
//        val occupied = state.configuration.firstOrNull {
//            it.position == position && it.item.id != item.id
//        }?.item
//        if (occupied != null) return occupied
//
//        if (state.configuration.any { it.item.id == item.id && it.position == position }) return null
//
//        val alreadyAdded = state.configuration.any { it.item.id == item.id }
//        val updatedModels = if (alreadyAdded) {
//            state.configuration.map {
//                if (it.item.id == item.id) it.copy(position = position) else it
//            }
//        } else {
//            listItems = updateItemSelectedList(listItems, item, true)
//            state.configuration + SceneModel(item, position)
//        }
//        _uiState.update { current ->
//            current.copy(
//                configuration = updatedModels,
//                bottomBarUiState = if (alreadyAdded) current.bottomBarUiState else
//                    current.bottomBarUiState.copy(
//                        totalAmount = current.bottomBarUiState.totalAmount + item.price,
//                        quantity = current.bottomBarUiState.quantity + 1
//                    ),
//                listItems = if (alreadyAdded) current.listItems else
//                    updateItemSelectedList(current.listItems, item, true),
//                itemSelected = (current.itemSelected ?: item).let { selected ->
//                    selected.copy(
//                        listPosition = selected.listPosition.map {
//                            it.copy(selected = it.position == position)
//                        }
//                    )
//                }
//            )
//        }
//        return null
//    }
//    private fun updateItemSelectedList(
//        items: List<EquipmentItem>,
//        item: EquipmentItem,
//        selected: Boolean
//    ): List<EquipmentItem> {
//        return items.map {
//            if (it.id == item.id) {
//                it.copy(selected = selected)
//            } else {
//                it
//            }
//        }
//    }
//    fun reset(){
//        if(showAttachmentOptions) showAttachmentOptions = !showAttachmentOptions
//        listItems = equipmentItems
//        _uiState.value = ConstructorUiState()
//        updateSelectedCategory(CategoryItem())
//
//    }
//    init{
//        updateSelectedCategory(CategoryItem())
//    }
}


