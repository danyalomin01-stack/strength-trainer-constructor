package com.example.constructor.ui.constructor

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.constructor.domain.model.AttachmentPoint
import com.example.constructor.domain.model.Bounds3D
import com.example.constructor.domain.model.CategoryType
import com.example.constructor.domain.model.ConstructorConfiguration
import com.example.constructor.domain.model.Dimensions
import com.example.constructor.domain.model.Equipment
import com.example.constructor.domain.model.findConflict
import com.example.constructor.ui.constructor.mapper.toPosition
import com.example.constructor.ui.constructor.model.AttachmentOption
import com.example.constructor.ui.constructor.model.CategoryItem
import com.example.constructor.ui.constructor.model.ConstructorViewModelFactory
import com.example.constructor.ui.constructor.model.EquipmentItem
import com.example.constructor.ui.utils.formatPrice
import com.google.android.filament.LightManager
import io.github.sceneview.SceneView
import io.github.sceneview.gesture.CameraGestureDetector
import io.github.sceneview.math.Direction
import io.github.sceneview.math.Position
import io.github.sceneview.rememberCameraManipulator
import io.github.sceneview.rememberEngine
import io.github.sceneview.rememberModelInstance
import io.github.sceneview.rememberModelLoader
import kotlinx.coroutines.launch

@Composable
fun ConstructorScreen(
    onClickBack: () -> Unit,
    viewModel: ConstructorViewModel = viewModel(factory = ConstructorViewModelFactory.Factory)
){
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    var itemForDetails by remember { mutableStateOf<EquipmentItem?>(null) }
    val engine = rememberEngine()
    val modelLoader = rememberModelLoader(engine)
    val coroutineScope  = rememberCoroutineScope()

    Scaffold(
        topBar = { ConstructorTopAppBar(
            onClickBack = {
                if(uiState.configuration.baseEquipment == null) onClickBack()
                viewModel.reset()
            },
            onClickReset = viewModel::reset
        ) },
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState)
        },
        bottomBar = {
            if(!viewModel.showAttachmentOptions)
                ConstructorBottomAppBar(
                    totalDimensions = uiState.bottomBarUiState.totalDimensions,
                    totalAmount = uiState.bottomBarUiState.totalAmount
                )
        }
    ) {innerPadding->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(10.dp)
        ) {
            SceneView(
                autoCenterContent = false,
                engine = engine,
                modelLoader = modelLoader,
                mainLightNode = null,
                cameraManipulator = rememberCameraManipulator(
                    creator = {
                        CameraGestureDetector.DefaultCameraManipulator(
                            eyePosition = Position(0f,1f,1f),
                            targetPosition = Position(0f,0.5f,0f),
                            pinchZoomSpeed = 0.01f
                        ).apply {
                            minZoomDistanceFactor = 0.5f
                            maxZoomDistanceFactor = 1.4f
                        }
                    }
                ),
                isOpaque = false,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .shadow(
                        elevation = 1.dp
                    )
            ) {
                LightNode(
                    type = LightManager.Type.DIRECTIONAL,
                    intensity = 50_000f,
                    direction = Direction(-1f, -1f, -1f)
                )
                LightNode(
                    type = LightManager.Type.POINT,
                    position = Position(2f, 2f, 2f),
                    apply = {
                        intensity(20_000f)
                        color(1f, 0.95f, 0.9f)
                        falloff(8f)
                    }
                )

                uiState.configuration.equipment.forEach {
                    key(it.equipment.id) {
                        val model = rememberModelInstance(
                            modelLoader = modelLoader,
                            assetFileLocation = it.equipment.modelInstance
                        )
                        model?.let{model->
                            val position = it.attachmentPoint.position.toPosition()
                            val rotation = it.attachmentPoint.rotation.toPosition()
                            ModelNode(
                                modelInstance = model,
                                scaleToUnits = it.equipment.scaleToUnits,
                                autoAnimate = false,
                                position = position,
                                rotation = rotation
                            ){
                                val modelNode = parentNode as io.github.sceneview.node.ModelNode

                                LaunchedEffect(modelNode, position,rotation) {
                                    val box = modelNode.worldBoundingBox
                                    val bounds = Bounds3D(
                                        minX = box.center[0] - box.halfExtent[0],
                                        maxX = box.center[0] + box.halfExtent[0],
                                        minY = box.center[1] - box.halfExtent[1],
                                        maxY = box.center[1] + box.halfExtent[1],
                                        minZ = box.center[2] - box.halfExtent[2],
                                        maxZ = box.center[2] + box.halfExtent[2]
                                    )
                                    viewModel.updateBounds(it.equipment.id, bounds)
                                }
                            }
                        }
                    }
                }
            }
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                if(!viewModel.showAttachmentOptions){
                    EquipmentCatalog(
                        hasRack = uiState.configuration.baseEquipment != null,
                        categories = uiState.listCategories,
                        items = uiState.listItems,
                        onCategoryClick = viewModel::updateEquipmentList,
                        onDetailsClick = { equipment ->  itemForDetails = equipment},
                        onToggleClick = { equipment ->
                            val item = equipment.equipment
                            when {
                                equipment.selected -> viewModel.deleteEquipment(item)
                                item.category == CategoryType.POWER_RACK -> {
                                    viewModel.addEquipment(item, equipment.position)
                                    viewModel.updateEquipmentList(CategoryType.MODULE)
                                }

                                item.listPosition.size != 1 -> {
                                    viewModel.updateItemSelectedList(equipment)
                                }

                                else -> {
                                    val busy = viewModel.addEquipment(item, equipment.position)
                                    if (busy != null) {
                                        coroutineScope.launch {
                                            snackbarHostState.showSnackbar(
                                                "На этом месте уже стоит элемент: ${busy.name}"
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    )
                    itemForDetails?.let { item ->
                        Dialog(onDismissRequest = { itemForDetails = null }) {
                            Card {
                                Column(
                                    modifier = Modifier
                                        .padding(20.dp)
                                        .verticalScroll(rememberScrollState()),
                                    verticalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    Text(
                                        text = item.equipment.name,
                                        style = MaterialTheme.typography.titleLarge
                                    )
                                    Image(
                                        painter = painterResource(item.image),
                                        contentDescription = null,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(140.dp)
                                    )
                                    Text(
                                        text = item.equipment.description,
                                        fontSize = 12.sp
                                    )
                                    TextButton(onClick = { itemForDetails = null }) {
                                        Text("Закрыть")
                                    }
                                }
                            }
                        }
                    }
                }
                else{
                    AttachmentOptions(
                        itemSelected = uiState.itemSelected,
                        configuration = uiState.configuration,
                        onPositionClick = { point-> viewModel.addEquipment(uiState.itemSelected.equipment,point) },
                        onClickBack = {
                            viewModel.deleteEquipment(uiState.itemSelected.equipment)
                            viewModel.updateShowAttachmentOptions()
                        },
                        onClickDone = viewModel::updateShowAttachmentOptions
                    )
                }
            }
        }

    }
}

@Composable
private fun EquipmentCatalog(
    hasRack: Boolean,
    categories: List<CategoryItem>,
    items: List<EquipmentItem>,
    onCategoryClick: (CategoryType) -> Unit,
    onDetailsClick: (EquipmentItem) -> Unit,
    onToggleClick: (EquipmentItem) -> Unit,
    ){
    LazyRow{
        if(!hasRack) {
            item {
                Button(
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Blue,
                        contentColor = Color.White
                    ),
                    border = BorderStroke(1.dp, Color.Gray),
                    onClick = {},
                    modifier = Modifier.padding(5.dp)
                ) {
                    Text(
                        text = "Базовые конструкции",
                    )
                }
            }
        }
        else{
            items(categories.filter { it.category.category != CategoryType.POWER_RACK },key = {it.category.id}){ item->
                Button(
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if(item.selected) Color.Blue else Color.White,
                        contentColor = if(item.selected) Color.White else Color.Black
                    ),
                    border = BorderStroke(1.dp, Color.Gray),
                    onClick = { onCategoryClick(item.category.category) },
                    modifier = Modifier.padding(5.dp)
                ) {
                    Text(
                        text = item.category.title,
                    )
                }
            }
        }
    }
    LazyColumn {
        items(items,key = { it.equipment.id }){equipment ->
            EquipmentCard(
                equipment = equipment,
                onDetailsClick = { onDetailsClick(equipment) },
                onToggleClick = { onToggleClick(equipment) }
            )
        }
    }
}

@Composable
private fun AttachmentOptions(
    itemSelected: EquipmentItem,
    configuration: ConstructorConfiguration,
    onPositionClick: (AttachmentPoint) -> Unit,
    onClickBack: () -> Unit,
    onClickDone: () -> Unit
){
    Column( modifier = Modifier.fillMaxSize() ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxWidth()
        ) {
            IconButton( onClick = onClickBack ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Назад",
                )
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Выберите вариант крепления",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        LazyColumn( modifier = Modifier.weight(1f) ) {
            itemsIndexed( itemSelected.attachmentOptions ){index, item->
                val busy = configuration.findConflict(itemSelected.equipment, item.attachmentPoint)
                Button(
                    enabled = busy == null,
                    onClick = { onPositionClick(item.attachmentPoint) },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if(item.selected) Color(0xff25e0f5) else Color.White,
                        contentColor = if(item.selected) Color.White else Color.Black
                    ),
                    border = BorderStroke(1.dp, Color.Black),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text( text = if(busy == null) "Вариант ${index+1}" else "Занято: ${busy.name}" )
                }
            }
        }

        Row(
            horizontalArrangement = Arrangement.End,
            modifier = Modifier.fillMaxWidth()
        ) {
            Button( onClick = onClickDone ) {
                Text("Готово")
            }
        }
    }
}

@Composable
private fun EquipmentCard(
    equipment: EquipmentItem,
    onDetailsClick: () -> Unit,
    onToggleClick: () -> Unit,
){
    Card(
        modifier = Modifier.padding(8.dp)
    ){
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(15.dp),
            modifier = Modifier
                .padding(12.dp)
        ) {
            Image(
                painter = painterResource(equipment.image),
                contentDescription = null,
                modifier = Modifier
                    .weight(0.8f)
            )

            Column(
                verticalArrangement = Arrangement.spacedBy(2.dp),
                modifier = Modifier.weight(2f)
            ) {
                Text(
                    text = equipment.equipment.name,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Цена: ${formatPrice(equipment.equipment.price)} ₽",
                )
                Text(
                    text = "Подробнее..",
                    modifier = Modifier.clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = onDetailsClick
                    )
                )
            }
            IconButton(
                onClick = {
                    onToggleClick()
                },
                shape = RoundedCornerShape(20.dp),
                colors = IconButtonDefaults.iconButtonColors(
                    containerColor = if (equipment.selected) Color(0xfff01843) else Color(0xff156fed),
                    contentColor = Color.White
                ),
                modifier = Modifier.weight(0.4f)
            ) {
                Icon(
                    imageVector = if (equipment.selected) Icons.Default.Remove else Icons.Default.Add,
                    contentDescription = null
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ConstructorTopAppBar(
    onClickBack: () -> Unit,
    onClickReset: () -> Unit,
){
    CenterAlignedTopAppBar(
        navigationIcon = {
            TextButton(
                onClick = {onClickBack()},
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = ""
                )
                Text(
                    text = "Назад",
                    fontSize = 12.sp
                )
            }
        },
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Конструктор тренажёра",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        },
        actions = {
            TextButton(
                onClick = {onClickReset()},
            ) {
                Text(
                    text = "Сброс",
                    fontSize = 12.sp
                )
            }
        },
        modifier = Modifier
            .shadow(
                elevation = 10.dp,
            )
    )
}

@Composable
private fun ConstructorBottomAppBar(
    totalDimensions: Dimensions,
    totalAmount: Double,
){
    BottomAppBar(
        containerColor = Color.White,
        modifier = Modifier
            .shadow(
            elevation = 10.dp
        ),
        contentPadding = PaddingValues()
    ) {
        Row(
            verticalAlignment = Alignment.Bottom,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 15.dp)
        ) {
            Column(
                modifier = Modifier
                    .weight(2f)
                    .verticalScroll(rememberScrollState())
            ) {
                Text(
                    text = "Габариты Ш %.2f м × В %.2f м × Г %.2f м".format(totalDimensions.width,totalDimensions.height, totalDimensions.depth,),
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.padding(vertical = 3.dp))
                Text(
                    text = "Итого",
                    fontSize = 12.sp,
                )
                Text(
                    text = "${formatPrice(totalAmount)} ₽",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            Column {
                Button(onClick = {}) {
                    Text(
                        text = "Далее"
                    )
                }
            }
        }
    }
}

//@Preview(showBackground = true, fontScale = 1f)
//@Composable
//fun ConstructorScreenPreview(){
//    ConstructorScreen({})
//}
@Preview(showBackground = true, fontScale = 1f)
@Composable
private fun ConstructorBottomAppBarPreview(){
    ConstructorBottomAppBar(
        Dimensions(),
        0.0
    )
}
