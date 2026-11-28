package com.example.constructor.ui.constructor

import android.util.Log
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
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
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.constructor.domain.model.Bounds3D
import com.example.constructor.domain.model.CategoryType
import com.example.constructor.domain.model.findConflict
import com.example.constructor.ui.constructor.mapper.toPosition
import com.example.constructor.ui.constructor.model.ConstructorViewModelFactory
import com.example.constructor.ui.utils.formatPrice
import com.google.android.filament.Engine
import com.google.android.filament.LightManager
import com.google.android.filament.RenderableManager
import io.github.sceneview.SceneView
import io.github.sceneview.createDefaultCameraManipulator
import io.github.sceneview.geometries.Geometry
import io.github.sceneview.gesture.CameraGestureDetector
import io.github.sceneview.math.Direction
import io.github.sceneview.math.Position
import io.github.sceneview.rememberCameraManipulator
import io.github.sceneview.rememberEngine
import io.github.sceneview.rememberMaterialLoader
import io.github.sceneview.rememberModelInstance
import io.github.sceneview.rememberModelLoader
import io.github.sceneview.safeDestroyGeometry
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun ConstructorScreen(
    onClickBack: () -> Unit,
    viewModel: ConstructorViewModel = viewModel(factory = ConstructorViewModelFactory.Factory)
){
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    val engine = rememberEngine()
    val modelLoader = rememberModelLoader(engine)
    val materialLoader = rememberMaterialLoader(engine)
    val lineMaterial = remember(materialLoader) {
        materialLoader.createColorInstance(
            Color.Black,
        )
    }
    fun createArrowGeometry(engine: Engine): Geometry {
        val vertices = listOf(
            Geometry.Vertex(
                position = Position(-0.015f, 0.015f, 0f),
                normal = Direction(0f, 0f, 1f)
            ),
            Geometry.Vertex(
                position = Position(0.015f, 0.015f, 0f),
                normal = Direction(0f, 0f, 1f)
            ),
            Geometry.Vertex(
                position = Position(0f, -0.015f, 0f),
                normal = Direction(0f, 0f, 1f)
            )
        )

        return Geometry.Builder()
            .vertices(vertices)
            .indices(listOf(0, 1, 2, 2, 1, 0))
            .build(engine)
    }
    val arrowGeometry = remember(engine) {
        createArrowGeometry(engine)
    }

    val coroutineScope  = rememberCoroutineScope()

    Scaffold(
        topBar = { ConstructorTopAppBar(
            onClickBack = {
                if(uiState.configuration.baseEquipment == null){
                    onClickBack()
                    viewModel.reset()
                }
                else{
                    viewModel.reset()
                }
            },
            onClickReset = {viewModel.reset()}
        ) },
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState)
        },
        bottomBar = {
            if(!viewModel.showAttachmentOptions) ConstructorBottomAppBar(uiState)
        }
    ) {innerPadding->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(10.dp)
        ) {
            DisposableEffect(arrowGeometry) {
                onDispose {
                    engine.safeDestroyGeometry(arrowGeometry)
                }
            }
            SceneView(
                autoCenterContent = false,
                materialLoader = materialLoader,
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

//                LightNode(
//                    type = LightManager.Type.DIRECTIONAL,
//                    apply = {
//                        direction(0.4f, -1f, -0.5f)
//                        intensity(33_000f)
//                        color(1f, 0.98f, 0.95f)
//                        castShadows(false)
//                    }
//                )
//                LightNode(type = LightManager.Type.DIRECTIONAL, apply = {
//                    direction(-0.6f, -0.4f, 0.7f); intensity(15_000f); castShadows(false)
//                })
//                LineNode(
//                    start = Position(-0.5f,0f,0f),
//                    end = Position(-0.5f,1f,0f),
//                    materialInstance = lineMaterial
//                )
//                MeshNode(
//                    primitiveType = RenderableManager.PrimitiveType.TRIANGLES,
//                    vertexBuffer = arrowGeometry.vertexBuffer,
//                    indexBuffer = arrowGeometry.indexBuffer,
//                    boundingBox = arrowGeometry.boundingBox,
//                    materialInstance = lineMaterial,
//                    apply = {
//                        position = Position(-0.5f, 0f, 0f)
//                    }
//                )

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

//                val model = rememberModelInstance(
//                    modelLoader = modelLoader,
//                    assetFileLocation = "models/rack-cable-attachment.glb"
//                )
//                model?.let{model->
//                    ModelNode(
//                        modelInstance = model,
//                        scaleToUnits = 1f,
//                        autoAnimate = false,
//                        position = Position(),
//                    )
//                }
//                SphereNode(
//                    radius = 0.02f,
//                    position = Position(),
//                    materialInstance = lineMaterial
//                )
//                SphereNode(
//                    radius = 0.02f,
//                    position = Position(z = -0.5750493f),
//                    materialInstance = lineMaterial
//                )

            }
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                if(!viewModel.showAttachmentOptions){
                    LazyRow() {
                        if(uiState.configuration.baseEquipment == null) {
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
                            items(uiState.listCategories,key = {it.category.id}){item->
                                if(item.category.category != CategoryType.POWER_RACK){
                                    Button(
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = if(item.selected) Color.Blue else Color.White,
                                            contentColor = if(item.selected) Color.White else Color.Black
                                        ),
                                        border = BorderStroke(1.dp, Color.Gray),
                                        onClick = {
                                            viewModel.updateEquipmentList(item.category.category)
                                        },
                                        modifier = Modifier.padding(5.dp)
                                    ) {
                                        Text(
                                            text = item.category.title,
                                        )
                                    }
                                }
                            }
                        }
                    }
                    LazyColumn() {
                        items(uiState.listItems,key = { it.equipment.id }){item ->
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
                                        painter = painterResource(item.image),
                                        contentDescription = null,
                                        modifier = Modifier
                                            .weight(0.8f)
                                    )

                                    Column(
                                        verticalArrangement = Arrangement.spacedBy(2.dp),
                                        modifier = Modifier.weight(2f)
                                    ) {
                                        Text(
                                            text = item.equipment.name,
                                            fontSize = 18.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = "Описание: ${item.equipment.description}",
                                        )
                                        Text(
                                            text = "Цена: ${formatPrice(item.equipment.price)} ₽",
                                        )
                                    }
                                    IconButton(
                                        onClick = {
                                            if (item.selected) viewModel.deleteEquipment(item.equipment)
                                            else {
                                                if(item.equipment.category == CategoryType.POWER_RACK){
                                                    viewModel.addEquipment(item.equipment,item.position)
                                                    viewModel.updateEquipmentList(CategoryType.MODULE)
                                                }
                                                else{
                                                    if(item.equipment.listPosition.size!=1) viewModel.updateItemSelectedList(item)
                                                    else{
                                                        val busy = viewModel.addEquipment(item.equipment,item.position)
                                                        if(busy != null) coroutineScope.launch {
                                                            snackbarHostState.showSnackbar(message = "На этом месте уже стоит элемент: ${busy.name}")
                                                        }
                                                    }
                                                }
                                            }
                                        },
                                        shape = RoundedCornerShape(20.dp),
                                        colors = IconButtonDefaults.iconButtonColors(
                                            containerColor = if (item.selected) Color(0xfff01843) else Color(0xff156fed),
                                            contentColor = Color.White
                                        ),
                                        modifier = Modifier.weight(0.4f)
                                    ) {
                                        Icon(
                                            imageVector = if (item.selected) Icons.Default.Remove else Icons.Default.Add,
                                            contentDescription = null
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
                else{
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        IconButton(
                            onClick = {
                                viewModel.deleteEquipment(uiState.itemSelected.equipment)
                                viewModel.updateShowAttachmentOptions()
                            },
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = null,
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
                    Column(
                        verticalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(start = 25.dp, top = 8.dp)
                    ) {
                        LazyColumn(
                            modifier = Modifier.weight(1f)
                        ) {
                            itemsIndexed(
                                uiState.itemSelected.listPosition,
                            ){index, item->
                                val busy = uiState.configuration.findConflict(uiState.itemSelected.equipment, item.attachmentPoint)
                                Button(
                                    enabled = busy == null,
                                    onClick = {viewModel.addEquipment(uiState.itemSelected.equipment,item.attachmentPoint)},
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor =
                                            if(item.selected) Color(0xff25e0f5) else Color.White,
                                        contentColor =
                                            if(item.selected) Color.White else Color.Black
                                    ),
                                    border = BorderStroke(1.dp, Color.Black),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                ) {
                                    Text(
                                        text = if(busy == null) "Вариант ${index+1}" else "Занято: ${busy.name}"
                                    )
                                }
                            }
                        }
                        Row(
                            horizontalArrangement = Arrangement.End,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Button(
                                onClick = {viewModel.updateShowAttachmentOptions()}
                            ) {
                                Text(
                                    text = "Выбрать"
                                )
                            }
                        }
                    }
                }
            }
        }

    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConstructorTopAppBar(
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
fun ConstructorBottomAppBar(
    uiState: ConstructorUiState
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
                val dimensions = uiState.bottomBarUiState.totalDimensions
                Text(
                    text = "Габариты В %.2f м × Ш %.2f м × Г %.2f м".format(dimensions.height,dimensions.width, dimensions.depth,),
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.padding(vertical = 3.dp))
                Text(
                    text = "Итого",
                    fontSize = 12.sp,

                )
                Text(
                    text = "${formatPrice(uiState.bottomBarUiState.totalAmount)} ₽",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )

            }
            Column {
                Button(
                    onClick = {},
                ) {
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
fun ConstructorBottomAppBarPreview(){
    ConstructorBottomAppBar(
        ConstructorUiState(
        )
    )
}
