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
    )

    private val equipmentList = listOf(
        Equipment(
            id = 1,
            name = "PR-4000",
            description = "Четырёхстоечная силовая рама для приседаний, жима лёжа и других упражнений со штангой. " +
                    "В зоне жима отверстия расположены чаще, поэтому высоту крюков и упоров можно настроить точнее.\n\n" +
                    "Профиль стоек — 3 × 3″ (около 76 × 76 мм)\n" +
                    "Диаметр отверстий в стойках — 15,9 мм (5/8″)\n" +
                    "Шаг отверстий — 25,4 мм в зоне жима, 50,8 мм на остальных участках\n" +
                    "Габариты рамы в конструкторе — 130 × 229 × 113 см (Ш × В × Г)",
            price = 61999.0,
            category = CategoryType.POWER_RACK,
            modelInstance = "models/power_rack_pr4000.glb",
            scaleToUnits = 1f,
            listPosition = listOf(
                AttachmentPoint(
                    position = EquipmentPosition(0f,0f,0f)
                )
            ),
            compatibleRackIds = emptyList(),
        ),
        Equipment(
            id = 2,
            name = "PR-5000",
            description = "Четырёхстоечная силовая рама для тренировок со штангой и установки навесного оборудования. " +
                    "Отверстия расположены с одинаковым шагом по высоте стоек. " +
                    "Для более точной настройки высоты грифа можно использовать пониженные J-крюки.\n\n" +
                    "Профиль стоек — 3 × 3″ (около 76 × 76 мм)\n" +
                    "Диаметр отверстий в стойках — 25,4 мм (1″)\n" +
                    "Шаг отверстий — 50,8 мм\n" +
                    "Габариты рамы в конструкторе — 130 × 229 × 113 см (Ш × В × Г)",
            price = 70999.0,
            category = CategoryType.POWER_RACK,
            modelInstance = "models/power_rack_pr5000.glb",
            scaleToUnits = 1f,
            listPosition = listOf(
                AttachmentPoint(
                    position = EquipmentPosition(0f,0f,0f)
                )
            ),
            compatibleRackIds = emptyList(),
        ),
        Equipment(
            id = 3,
            name = "Турник с несколькими вариантами хвата",
            description = "Турник для подтягиваний с прямым, нейтральным и наклонным хватом. " +
                    "Устанавливается в верхней части рамы. Можно менять ширину хвата и использовать " +
                    "утолщённую заднюю перекладину для тренировки силы хвата.\n\n" +
                    "Совместимость — REP PR‑4000\n" +
                    "Диаметр передней перекладины и рукояток — 31,8 мм (1¼″)\n" +
                    "Диаметр задней перекладины — 50,8 мм (2″)\n" +
                    "Габариты в конструкторе — 128 × 17 × 38 см (Ш × В × Г)",
            price = 11499.0,
            category = CategoryType.PULL_UP_BAR,
            modelInstance = "models/multi_grip.glb",
            scaleToUnits = 0.5586f,
            listPosition = listOf(
                AttachmentPoint(
                    position = EquipmentPosition(0f,0.9519f,0.138f),
                    zone = Zone(face = Face.FRONT, yMin = 0.9300f, yMax = 1.0053f)
                )
            ),
            compatibleRackIds = listOf(1),
        ),
        Equipment(
            id = 4,
            name = "Турник с несколькими вариантами хвата ",
            description = "Многопозиционный турник для верхней части рамы PR‑5000. " +
                    "Прямые перекладины подходят для узкого и широкого хвата, а параллельные рукоятки — " +
                    "для подтягиваний ладонями друг к другу. Также предусмотрены наклонные рукоятки.\n\n" +
                    "Совместимость — REP PR‑5000\n" +
                    "Диаметр передней перекладины и рукояток — 31,8 мм (1¼″)\n" +
                    "Диаметр задней перекладины — 50,8 мм (2″)\n" +
                    "Габариты в конструкторе — 128 × 17 × 38 см (Ш × В × Г)",
            price = 12999.0,
            category = CategoryType.PULL_UP_BAR,
            modelInstance = "models/multi_grip.glb",
            scaleToUnits = 0.5586f,
            listPosition = listOf(
                AttachmentPoint(
                    position = EquipmentPosition(0f,0.9519f,0.138f),
                    zone = Zone(face = Face.FRONT, yMin = 0.9300f, yMax = 1.0053f)
                ),
            ),
            compatibleRackIds = listOf(2),
        ),
        Equipment(
            id = 5,
            name = "Стандартный j-крюк",
            description = "Пара стальных держателей, с которых снимают штангу перед подходом " +
                    "и на которые возвращают её после упражнения. Крюки переставляются по высоте стоек. " +
                    "Защитные накладки уменьшают контакт металла с грифом.\n\n" +
                    "Совместимость — REP PR‑4000\n" +
                    "Крепление рассчитано на отверстия 15,9 мм (5/8″)\n" +
                    "Габариты пары в конструкторе — 126 × 16 × 20 см (Ш × В × Г)",
            price = 6499.0,
            category = CategoryType.J_CUPS,
            modelInstance = "models/j_cups_standard_pair.glb",
            scaleToUnits = 0.55f,
            listPosition = listOf(
                AttachmentPoint(
                    position = EquipmentPosition(0f,0.48f,0.21f),
                    zone = Zone(Face.FRONT, 0.4271f, 0.4966f)
                ),
                AttachmentPoint(
                    position = EquipmentPosition(0f,0.23f,0.21f),
                    zone = Zone(Face.FRONT, 0.1771f, 0.2466f)
                ),
                AttachmentPoint(
                    position = EquipmentPosition(0f,0.23f,-0.21f),
                    rotation = EquipmentPosition(0f,180f,0f),
                    zone = Zone(Face.REAR, 0.1771f, 0.2466f)
                ),
            ),
            compatibleRackIds = listOf(1),
        ),
        Equipment(
            id = 6,
            name = "Стандартный j-крюк",
            description = "Пара стальных держателей для штанги. Устанавливаются на стойки PR‑5000 " +
                    "на удобной высоте для приседаний или жима. Передний бортик удерживает гриф в посадочном месте, " +
                    "а защитная накладка уменьшает износ поверхности грифа.\n\n" +
                    "Совместимость — REP PR‑5000\n" +
                    "Крепление рассчитано на отверстия 25,4 мм (1″)\n" +
                    "Габариты пары в конструкторе — 128 × 16 × 20 см (Ш × В × Г)",
            price = 7299.0,
            category = CategoryType.J_CUPS,
            modelInstance = "models/j_cups_standard_pair.glb",
            scaleToUnits = 0.5586f,
            listPosition = listOf(
                AttachmentPoint(
                    position = EquipmentPosition(0f,0.48f,0.21f),
                    zone = Zone(Face.FRONT, 0.4263f, 0.4969f)
                ),
                AttachmentPoint(
                    position = EquipmentPosition(0f,0.23f,0.21f),
                    zone = Zone(Face.FRONT, 0.1763f, 0.2469f)
                ),
                AttachmentPoint(
                    position = EquipmentPosition(0f,0.23f,-0.21f),
                    rotation = EquipmentPosition(0f,180f,0f),
                    zone = Zone(Face.REAR, 0.1763f, 0.2469f)
                ),
            ),
            compatibleRackIds = listOf(2),
        ),
        Equipment(
            id = 7,
            name = "Пониженный j-крюк",
            description = "Пара держателей для штанги с пониженной опорой. При установке в то же отверстие " +
                    "гриф лежит на 25,4 мм ниже, чем на стандартных крюках PR‑5000. Это даёт промежуточную " +
                    "высоту, когда одна позиция слишком высокая, а соседняя слишком низкая.\n\n" +
                    "Совместимость — REP PR‑5000\n" +
                    "Крепление рассчитано на отверстия 25,4 мм (1″)\n" +
                    "Габариты пары в конструкторе — 128 × 16 × 20 см (Ш × В × Г)",
            price = 7299.0,
            category = CategoryType.J_CUPS,
            modelInstance = "models/j_cups_lowered_pair.glb",
            scaleToUnits = 0.5586f,
            listPosition = listOf(
                AttachmentPoint(
                    position = EquipmentPosition(0f,0.48f,0.21f),
                    zone = Zone(Face.FRONT, 0.4134f, 0.4840f)
                ),
                AttachmentPoint(
                    position = EquipmentPosition(0f,0.23f,0.21f),
                    zone = Zone(Face.FRONT, 0.1634f, 0.2340f)
                ),
                AttachmentPoint(
                    position = EquipmentPosition(0f,0.23f,-0.21f),
                    rotation = EquipmentPosition(0f,180f,0f),
                    zone = Zone(Face.REAR, 0.1634f, 0.2340f)
                ),
            ),
            compatibleRackIds = listOf(2),
        ),
        Equipment(
            id = 8,
            name = "Блок верхней и нижней тяги",
            description = "Тросовый модуль с грузовым стеком для задней части рамы PR‑4000. " +
                    "Широкая рукоятка используется для верхней тяги, а короткая прямая — для нижней тяги сидя. " +
                    "Нагрузку выбирают штифтом на стеке. У нижнего блока предусмотрен упор для ног.\n\n" +
                    "Совместимость — REP PR‑4000\n" +
                    "Передаточное отношение троса — 1:1\n" +
                    "Габариты модуля в конструкторе — 126 × 235 × 123 см (Ш × В × Г)",
            price = 109_999.0,
            category = CategoryType.MODULE,
            modelInstance = "models/rack-cable-attachment-pr4000.glb",
            scaleToUnits = 1.0273f,
            listPosition = listOf(
                AttachmentPoint(
                    position = EquipmentPosition(0f,0f,-0.21f),
                    zone = Zone(Face.REAR, 0f, 1.0273f)
                ),
            ),
            compatibleRackIds = listOf(1),
        ),
        Equipment(
            id = 9,
            name = "Блок верхней и нижней тяги",
            description = "Тросовый модуль с грузовым стеком, который крепится сзади рамы PR‑5000. " +
                    "Верхний блок позволяет выполнять тягу к груди, а нижний — горизонтальную тягу с упором для ног. " +
                    "В комплект входят широкая и короткая прямая рукоятки.\n\n" +
                    "Совместимость — REP PR‑5000\n" +
                    "Передаточное отношение троса — 1:1\n" +
                    "Габариты модуля в конструкторе — 126 × 234 × 123 см (Ш × В × Г)",
            price = 109_999.0,
            category = CategoryType.MODULE,
            modelInstance = "models/rack-cable-attachment-pr5000.glb",
            scaleToUnits = 1.0221f,
            listPosition = listOf(
                AttachmentPoint(
                    position = EquipmentPosition(0f,0f,-0.21f),
                    zone = Zone(Face.REAR, 0f, 1.0221f)
                ),
            ),
            compatibleRackIds = listOf(2),
        ),
        Equipment(
            id = 10,
            name = "FLIP-DOWN",
            description = "Пара откидных стальных упоров для приседаний и жима лёжа. " +
                    "На упоры можно опустить гриф, если не удалось закончить повторение. " +
                    "Они крепятся между стойками на нужной высоте и фиксируются быстросъёмными штифтами. " +
                    "Защитные накладки уменьшают износ грифа и стоек.\n\n" +
                    "Совместимость — REP PR‑4000\n" +
                    "Диаметр отверстий в стойках — 15,9 мм (5/8″)\n" +
                    "Габариты пары в конструкторе — 137 × 16 × 106 см (Ш × В × Г)",
            price = 15_699.0,
            category = CategoryType.SAFETIES,
            modelInstance = "models/safety-flip-down.glb",
            scaleToUnits = 0.598283f,
            listPosition = listOf(
                AttachmentPoint(
                    position = EquipmentPosition(0f, 0.282283f, 0f),
                    zone = Zone(Face.INSIDE, 0.26325f, 0.33171f)
                ),
            ),
            compatibleRackIds = listOf(1),
        ),
        Equipment(
            id = 11,
            name = "FLIP-DOWN",
            description = "Пара откидных стальных упоров для приседаний и жима лёжа. " +
                    "На упоры можно опустить гриф, если не удалось закончить повторение. " +
                    "Они крепятся между стойками на нужной высоте и фиксируются быстросъёмными штифтами. " +
                    "В боковые отверстия можно установить совместимые штыри для резиновых лент.\n\n" +
                    "Совместимость — REP PR‑5000\n" +
                    "Диаметр отверстий в стойках — 25,4 мм (1″)\n" +
                    "Габариты пары в конструкторе — 137 × 16 × 106 см (Ш × В × Г)",
            price = 19_799.0,
            category = CategoryType.SAFETIES,
            modelInstance = "models/safety-flip-down.glb",
            scaleToUnits = 0.598283f,
            listPosition = listOf(
                AttachmentPoint(
                    position = EquipmentPosition(0f, 0.287489f, 0f),
                    zone = Zone(Face.INSIDE, 0.26846f, 0.33692f)
                ),
            ),
            compatibleRackIds = listOf(2),
        ),
        Equipment(
            id = 12,
            name = "PIN-PIPE",
            description = "Пара страховочных упоров из стальных штифтов и наружных труб. " +
                    "Каждый штифт проходит через трубу и отверстия передней и задней стоек. " +
                    "На упоры можно опустить штангу, если не удалось завершить приседание или жим.\n\n" +
                    "Совместимость — REP PR‑4000\n" +
                    "Крепление рассчитано на отверстия 15,9 мм (5/8″)\n" +
                    "Габариты пары в конструкторе — 121 × 10 × 119 см (Ш × В × Г)",
            price = 5_799.0,
            category = CategoryType.SAFETIES,
            modelInstance = "models/safety-pin-pipe.glb",
            scaleToUnits = 0.531409f,
            listPosition = listOf(
                AttachmentPoint(
                    position = EquipmentPosition(0f, 0.282283f, 0f),
                    zone = Zone(Face.INSIDE, 0.24863f, 0.29227f)
                ),
            ),
            compatibleRackIds = listOf(1),
        ),
        Equipment(
            id = 13,
            name = "PIN-PIPE",
            description = "Пара трубчатых страховочных упоров для PR‑5000. " +
                    "Устанавливаются вдоль боковин рамы на выбранной высоте, а штифты удерживают трубы между стойками. " +
                    "Трубы служат опорой для грифа при незавершённом повторении.\n\n" +
                    "Совместимость — REP PR‑5000\n" +
                    "Крепление рассчитано на отверстия 25,4 мм (1″)\n" +
                    "Габариты пары в конструкторе — 121 × 10 × 119 см (Ш × В × Г)",
            price = 7_899.0,
            category = CategoryType.SAFETIES,
            modelInstance = "models/safety-pin-pipe.glb",
            scaleToUnits = 0.531409f,
            listPosition = listOf(
                AttachmentPoint(
                    position = EquipmentPosition(0f, 0.287489f, 0f),
                    zone = Zone(Face.INSIDE, 0.25383f, 0.29748f)
                ),
            ),
            compatibleRackIds = listOf(2),
        ),
        Equipment(
            id = 14,
            name = "STRAP SAFETIES 2.0",
            description = "Пара страховочных ремней из усиленного нейлона со стальными кронштейнами. " +
                    "Ремни подхватывают гриф и смягчают его контакт с упорами. " +
                    "В оригинальной системе передние и задние кронштейны можно установить на разной высоте.\n\n" +
                    "Совместимость — REP PR‑5000\n" +
                    "Ширина ремня оригинала — 76,2 мм (3″)\n" +
                    "Габариты пары в конструкторе — 128 × 17 × 106 см (Ш × В × Г)",
            price = 13_999.0,
            category = CategoryType.SAFETIES,
            modelInstance = "models/safety-strap-pr5000.glb",
            scaleToUnits = 0.560149f,
            listPosition = listOf(
                AttachmentPoint(
                    position = EquipmentPosition(0f, 0.287489f, 0f),
                    zone = Zone(Face.INSIDE, 0.23456f, 0.30717f)
                ),
            ),
            compatibleRackIds = listOf(2),
        ),
        Equipment(
            id = 15,
            name = "Машина Смита",
            description = "Модуль для приседаний и жимов с грифом, который движется по двум направляющим. " +
                    "Поворотом грифа можно зацепить его за фиксаторы на выбранной высоте. " +
                    "Модуль устанавливается внутри силовой рамы.\n\n" +
                    "Совместимость в конструкторе — REP PR‑5000\n" +
                    "Ширина модели по концам грифа — около 205 см\n" +
                    "Габариты модуля в конструкторе — 205 × 215 × 17 см (Ш × В × Г)",
            price = 82_299.0,
            category = CategoryType.MODULE,
            modelInstance = "models/smith-attachment-pr5000.glb",
            scaleToUnits = 0.940507f,
            listPosition = listOf(
                AttachmentPoint(
                    position = EquipmentPosition(0f, 0f, -0.133421f),
                    zone = Zone(Face.INSIDE, 0.02975f, 0.97025f),
                    ),
            ),
            compatibleRackIds = listOf(2),
        ),
        Equipment(
            id = 16,
            name = "FOREMAN FR‑872.2",
            description = "Помост для становой тяги с деревянным настилом, резиновыми площадками для дисков " +
                    "и рифлёным металлическим порогом. В конструкторе узкая часть помоста входит между стойками, " +
                    "а широкая рабочая зона располагается перед рамой. Стойки опираются на пол.\n\n" +
                    "3D-модель адаптирована под REP PR‑4000 и PR‑5000\n" +
                    "Оригинальная платформа рассчитана на FOREMAN FW‑807\n" +
                    "Габариты модели в конструкторе — 228 × 5 × 240 см (Ш × В × Г)",
            price = 376_799.0,
            category = CategoryType.PLATFORM,
            modelInstance = "models/rack-lifting-platform.glb",
            scaleToUnits = 1.048556f,
            listPosition = listOf(
                AttachmentPoint(
                    position = EquipmentPosition(0f, 0f, 0f),
                    zone = Zone(Face.FLOOR, 0f, 0.021085f),
                    ),
            ),
            compatibleRackIds = listOf(1,2),
        ),
        Equipment(
            id = 17,
            name = "FOREMAN FW-701",
            description = "Горизонтальная скамья для жима лёжа и упражнений с гантелями. " +
                    "Цельная мягкая подушка обтянута винилискожей, а стальная рама опирается на две широкие поперечины. " +
                    "В конструкторе скамья размещается на полу между стойками силовой рамы.\n\n" +
                    "Положение спинки — горизонтальное\n" +
                    "Габариты 3D-модели — 60 × 50 × 120 см (Ш × В × Г)",
            price = 43_480.0,
            category = CategoryType.BENCH,
            modelInstance = "models/foreman_fw701.glb",
            scaleToUnits = 0.524934f,
            listPosition = listOf(
                AttachmentPoint(
                    position = EquipmentPosition(0f, 0f, 0.240f),
                    zone = Zone(Face.BENCH, 0f, 0.2187f)
                ),
            ),
            compatibleRackIds = listOf(1,2),
        ),
        Equipment(
            id = 18,
            name = "Iron King IK110",
            description = "Регулируемая скамья с отдельным сиденьем для жима штанги и упражнений с гантелями. " +
                    "У оригинала семь положений спинки от 0° до 90°. Сиденье поднимается до 30°. " +
                    "В конструкторе спинка показана с наклоном 30° вверх.\n\n" +
                    "Габариты 3D-модели — 54 × 101 × 132 см (Ш × В × Г)",
            price = 30_990.0,
            category = CategoryType.BENCH,
            modelInstance = "models/iron_king_ik110.glb",
            scaleToUnits = 0.575241f,
            listPosition = listOf(
                AttachmentPoint(
                    position = EquipmentPosition(0f, 0f, 0.265f),
                    zone = Zone(Face.BENCH, 0f, 0.4017f),
                ),
            ),
            compatibleRackIds = listOf(1,2),
        ),
        Equipment(
            id = 19,
            name = "YOUSTEEL СКР-1",
            description = "Регулируемая скамья для жима штанги и упражнений с гантелями. " +
                    "У оригинала сиденье и спинка регулируются отдельно с помощью ступенчатого механизма. " +
                    "На широкой задней опоре установлены транспортировочные колёса, у передней опоры есть боковая ручка.\n\n" +
                    "В конструкторе спинка показана поднятой на 60°.\n" +
                    "Габариты 3D-модели — 73 × 121,9 × 134,2 см (Ш × В × Г)",
            price = 43_000.0,
            category = CategoryType.BENCH,
            modelInstance = "models/yousteel_skr1.glb",
            scaleToUnits = 0.587052f,
            listPosition = listOf(
                AttachmentPoint(
                    position = EquipmentPosition(0f, 0f, 0.270f),
                    zone = Zone(Face.BENCH, 0f, 0.5333f),
                ),
            ),
            compatibleRackIds = listOf(1,2),
        ),
    )
}
