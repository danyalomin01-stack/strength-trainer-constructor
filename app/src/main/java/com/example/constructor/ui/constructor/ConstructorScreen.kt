package com.example.constructor.ui.constructor

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.github.sceneview.SceneView
import io.github.sceneview.createDefaultCameraManipulator
import io.github.sceneview.math.Position
import io.github.sceneview.rememberCameraManipulator
import io.github.sceneview.rememberEngine
import io.github.sceneview.rememberModelInstance
import io.github.sceneview.rememberModelLoader

@Composable
fun ConstructorScreen(
    onClickBack: () -> Unit
){
    val engine = rememberEngine()
    val modelLoader = rememberModelLoader(engine)
    var rem by remember { mutableStateOf(false) }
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
                            eyePosition = Position(0f,1f,2f),
                            //targetPosition = Position()
                        ).apply {
                            minZoomDistanceFactor = 0.3f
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
                val model = rememberModelInstance(
                    modelLoader = modelLoader,
                    assetFileLocation = "models/power_rack.glb"
                )
                model?.let{
                    ModelNode(
                        modelInstance = it,
                        scaleToUnits = 1.0f
                    )
                }

                if(rem){
                    rememberModelInstance(
                        modelLoader = modelLoader,
                        assetFileLocation = "models/bench.glb"
                    )?.let {
                        ModelNode(
                            modelInstance = it,
                            scaleToUnits = 0.5f,
                            position = Position(0f,0f,0.3f)
                        )
                    }
                }
            }
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                Button(
                    onClick = {rem = !rem},
                    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
                ) {
                    Text(
                        text = "Добавить"
                    )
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

@Preview(showBackground = true)
@Composable
fun ConstructorScreenPreview(){
    ConstructorScreen({})
}