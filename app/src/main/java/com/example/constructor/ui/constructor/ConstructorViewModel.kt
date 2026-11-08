package com.example.constructor.ui.constructor

import androidx.annotation.DrawableRes
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.painterResource
import androidx.lifecycle.ViewModel
import com.example.constructor.R
import io.github.sceneview.math.Position
import io.github.sceneview.model.ModelInstance
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ConstructorViewModel(): ViewModel() {
    private val _uiState: MutableStateFlow<UiState> = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()
    fun updateSelected(item: CategoryItem){
        _uiState.update {state->
            state.copy(
                listCategories = list.map {
                    if(it == item){
                        item.copy(selected = true)
                    }
                    else it
                },
                selectedCategory = item.category,
                listItems = updateListItems(item.category)
            )
        }
    }
    private fun updateListItems(category: Category): List<EquipmentItem>{
        return listItems.filter {
            it.category == category
        }
    }
    fun addSceneModel(item: EquipmentItem){
        _uiState.update { state ->
            state.copy(
                listModels = state.listModels + EquipmentItem(
                    name = item.name,
                    description = item.description,
                    price = item.price,
                    category = item.category,
                    image = item.image,
                    modelInstance = item.modelInstance,
                    scaleToUnits = item.scaleToUnits,
                    position = item.position
                )
            )
        }
    }
    fun deleteSceneModel(item: EquipmentItem){
        _uiState.update { state ->
            state.copy(
                listModels = state.listModels - EquipmentItem(
                    name = item.name,
                    description = item.description,
                    price = item.price,
                    category = item.category,
                    image = item.image,
                    modelInstance = item.modelInstance,
                    scaleToUnits = item.scaleToUnits,
                    position = item.position
                )
            )
        }
    }
    init{
        updateSelected(CategoryItem())
    }
}
data class UiState(
    val listCategories: List<CategoryItem> = list,
    val listItems: List<EquipmentItem> = emptyList(),
    val listModels: List<EquipmentItem> = emptyList(),
    val selectedCategory: Category = Category.POWER_RACK,
)
data class CategoryItem(
    val title: String = "Рамы",
    val selected: Boolean = false,
    val category: Category = Category.POWER_RACK,
)
data class EquipmentItem(
    val name: String,
    val description: String,
    val price: String,
    val category: Category,
    @DrawableRes  val image: Int,
    val modelInstance: String,
    val scaleToUnits: Float,
    val position: Position,
)


enum class Category {
    POWER_RACK,
    MODULE,
    ATTACHED_PART,
    BENCH,
    PLATFORM,
    HANDLE
}
val list = listOf(
    CategoryItem("Рамы",category = Category.POWER_RACK),
    CategoryItem("Модули", category = Category.MODULE),
    CategoryItem("Навесные детали",category = Category.ATTACHED_PART),
    CategoryItem("Скамьи",category = Category.BENCH),
    CategoryItem("Платформы",category = Category.PLATFORM),
    CategoryItem("Сменные рукоятки",category = Category.HANDLE),
)
private val listItems = listOf(
    EquipmentItem(
        name = "Рама",
        description = "",
        price = "26500",
        category = Category.POWER_RACK,
        image = R.drawable.power_rack,
        modelInstance = "models/power_rack.glb",
        scaleToUnits = 1f,
        position = Position()
    ),
    EquipmentItem(
        name = "Рукоятка 1",
        description = "",
        price = "2300",
        category = Category.HANDLE,
        image = R.drawable.handle_rope,
        modelInstance = "models/handle_rope.glb",
        scaleToUnits = 1f,
        position = Position()
    ),
    EquipmentItem(
        name = "Рукоятка 2",
        description = "",
        price = "3200",
        category = Category.HANDLE,
        image = R.drawable.handle_v_grip,
        modelInstance = "models/handle_v_grip.glb",
        scaleToUnits = 1f,
        position = Position()
    ),
    EquipmentItem(
        name = "Рукоятка 3",
        description = "",
        price = "2700",
        category = Category.HANDLE,
        image = R.drawable.handle_lat_bar,
        modelInstance = "models/handle_lat_bar.glb",
        scaleToUnits = 1f,
        position = Position()
    ),
    EquipmentItem(
        name = "Рукоятка 4",
        description = "",
        price = "4100",
        category = Category.HANDLE,
        image = R.drawable.handle_straight_bar,
        modelInstance = "models/handle_straight_bar.glb",
        scaleToUnits = 1f,
        position = Position()
    ),
    EquipmentItem(
        name = "Скамья 1",
        description = "",
        price = "8900",
        category = Category.BENCH,
        image = R.drawable.bench,
        modelInstance = "models/bench.glb",
        scaleToUnits = 1f,
        position = Position()
    ),
    EquipmentItem(
        name = "Скамья 2",
        description = "",
        price = "9900",
        category = Category.BENCH,
        image = R.drawable.bench_adjustable,
        modelInstance = "models/bench_adjustable.glb",
        scaleToUnits = 1f,
        position = Position()
    ),
    EquipmentItem(
        name = "J-крюки",
        description = "",
        price = "3000",
        category = Category.ATTACHED_PART,
        image = R.drawable.j_hook,
        modelInstance = "models/j_hook.glb",
        scaleToUnits = 1f,
        position = Position()
    ),
    EquipmentItem(
        name = "Турник",
        description = "",
        price = "4200",
        category = Category.ATTACHED_PART,
        image = R.drawable.pullup_bar,
        modelInstance = "models/pullup_bar.glb",
        scaleToUnits = 1f,
        position = Position()
    ),
    EquipmentItem(
        name = "Страховочные упоры",
        description = "",
        price = "6700",
        category = Category.ATTACHED_PART,
        image = R.drawable.safety_arm,
        modelInstance = "models/safety_arm.glb",
        scaleToUnits = 1f,
        position = Position()
    ),
    EquipmentItem(
        name = "Верхняя тяга",
        description = "",
        price = "129900",
        category = Category.MODULE,
        image = R.drawable.lat_pulldown,
        modelInstance = "models/lat_pulldown.glb",
        scaleToUnits = 0.86f,
        position = Position(z = -0.233f)
    ),
    EquipmentItem(
        name = "Нижняя тяга",
        description = "",
        price = "145000",
        category = Category.MODULE,
        image = R.drawable.low_row,
        modelInstance = "models/low_row.glb",
        scaleToUnits = 1f,
        position = Position()
    ),
    EquipmentItem(
        name = "Платформа 1",
        description = "",
        price = "42000",
        category = Category.PLATFORM,
        image = R.drawable.platform,
        modelInstance = "models/platform.glb",
        scaleToUnits = 1f,
        position = Position()
    ),
    EquipmentItem(
        name = "Платформа 2",
        description = "",
        price = "39900",
        category = Category.PLATFORM,
        image = R.drawable.platform_foreman,
        modelInstance = "models/platform_foreman.glb",
        scaleToUnits = 1f,
        position = Position()
    ),
    )