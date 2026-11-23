package com.example.constructor.data.repository

import com.example.constructor.domain.model.AttachmentPoint
import com.example.constructor.domain.model.AttachmentSpec
import com.example.constructor.domain.model.Category
import com.example.constructor.domain.model.CategoryType
import com.example.constructor.domain.model.Dimensions
import com.example.constructor.domain.model.Equipment
import com.example.constructor.domain.model.EquipmentPosition
import com.example.constructor.domain.model.Face
import com.example.constructor.domain.model.Zone
import com.example.constructor.domain.repository.EquipmentRepository

class EquipmentRepositoryImpl: EquipmentRepository {
    override fun getCategoryList(): List<Category> = categoryList

    override fun getEquipmentList(): List<Equipment> = equipmentList
    private val categoryList = listOf(
        Category(id = 0, title = "Базовые конструкции",category = CategoryType.POWER_RACK),
        Category(id = 1, title = "Модули", category = CategoryType.MODULE),
        Category(id = 2, title = "Турники",category = CategoryType.PULL_UP_BAR),
        Category(id = 3, title = "J-крюки",category = CategoryType.J_CUPS),
        Category(id = 4, title = "Страховочные упоры",category = CategoryType.SAFETIES),
        Category(id = 5, title = "Скамьи",category = CategoryType.BENCH),
        Category(id = 6, title = "Платформы",category = CategoryType.PLATFORM),
        Category(id = 7, title = "Сменные рукоятки",category = CategoryType.HANDLE),
    )

    private val equipmentList = listOf(
        Equipment(
            id = 1,
            name = "PR-4000",
            description = "",
            price = 61999.0,
            category = CategoryType.POWER_RACK,
            modelInstance = "models/power_rack_pr4000.glb",
            scaleToUnits = 1f,
            listPosition = listOf(
                AttachmentPoint(
                    //id = 0,
                    position = EquipmentPosition(0f,0f,0f)
                )
            ),
            dimensions = Dimensions(width = 1.2988f, height = 2.2860f, depth = 1.1338f),
            compatibleRackIds = emptyList(),
        ),
        Equipment(
            id = 2,
            name = "PR-5000",
            description = "",
            price = 70999.0,
            category = CategoryType.POWER_RACK,
            modelInstance = "models/power_rack_pr5000.glb",
            scaleToUnits = 1f,
            listPosition = listOf(
                AttachmentPoint(
                    //id = 0,
                    position = EquipmentPosition(0f,0f,0f)
                )
            ),
            dimensions = Dimensions(width = 1.2988f, height = 2.2860f, depth = 1.1338f),
            compatibleRackIds = emptyList(),
        ),
        Equipment(
            id = 3,
            name = "Турник с несколькими вариантами хвата",
            description = "",
            price = 11499.0,
            category = CategoryType.PULL_UP_BAR,
            modelInstance = "models/multi_grip.glb",
            scaleToUnits = 0.5586f,
            listPosition = listOf(
                AttachmentPoint(
                    //id = 1,
                    position = EquipmentPosition(0f,0.9519f,0.138f),
                    zone = Zone(face = Face.FRONT, yMin = 0.9300f, yMax = 1.0053f)
                )
            ),
            dimensions = Dimensions(width = 1.2770f, height = 0.1720f, depth = 0.3800f),
            compatibleRackIds = listOf(1),
        ),
        Equipment(
            id = 4,
            name = "Турник с несколькими вариантами хвата ",
            description = "",
            price = 12999.0,
            category = CategoryType.PULL_UP_BAR,
            modelInstance = "models/multi_grip.glb",
            scaleToUnits = 0.5586f,
            listPosition = listOf(
                AttachmentPoint(
                    //id = 1,
                    position = EquipmentPosition(0f,0.9519f,0.138f),
                    zone = Zone(face = Face.FRONT, yMin = 0.9300f, yMax = 1.0053f)
                ),
            ),
            dimensions = Dimensions(width = 1.2770f, height = 0.1720f, depth = 0.3800f),
            compatibleRackIds = listOf(2),
        ),
        Equipment(
            id = 5,
            name = "Стандартный j-крюк",
            description = "",
            price = 6499.0,
            category = CategoryType.J_CUPS,
            modelInstance = "models/j_cups_standard_pair.glb",
            scaleToUnits = 0.55f,
            listPosition = listOf(
                AttachmentPoint(
                    //id = 2,
                    position = EquipmentPosition(0f,0.48f,0.21f),
                    zone = Zone(Face.FRONT, 0.4271f, 0.4966f)
                ),
                AttachmentPoint(
                    //id = 3,
                    position = EquipmentPosition(0f,0.23f,0.21f),
                    zone = Zone(Face.FRONT, 0.1771f, 0.2466f)
                ),
                AttachmentPoint(
                    //id = 4,
                    position = EquipmentPosition(0f,0.23f,-0.21f),
                    rotation = EquipmentPosition(0f,180f,0f),
                    zone = Zone(Face.REAR, 0.1771f, 0.2466f)
                ),

            ),
            dimensions = 	Dimensions(width = 1.2554f, height = 0.1587f, depth = 0.1988f),
            compatibleRackIds = listOf(1),
        ),
        Equipment(
            id = 6,
            name = "Стандартный j-крюк",
            description = "",
            price = 7299.0,
            category = CategoryType.J_CUPS,
            modelInstance = "models/j_cups_standard_pair.glb",
            scaleToUnits = 0.5586f,
            listPosition = listOf(
                AttachmentPoint(
                    //id = 2,
                    position = EquipmentPosition(0f,0.48f,0.21f),
                    zone = Zone(Face.FRONT, 0.4263f, 0.4969f)
                ),
                AttachmentPoint(
                    //id = 3,
                    position = EquipmentPosition(0f,0.23f,0.21f),
                    zone = Zone(Face.FRONT, 0.1763f, 0.2469f)
                ),
                AttachmentPoint(
                   //id = 4,
                    position = EquipmentPosition(0f,0.23f,-0.21f),
                    rotation = EquipmentPosition(0f,180f,0f),
                    zone = Zone(Face.REAR, 0.1763f, 0.2469f)
                ),
            ),
            dimensions = 	Dimensions(width = 1.2554f, height = 0.1587f, depth = 0.1988f),
            compatibleRackIds = listOf(2),
        ),
        Equipment(
            id = 7,
            name = "Пониженный j-крюк",
            description = "",
            price = 7299.0,
            category = CategoryType.J_CUPS,
            modelInstance = "models/j_cups_lowered_pair.glb",
            scaleToUnits = 0.5586f,
            listPosition = listOf(
                AttachmentPoint(
                    //id = 2,
                    position = EquipmentPosition(0f,0.48f,0.21f),
                    zone = Zone(Face.FRONT, 0.4134f, 0.4840f)
                ),
                AttachmentPoint(
                    //id = 3,
                    position = EquipmentPosition(0f,0.23f,0.21f),
                    zone = Zone(Face.FRONT, 0.1634f, 0.2340f)
                ),
                AttachmentPoint(
                    //id = 4,
                    position = EquipmentPosition(0f,0.23f,-0.21f),
                    rotation = EquipmentPosition(0f,180f,0f),
                    zone = Zone(Face.REAR, 0.1634f, 0.2340f)
                ),
            ),
            dimensions = Dimensions(width = 1.2554f, height = 0.1587f, depth = 0.1988f),
            compatibleRackIds = listOf(2),
        ),
        Equipment(
            id = 8,
            name = "Блок верхней и нижней тяги",
            description = "",
            price = 109_999.0,
            category = CategoryType.MODULE,
            modelInstance = "models/rack-cable-attachment-pr4000.glb",
            scaleToUnits = 1.0273f,
            listPosition = listOf(
                AttachmentPoint(
                    //id = 2,
                    position = EquipmentPosition(0f,0f,-0.21f),
                    zone = Zone(Face.REAR, 0f, 1.0273f)
                ),
            ),
            dimensions = Dimensions(width = 1.2568f, height = 2.3484f, depth = 1.2342f),
            compatibleRackIds = listOf(1),
        ),
        Equipment(
            id = 9,
            name = "Блок верхней и нижней тяги",
            description = "",
            price = 109_999.0,
            category = CategoryType.MODULE,
            modelInstance = "models/rack-cable-attachment-pr5000.glb",
            scaleToUnits = 1.0221f,
            listPosition = listOf(
                AttachmentPoint(
                    //id = 2,
                    position = EquipmentPosition(0f,0f,-0.21f),
                    zone = Zone(Face.REAR, 0f, 1.0221f)
                ),
            ),
            dimensions = Dimensions(width = 1.2568f, height = 2.3365f, depth = 1.2342f),
            compatibleRackIds = listOf(2),
        ),


    )
}
