package com.example.constructor.ui.constructor

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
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
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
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
import com.example.constructor.ui.utils.formatPrice
import com.google.android.filament.Engine
import com.google.android.filament.LightManager
import com.google.android.filament.RenderableManager
import io.github.sceneview.SceneView
import io.github.sceneview.createDefaultCameraManipulator
import io.github.sceneview.createMaterialLoader
import io.github.sceneview.geometries.Geometry
import io.github.sceneview.math.Direction
import io.github.sceneview.math.Position
import io.github.sceneview.node.GeometryNode
import io.github.sceneview.node.LineNode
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
    viewModel: ConstructorViewModel = viewModel()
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
            onClickBack = {onClickBack()},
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
                materialLoader = materialLoader,
                engine = engine,
                modelLoader = modelLoader,
                mainLightNode = null,
                cameraManipulator = rememberCameraManipulator(
                    creator = {
                        createDefaultCameraManipulator(
                            eyePosition = Position(0f,1f,1f),
                            //targetPosition = Position()
                        ).apply {
                            minZoomDistanceFactor = 0.5f
                            maxZoomDistanceFactor = 1.2f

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
                    apply = {
                        direction(0.4f, -1f, -0.5f)
                        intensity(33_000f)
                        color(1f, 0.98f, 0.95f)
                        castShadows(false)
                    }
                )
                LightNode(type = LightManager.Type.DIRECTIONAL, apply = {
                    direction(-0.6f, -0.4f, 0.7f); intensity(15_000f); castShadows(false)
                })
                LineNode(
                    start = Position(-0.5f,0f,0f),
                    end = Position(-0.5f,1f,0f),
                    materialInstance = lineMaterial
                )
                MeshNode(
                    primitiveType = RenderableManager.PrimitiveType.TRIANGLES,
                    vertexBuffer = arrowGeometry.vertexBuffer,
                    indexBuffer = arrowGeometry.indexBuffer,
                    boundingBox = arrowGeometry.boundingBox,
                    materialInstance = lineMaterial,
                    apply = {
                        position = Position(-0.5f, 0f, 0f)
                    }
                )




                uiState.listModels.forEach {
                    val model = rememberModelInstance(
                        modelLoader = modelLoader,
                        assetFileLocation = it.item.modelInstance
                    )
                    model?.let{model->
                        ModelNode(
                            modelInstance = model,
                            scaleToUnits = it.item.scaleToUnits,
                            autoAnimate = false,
                            position = it.position,
                            apply = {
                                val duration = model.animator.getAnimationDuration(0)
                                coroutineScope.launch {
                                    playAnimation(0)
                                    delay(((duration * 1000f) - 15f).toLong().milliseconds)
                                    stopAnimation(0)
                                }
                            }
                        )
                    }
                }
            }
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                if(!viewModel.showAttachmentOptions){
                    LazyRow() {
                        items(uiState.listCategories,key = {it.id}){item->
                            Button(
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if(item.selected) Color.Blue else Color.White,
                                    contentColor = if(item.selected) Color.White else Color.Black
                                ),
                                border = BorderStroke(1.dp, Color.Gray),
                                onClick = {
                                    viewModel.updateSelectedCategory(item)
                                },
                                modifier = Modifier.padding(5.dp)
                            ) {
                                Text(
                                    text = item.title,
                                )
                            }
                        }
                    }
                    LazyColumn() {
                        items(uiState.listItems,key = { it.id }){item ->
                            Card(
                                modifier = Modifier.padding(10.dp)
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
                                            text = item.name,
                                            fontSize = 18.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = "Описание: ${item.description}",
                                        )
                                        Text(
                                            text = "Цена: ${formatPrice(item.price)} ₽",
                                        )
                                    }
                                    IconButton(
                                        onClick = {
                                            if (item.selected) {
                                                viewModel.deleteSceneModel(item)
                                            } else {
                                                if(item.listPosition.size!=1){
                                                    viewModel.updateItemSelectedList(item)
                                                }
                                                else{
                                                    viewModel.addSceneModel(item,item.listPosition[0].position)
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
                                viewModel.deleteSceneModel(uiState.itemSelected)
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
                                Button(
                                    onClick = {
                                        val itemOccupied = viewModel.changePosition(uiState.itemSelected,item.position)
                                        if(itemOccupied!=null){
                                            coroutineScope.launch {
                                                snackbarHostState.showSnackbar(
                                                    message = "На этом месте уже стоит элемент: ${itemOccupied.name}"
                                                )
                                            }
                                        }
                                    },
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
                                        text = "Вариант ${index+1}"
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
    uiState: UiState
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
            verticalAlignment = Alignment.CenterVertically,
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
                    text = "Цена: ${formatPrice(uiState.bottomBarUiState.totalAmount)} ₽",
                    fontSize = 15.sp
                )
                Text(
                    text = "Опций: ${uiState.bottomBarUiState.quantity} шт.",
                    fontSize = 15.sp
                )
            }
            Button(
                onClick = {},
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = "Далее"
                )
            }
        }
    }
}

@Preview(showBackground = true, fontScale = 1f)
@Composable
fun ConstructorScreenPreview(){
    ConstructorScreen({})
}