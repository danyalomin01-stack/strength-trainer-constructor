package com.example.constructor.ui.constructor

import androidx.annotation.DrawableRes
import androidx.lifecycle.ViewModel
import com.example.constructor.R
import io.github.sceneview.math.Position
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ConstructorViewModel(): ViewModel() {
    private val _uiState: MutableStateFlow<UiState> = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    private var listItems = equipmentItems
    fun updateSelected(item: CategoryItem){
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
    fun addSceneModel(item: EquipmentItem){
        if(_uiState.value.listModels.any{it.id==item.id}) return

        listItems = updateItemSelected(listItems,item,true)

        _uiState.update { state ->
            state.copy(
                listModels = state.listModels + item,
                bottomBarUiState = state.bottomBarUiState.copy(
                    totalAmount = state.bottomBarUiState.totalAmount + item.price,
                    quantity = state.bottomBarUiState.quantity + 1
                ),
                listItems = updateItemSelected(state.listItems,item,true)
            )
        }
    }
    fun deleteSceneModel(item: EquipmentItem){
        if(_uiState.value.listModels.none{it.id==item.id}) return

        listItems = updateItemSelected(listItems,item,false)

        _uiState.update { state ->
            state.copy(
                listModels = state.listModels.filter { it.id != item.id },
                bottomBarUiState = state.bottomBarUiState.copy(
                    totalAmount = state.bottomBarUiState.totalAmount - item.price,
                    quantity = state.bottomBarUiState.quantity - 1
                ),
                listItems = updateItemSelected(state.listItems,item,false)
            )
        }
    }
    private fun updateItemSelected(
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
        listItems = equipmentItems
        _uiState.value = UiState()
        updateSelected(CategoryItem())

    }
    init{
        updateSelected(CategoryItem())
    }
}
data class UiState(
    val listCategories: List<CategoryItem> = list,
    val listItems: List<EquipmentItem> = emptyList(),
    val listModels: List<EquipmentItem> = emptyList(),
    val bottomBarUiState: BottomBarUiState = BottomBarUiState(),
)
data class CategoryItem(
    val id: Int = 0,
    val title: String = "Рамы",
    val selected: Boolean = false,
    val category: Category = Category.POWER_RACK,
)
data class EquipmentItem(
    val id: Int,
    val name: String,
    val description: String,
    val price: Double,
    val selected: Boolean,
    val category: Category,
    @DrawableRes  val image: Int,
)
data class SceneModel(
    val modelInstance: String,
    val scaleToUnits: Float,
    val position: Position,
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
        position = Position()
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
        position = Position()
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
        position = Position()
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
        position = Position()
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
        position = Position()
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
        position = Position()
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
        position = Position()
    ),
    EquipmentItem(
        id = 8,
        name = "J-крюки",
        description = "",
        price = 3000.0,
        selected = false,
        category = Category.ATTACHED_PART,
        image = R.drawable.j_hook,
        modelInstance = "models/j_hook.glb",
        scaleToUnits = 1f,
        position = Position()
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
        scaleToUnits = 1f,
        position = Position()
    ),
    EquipmentItem(
        id = 10,
        name = "Страховочные упоры",
        description = "",
        price = 6700.0,
        selected = false,
        category = Category.ATTACHED_PART,
        image = R.drawable.safety_arm,
        modelInstance = "models/safety_arm.glb",
        scaleToUnits = 1f,
        position = Position()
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
        position = Position(z = -0.233f)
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
        scaleToUnits = 1f,
        position = Position()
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
        scaleToUnits = 1f,
        position = Position()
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
        scaleToUnits = 1f,
        position = Position()
    ),
    )