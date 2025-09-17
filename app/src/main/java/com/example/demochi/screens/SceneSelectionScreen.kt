package com.example.demochi.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.demochi.R
import com.example.demochi.model.MockData
import com.example.demochi.model.Scene
import com.example.demochi.ui.theme.Blue50
import com.example.demochi.ui.theme.Blue600
import com.example.demochi.ui.theme.EmbodiedRecallTheme
import com.example.demochi.ui.theme.Gray200
import com.example.demochi.ui.theme.Gray500
import com.example.demochi.ui.theme.Gray600
import com.example.demochi.ui.theme.Gray800
import com.example.demochi.ui.theme.Green600

@Composable
fun SceneSelectionScreen(onSceneSelected: (String) -> Unit) {
    var selectedScene by remember { mutableStateOf<Scene?>(null) }
    var customScene by remember { mutableStateOf("") }
    val focusManager = LocalFocusManager.current

    EmbodiedRecallTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Status Card
                StatusCard()
                
                // Scene Selection
                Text(
                    text = stringResource(R.string.select_scene),
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = Gray800
                    ),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
                
                // Scene Grid
                SceneGrid(
                    scenes = MockData.scenes,
                    selectedScene = selectedScene,
                    onSceneSelected = { scene ->
                        selectedScene = scene
                        customScene = ""
                    }
                )
                
                // Or Divider
                OrDivider()
                
                // Custom Scene Input
                OutlinedTextField(
                    value = customScene,
                    onValueChange = { 
                        customScene = it
                        if (it.isNotEmpty()) {
                            selectedScene = null
                        }
                    },
                    placeholder = { 
                        Text(stringResource(R.string.custom_scene_hint)) 
                    },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                    keyboardActions = KeyboardActions(
                        onDone = { focusManager.clearFocus() }
                    )
                )
                
                Spacer(modifier = Modifier.weight(1f))
                
                // Start Button
                Button(
                    onClick = {
                        val sceneId = selectedScene?.id ?: 
                            if (customScene.isNotEmpty()) customScene.lowercase() else return@Button
                        onSceneSelected(sceneId)
                    },
                    enabled = selectedScene != null || customScene.isNotEmpty(),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Blue600,
                        disabledContainerColor = Gray200
                    )
                ) {
                    Text(
                        text = stringResource(R.string.start_capturing),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
fun StatusCard() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stringResource(R.string.ring_glasses_status),
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = Gray800
                ),
                modifier = Modifier.padding(bottom = 8.dp)
            )
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                DeviceStatusItem(name = stringResource(R.string.ring), isConnected = true)
                DeviceStatusItem(name = stringResource(R.string.glasses), isConnected = true)
            }
        }
    }
}

@Composable
fun DeviceStatusItem(name: String, isConnected: Boolean) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "$name: ",
            style = MaterialTheme.typography.bodyMedium.copy(color = Gray600)
        )
        Text(
            text = stringResource(R.string.connected),
            style = MaterialTheme.typography.bodyMedium.copy(
                fontWeight = FontWeight.SemiBold,
                color = Green600
            )
        )
    }
}

@Composable
fun SceneGrid(
    scenes: List<Scene>,
    selectedScene: Scene?,
    onSceneSelected: (Scene) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        for (i in scenes.indices step 3) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                for (j in 0..2) {
                    val index = i + j
                    if (index < scenes.size) {
                        SceneCard(
                            scene = scenes[index],
                            isSelected = scenes[index] == selectedScene,
                            onClick = { onSceneSelected(scenes[index]) },
                            modifier = Modifier.weight(1f)
                        )
                    } else {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

@Composable
fun SceneCard(
    scene: Scene,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val borderColor = if (isSelected) Blue600 else Color.Transparent
    val backgroundColor = if (isSelected) Blue50 else Color.White
    
    Box(
        modifier = modifier
            .shadow(
                elevation = if (isSelected) 4.dp else 2.dp,
                shape = RoundedCornerShape(12.dp)
            )
            .clip(RoundedCornerShape(12.dp))
            .background(backgroundColor)
            .border(
                width = 2.dp,
                color = borderColor,
                shape = RoundedCornerShape(12.dp)
            )
            .clickable(onClick = onClick)
            .padding(12.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = scene.emoji,
                fontSize = 32.sp,
                textAlign = TextAlign.Center
            )
            
            Spacer(modifier = Modifier.height(4.dp))
            
            Text(
                text = scene.name,
                style = MaterialTheme.typography.bodySmall.copy(
                    fontWeight = FontWeight.SemiBold,
                    color = Gray800
                ),
                textAlign = TextAlign.Center,
                maxLines = 2,
                minLines = 2
            )
            
            if (isSelected) {
                Box(
                    modifier = Modifier
                        .size(20.dp)
                        .background(Blue600, RoundedCornerShape(10.dp))
                        .align(Alignment.CenterHorizontally),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(14.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun OrDivider() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
                .height(1.dp)
                .background(Gray200)
        )
        Text(
            text = stringResource(R.string.or),
            style = MaterialTheme.typography.bodyMedium.copy(color = Gray500),
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        Box(
            modifier = Modifier
                .weight(1f)
                .height(1.dp)
                .background(Gray200)
        )
    }
}
