package com.example.constructor.ui.constructor

import android.graphics.drawable.shapes.Shape
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.mandatorySystemGesturesPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonColors
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.constructor.R
import com.google.android.filament.gltfio.Animator
import io.github.sceneview.SceneView
import io.github.sceneview.createDefaultCameraManipulator
import io.github.sceneview.math.Position
import io.github.sceneview.rememberCameraManipulator
import io.github.sceneview.rememberEngine
import io.github.sceneview.rememberModelInstance
import io.github.sceneview.rememberModelLoader
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun ConstructorScreen(
    onClickBack: () -> Unit,
    viewModel: ConstructorViewModel = viewModel()
){
    val uiState by viewModel.uiState.collectAsState()

    val engine = rememberEngine()
    val modelLoader = rememberModelLoader(engine)
    val coroutineScope  = rememberCoroutineScope()

    Scaffold(
        topBar = { ConstructorTopAppBar(
            onClickBack = {onClickBack()}
        ) },
        bottomBar = { ConstructorBottomAppBar() }
    ) {innerPadding->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(10.dp)
        ) {
            SceneView(
                engine = engine,
                modelLoader = modelLoader,
                cameraManipulator = rememberCameraManipulator(
                    creator = {
                        createDefaultCameraManipulator(
                            eyePosition = Position(0f,1f,1f),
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
                uiState.listModels.forEach {
                    val model = rememberModelInstance(
                        modelLoader = modelLoader,
                        assetFileLocation = it.modelInstance
                    )
                    model?.let{model->
                        ModelNode(
                            modelInstance = model,
                            scaleToUnits = it.scaleToUnits,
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
                LazyRow() {
                    items(uiState.listCategories){item->
                        Button(
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if(item.selected) Color.Blue else Color.White,
                                contentColor = if(item.selected) Color.White else Color.Black
                            ),
                            border = BorderStroke(1.dp, Color.Gray),
                            onClick = {
                                viewModel.updateSelected(item)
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
                    items(uiState.listItems){item ->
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
                                        text = item.description,
                                    )
                                    Text(
                                        text = item.price,
                                    )
                                }
                                IconButton(
                                    onClick = {
                                        viewModel.addSceneModel(item)
                                    },
                                    shape = RoundedCornerShape(20.dp),
                                    colors = IconButtonDefaults.iconButtonColors(
                                        containerColor = Color(0xff156fed),
                                        contentColor = Color.White
                                    ),
                                    modifier = Modifier
                                        .weight(0.4f)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Add,
                                        contentDescription = null
                                    )
                                }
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
    onClickBack: () -> Unit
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
                onClick = {},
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

){
    BottomAppBar(
        containerColor = Color.White,
        modifier = Modifier.shadow(
            elevation = 10.dp
        )
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(15.dp)
        ) {
            Column(
                modifier = Modifier.weight(2f)
            ) {
                Text(
                    text = "Цена: [цена]",
                    fontSize = 15.sp
                )
                Text(
                    text = "Опций: [кол-во]",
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