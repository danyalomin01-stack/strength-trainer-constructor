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
        //if(_uiState.value.listModels.none{it.item.id==item.id}) return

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
    fun changeOfPosition(item: EquipmentItem,position: Position): Pair<EquipmentItem, Boolean>{
        _uiState.value.listModels.forEach{
            if(it.position==position) return Pair(it.item,false)
        }
        if(_uiState.value.listModels.none{it.item.id == item.id}){
            listItems = updateItemSelectedList(listItems,item,true)
            _uiState.update { state ->
                state.copy(
                    listModels = state.listModels + SceneModel(item,position),
                    bottomBarUiState = state.bottomBarUiState.copy(
                        totalAmount = state.bottomBarUiState.totalAmount + item.price,
                        quantity = state.bottomBarUiState.quantity + 1
                    ),
                    listItems = updateItemSelectedList(state.listItems,item,true),
                    itemSelected = state.itemSelected.copy(
                        listPosition = state.itemSelected.listPosition.map {
                            it.copy(selected = it.position==position)
                        }
                    )
                    )
            }
        }
        else{
            _uiState.update { state ->
                state.copy(
                    listModels = state.listModels.map {
                        if (it.item.id == item.id)
                            it.copy(position = position)
                        else
                            it
                    },
                    itemSelected = state.itemSelected.copy(
                        listPosition = state.itemSelected.listPosition.map {
                            it.copy(selected = it.position==position)
                        }
                    )
                )
            }
        }
        return Pair(item,true)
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
data class SceneModel(
    val item: EquipmentItem,
    val position: Position
)
data class PositionItem(
    val position: Position,
    val selected: Boolean = false
)

data class BottomBarUiState(
    val totalAmount: Double = 0.0,
    val quantity: Int = 0,
)

enum class Category {
    POWER_RACK,
    MODULE,
    ATTACHED_PART,
    BENCH,
    PLATFORM,
    HANDLE
}

enum class BindingPositionForAttached{
    TOP,
    MIDDLE,
    BOTTOM
}
private val list = listOf(
    CategoryItem(id = 0, title = "Рамы",category = Category.POWER_RACK),
    CategoryItem(id = 1, title = "Модули", category = Category.MODULE),
    CategoryItem(id = 2, title = "Навесные детали",category = Category.ATTACHED_PART),
    CategoryItem(id = 3, title = "Скамьи",category = Category.BENCH),
    CategoryItem(id = 4, title = "Платформы",category = Category.PLATFORM),
    CategoryItem(id = 5, title = "Сменные рукоятки",category = Category.HANDLE),
)
private val equipmentItems = listOf(
    EquipmentItem(
        id = 1,
        name = "Рама",
        description = "",
        price = 26500.0,
        selected = false,
        category = Category.POWER_RACK,
        image = R.drawable.power_rack,
        modelInstance = "models/power_rack.glb",
        scaleToUnits = 1f,
        listPosition = listOf(
            PositionItem(Position()),
            PositionItem(Position(x=0.1f)),
            PositionItem(Position())
        )

    ),
    EquipmentItem(
        id = 2,
        name = "Рукоятка 1",
        description = "",
        price = 2300.0,
        selected = false,
        category = Category.HANDLE,
        image = R.drawable.handle_rope,
        modelInstance = "models/handle_rope.glb",
        scaleToUnits = 1f,
        listPosition = listOf()
    ),
    EquipmentItem(
        id = 3,
        name = "Рукоятка 2",
        description = "",
        price = 3200.0,
        selected = false,
        category = Category.HANDLE,
        image = R.drawable.handle_v_grip,
        modelInstance = "models/handle_v_grip.glb",
        scaleToUnits = 1f,
        listPosition = listOf()
    ),
    EquipmentItem(
        id = 4,
        name = "Рукоятка 3",
        description = "",
        price = 2700.0,
        selected = false,
        category = Category.HANDLE,
        image = R.drawable.handle_lat_bar,
        modelInstance = "models/handle_lat_bar.glb",
        scaleToUnits = 1f,
        listPosition = listOf()
    ),
    EquipmentItem(
        id = 5,
        name = "Рукоятка 4",
        description = "",
        price = 4100.0,
        selected = false,
        category = Category.HANDLE,
        image = R.drawable.handle_straight_bar,
        modelInstance = "models/handle_straight_bar.glb",
        scaleToUnits = 1f,
        listPosition = listOf()
    ),
    EquipmentItem(
        id = 6,
        name = "Скамья 1",
        description = "",
        price = 8900.0,
        selected = false,
        category = Category.BENCH,
        image = R.drawable.bench,
        modelInstance = "models/bench.glb",
        scaleToUnits = 1f,
        listPosition = listOf()
    ),
    EquipmentItem(
        id = 7,
        name = "Скамья 2",
        description = "",
        price = 9900.0,
        selected = false,
        category = Category.BENCH,
        image = R.drawable.bench_adjustable,
        modelInstance = "models/bench_adjustable.glb",
        scaleToUnits = 1f,
        listPosition = listOf()
    ),
    EquipmentItem(
        id = 8,
        name = "J-крюки",
        description = "",
        price = 3000.0,
        selected = false,
        category = Category.ATTACHED_PART,
        image = R.drawable.j_hook,
        modelInstance = "models/j_hook_pair.glb",
        scaleToUnits = 1f,
        listPosition = listOf()
    ),
    EquipmentItem(
        id = 9,
        name = "Турник",
        description = "",
        price = 4200.0,
        selected = false,
        category = Category.ATTACHED_PART,
        image = R.drawable.pullup_bar,
        modelInstance = "models/pullup_bar.glb",
        scaleToUnits = 0.6215f,
        listPosition = listOf(
            PositionItem(Position(x = 0f, y = 0.85f, z = 0.23788f)),
            PositionItem(Position(x = 0f, y = 0.61f, z = 0.23788f)),
        )
    ),
    EquipmentItem(
        id = 10,
        name = "Страховочные упоры",
        description = "",
        price = 6700.0,
        selected = false,
        category = Category.ATTACHED_PART,
        image = R.drawable.safety_arm,
        modelInstance = "models/safety_arm_pair.glb",
        scaleToUnits = 0.515f,
        listPosition = listOf(
            PositionItem(Position(x = 0f, y = 0.61f, z = 0.23788f)),
            PositionItem(Position(x = 0f, y = 0.2f, z = 0.23788f)),
        )
    ),
    EquipmentItem(
        id = 11,
        name = "Верхняя тяга",
        description = "",
        price = 129900.0,
        selected = false,
        category = Category.MODULE,
        image = R.drawable.lat_pulldown,
        modelInstance = "models/lat_pulldown.glb",
        scaleToUnits = 0.86f,
        listPosition = listOf(
            PositionItem(Position(z = -0.23788f)),
        )
    ),
    EquipmentItem(
        id = 12,
        name = "Нижняя тяга",
        description = "",
        price = 145000.0,
        selected = false,
        category = Category.MODULE,
        image = R.drawable.low_row,
        modelInstance = "models/low_row.glb",
        scaleToUnits = 0.86f,
        listPosition = listOf(
            PositionItem(Position(z = -0.23788f))
        )
    ),
    EquipmentItem(
        id = 13,
        name = "Платформа 1",
        description = "",
        price = 42000.0,
        selected = false,
        category = Category.PLATFORM,
        image = R.drawable.platform,
        modelInstance = "models/platform.glb",
        scaleToUnits = 1.73f,
        listPosition = listOf(
            PositionItem(Position(y = -0.02163f, z = -0.04325f))
        )
    ),
    EquipmentItem(
        id = 14,
        name = "Платформа 2",
        description = "",
        price = 39900.0,
        selected = false,
        category = Category.PLATFORM,
        image = R.drawable.platform_foreman,
        modelInstance = "models/platform_foreman.glb",
        scaleToUnits = 1.6462f,
        listPosition = listOf(
            PositionItem(Position(y = -0.02163f, z = 0.10813f))
        )
    ),
    )