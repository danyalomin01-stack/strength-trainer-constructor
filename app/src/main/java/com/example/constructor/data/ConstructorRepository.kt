package com.example.constructor.data

import com.example.constructor.R
import com.example.constructor.domain.model.Category
import com.example.constructor.ui.constructor.Category
import com.example.constructor.ui.constructor.CategoryItem
import com.example.constructor.ui.constructor.EquipmentItem
import com.example.constructor.ui.constructor.PositionItem
import io.github.sceneview.math.Position

class ConstructorRepository {
    val categoryList = listOf(
        CategoryItem(id = 0, title = "Рамы",category = Category.POWER_RACK),
        CategoryItem(id = 1, title = "Модули", category = Category.MODULE),
        CategoryItem(id = 2, title = "Навесные детали",category = Category.ATTACHED_PART),
        CategoryItem(id = 3, title = "Скамьи",category = Category.BENCH),
        CategoryItem(id = 4, title = "Платформы",category = Category.PLATFORM),
        CategoryItem(id = 5, title = "Сменные рукоятки",category = Category.HANDLE),
    )
    val equipmentItems = listOf(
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
                PositionItem(Position()),
                PositionItem(Position()),
                PositionItem(Position()),
                PositionItem(Position()),
                PositionItem(Position()),
                PositionItem(Position()),
                PositionItem(Position()),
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
            image = R.drawable.j_hook_pair,
            modelInstance = "models/j_hook_pair.glb",
            scaleToUnits = 0.515f,
            listPosition = listOf(
                PositionItem(Position(x = 0f, y = 0.61f, z = 0.23788f)),
                PositionItem(Position(x = 0f, y = 0.2f, z = 0.23788f)),
            )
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
            image = R.drawable.safety_arm_pair,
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
}