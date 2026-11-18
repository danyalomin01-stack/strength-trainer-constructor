package com.example.constructor.ui.constructor

import androidx.annotation.DrawableRes
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.constructor.R
import io.github.sceneview.math.Position
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ConstructorViewModel: ViewModel() {
    private val _uiState: MutableStateFlow<UiState> = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()
    var showAttachmentOptions by mutableStateOf(false)

    private var listItems = equipmentItems
    fun updateSelectedCategory(item: CategoryItem){
        _uiState.update {state->
            state.copy(
                listCategories = state.listCategories.map {
                    it.copy(selected = it.category==item.category)
                },
            )
        }
        updateListItems(item)
    }
    private fun updateListItems(item: CategoryItem){
        _uiState.update { state ->
            state.copy(
                listItems = listItems.filter {
                    it.category == item.category
                }
            )
        }
    }
    fun updateShowAttachmentOptions(){
        showAttachmentOptions = !showAttachmentOptions
    }
    fun updateItemSelectedList(item: EquipmentItem){
        _uiState.update { state ->
            state.copy(
                itemSelected = item
            )
        }
        updateShowAttachmentOptions()
    }
    fun addSceneModel(item: EquipmentItem, position: Position){
        //if(_uiState.value.listModels.any{it.item.id==item.id}) return
        if(_uiState.value.listModels.any{it.position==position}) return

        listItems = updateItemSelectedList(listItems,item,true)

        _uiState.update { state ->
            state.copy(
                listModels = state.listModels + SceneModel(item,position),
                bottomBarUiState = state.bottomBarUiState.copy(
                    totalAmount = state.bottomBarUiState.totalAmount + item.price,
                    quantity = state.bottomBarUiState.quantity + 1
                ),
                listItems = updateItemSelectedList(state.listItems,item,true),

            )
        }
    }
    fun deleteSceneModel(item: EquipmentItem){
        if(_uiState.value.listModels.none{it.item.id==item.id}) return

        listItems = updateItemSelectedList(listItems,item,false)

        _uiState.update { state ->
            state.copy(
                listModels = state.listModels.filter { it.item.id != item.id },
                bottomBarUiState = state.bottomBarUiState.copy(
                    totalAmount = state.bottomBarUiState.totalAmount - item.price,
                    quantity = state.bottomBarUiState.quantity - 1
                ),
                listItems = updateItemSelectedList(state.listItems,item,false)
            )
        }
    }
//    fun changePosition(item: EquipmentItem, position: Position): Pair<EquipmentItem, Boolean>{
//        _uiState.value.listModels.forEach{
//            if(it.item.id==item.id && it.position==position) return Pair(item,true)
//            if(it.position==position) return Pair(it.item,false)
//        }
//
//        if(_uiState.value.listModels.none{it.item.id == item.id}){
//            listItems = updateItemSelectedList(listItems,item,true)
//            _uiState.update { state ->
//                state.copy(
//                    listModels = state.listModels + SceneModel(item,position),
//                    bottomBarUiState = state.bottomBarUiState.copy(
//                        totalAmount = state.bottomBarUiState.totalAmount + item.price,
//                        quantity = state.bottomBarUiState.quantity + 1
//                    ),
//                    listItems = updateItemSelectedList(state.listItems,item,true),
//                    itemSelected = state.itemSelected.copy(
//                        listPosition = state.itemSelected.listPosition.map {
//                            it.copy(selected = it.position==position)
//                        }
//                    )
//                    )
//            }
//        }
//        else{
//            _uiState.update { state ->
//                state.copy(
//                    listModels = state.listModels.map {
//                        if (it.item.id == item.id)
//                            it.copy(position = position)
//                        else
//                            it
//                    },
//                    itemSelected = state.itemSelected.copy(
//                        listPosition = state.itemSelected.listPosition.map {
//                            it.copy(selected = it.position==position)
//                        }
//                    )
//                )
//            }
//        }
//        return Pair(item,true)
//    }
    fun changePosition(item: EquipmentItem, position: Position): EquipmentItem? {
        val state = _uiState.value

        val occupied = state.listModels.firstOrNull {
            it.position == position && it.item.id != item.id
        }?.item
        if (occupied != null) return occupied

        if (state.listModels.any { it.item.id == item.id && it.position == position }) return null

        val alreadyAdded = state.listModels.any { it.item.id == item.id }
        val updatedModels = if (alreadyAdded) {
            state.listModels.map {
                if (it.item.id == item.id) it.copy(position = position) else it
            }
        } else {
            listItems = updateItemSelectedList(listItems, item, true)
            state.listModels + SceneModel(item, position)
        }
        _uiState.update { current ->
            current.copy(
                listModels = updatedModels,
                bottomBarUiState = if (alreadyAdded) current.bottomBarUiState else
                    current.bottomBarUiState.copy(
                        totalAmount = current.bottomBarUiState.totalAmount + item.price,
                        quantity = current.bottomBarUiState.quantity + 1
                    ),
                listItems = if (alreadyAdded) current.listItems else
                    updateItemSelectedList(current.listItems, item, true),
                itemSelected = (current.itemSelected ?: item).let { selected ->
                    selected.copy(
                        listPosition = selected.listPosition.map {
                            it.copy(selected = it.position == position)
                        }
                    )
                }
            )
        }
        return null
    }
    private fun updateItemSelectedList(
        items: List<EquipmentItem>,
        item: EquipmentItem,
        selected: Boolean
    ): List<EquipmentItem> {
        return items.map {
            if (it.id == item.id) {
                it.copy(selected = selected)
            } else {
                it
            }
        }
    }
    fun reset(){
        if(showAttachmentOptions) showAttachmentOptions = !showAttachmentOptions
        listItems = equipmentItems
        _uiState.value = UiState()
        updateSelectedCategory(CategoryItem())

    }
    init{
        updateSelectedCategory(CategoryItem())
    }
}
data class UiState(
    val listCategories: List<CategoryItem> = list,
    val listItems: List<EquipmentItem> = emptyList(),
    val listModels: List<SceneModel> = emptyList(),
    val bottomBarUiState: BottomBarUiState = BottomBarUiState(),
    val itemSelected: EquipmentItem = EquipmentItem()
)
data class CategoryItem(
    val id: Int = 0,
    val title: String = "Рамы",
    val selected: Boolean = false,
    val category: Category = Category.POWER_RACK,
)
data class EquipmentItem(
    val id: Int = -1,
    val name: String = "",
    val description: String = "",
    val price: Double = 0.0,
    val selected: Boolean = false,
    val category: Category = Category.POWER_RACK,
    @DrawableRes  val image: Int = -1,
    val modelInstance: String = "",
    val scaleToUnits: Float = 0.0f,
    val listPosition: List<PositionItem> = emptyList(),
)
data class Equipment(
    val id: Int,
    val name: String,
    val description: String,
    val price: Double,
    val category: Category,
    val scaleToUnits: Float
)
data class SceneModel(
    val item: EquipmentItem,
    val position: Position
)
data class PositionItem(
    val position: Position,
    val selected: Boolean = false
)

//data class AttachmentPoint(
//    val id: Int,
//    val name: String,
//    val position: EquipmentPosition
//)
//data class EquipmentPosition(
//    val x: Float,
//    val y: Float,
//    val z: Float
//)
//data class PositionItem(
//    val attachmentPoint: AttachmentPoint,
//    val selected: Boolean = false
//)

data class BottomBarUiState(
    val totalAmount: Double = 0.0,
    val quantity: Int = 0,
)

