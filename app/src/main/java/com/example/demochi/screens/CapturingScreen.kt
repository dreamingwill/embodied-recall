package com.example.demochi.screens

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Camera
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.demochi.R
import com.example.demochi.model.MockData
import com.example.demochi.ui.theme.Blue600
import com.example.demochi.ui.theme.EmbodiedRecallTheme
import com.example.demochi.ui.theme.Gray200
import com.example.demochi.ui.theme.Gray500
import com.example.demochi.ui.theme.Gray600
import com.example.demochi.ui.theme.Gray800
import kotlinx.coroutines.delay

@Composable
fun CapturingScreen(
    sceneId: String,
    onViewCapturedMoments: (String) -> Unit,
    onEndSession: () -> Unit
) {
    var capturedCount by remember { mutableIntStateOf(0) }
    val sceneName = remember {
        MockData.scenes.find { it.id == sceneId }?.name ?: sceneId.replaceFirstChar { 
            if (it.isLowerCase()) it.titlecase() else it.toString() 
        }
    }
    
    // Simulate capturing moments over time
    LaunchedEffect(sceneId) {
        delay(2000) // Wait 2 seconds
        capturedCount = 1
        delay(3000) // Wait 3 more seconds
        capturedCount = 2
        delay(4000) // Wait 4 more seconds
        capturedCount = 3
    }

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
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Main content
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    // Camera icon with pulsing red dot
                    CameraWithPulsingDot()
                    
                    Spacer(modifier = Modifier.height(24.dp))
                    
                    // Monitoring text
                    Text(
                        text = stringResource(R.string.monitoring),
                        style = MaterialTheme.typography.headlineLarge.copy(
                            fontWeight = FontWeight.Bold,
                            color = Gray800
                        )
                    )
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    // Scene info
                    Text(
                        text = stringResource(R.string.scene_label, sceneName),
                        style = MaterialTheme.typography.titleMedium.copy(
                            color = Gray600
                        )
                    )
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    // Description
                    Text(
                        text = stringResource(R.string.monitoring_description),
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = Gray500,
                            textAlign = TextAlign.Center
                        ),
                        modifier = Modifier.padding(horizontal = 32.dp)
                    )
                }
                
                // Bottom buttons
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // View captured moments button
                    Button(
                        onClick = { onViewCapturedMoments(sceneId) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Blue600
                        )
                    ) {
                        Text(
                            text = stringResource(R.string.view_captured_moments, capturedCount),
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    
                    // End session button
                    Button(
                        onClick = onEndSession,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Gray200,
                            contentColor = Gray600
                        )
                    ) {
                        Text(
                            text = stringResource(R.string.end_session),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun CameraWithPulsingDot() {
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val alpha by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 0.3f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000),
            repeatMode = RepeatMode.Reverse
        ),
        label = "alpha"
    )
    
    Box(
        contentAlignment = Alignment.Center
    ) {
        // Main camera circle
        Box(
            modifier = Modifier
                .size(128.dp)
                .clip(CircleShape)
                .background(Blue600),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Camera,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(64.dp)
            )
        }
        
        // Pulsing red dot
        Box(
            modifier = Modifier
                .size(32.dp)
                .clip(CircleShape)
                .background(Color.Red.copy(alpha = alpha))
                .align(Alignment.TopEnd),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .size(24.dp)
                    .clip(CircleShape)
                    .background(Color.Red)
            )
        }
    }
}
