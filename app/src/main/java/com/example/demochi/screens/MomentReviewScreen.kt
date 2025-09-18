package com.example.demochi.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleOut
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import kotlinx.coroutines.launch
import com.example.demochi.R
import com.example.demochi.components.VideoPlayer
import com.example.demochi.components.VideoScaleType
import com.example.demochi.components.VideoThumbnail
import com.example.demochi.model.MockData
import com.example.demochi.model.Moment
import com.example.demochi.ui.theme.Blue100
import com.example.demochi.ui.theme.Blue600
import com.example.demochi.ui.theme.Blue700
import com.example.demochi.ui.theme.EmbodiedRecallTheme
import com.example.demochi.ui.theme.Gray100
import com.example.demochi.ui.theme.Gray200
import com.example.demochi.ui.theme.Gray500
import com.example.demochi.ui.theme.Gray600
import com.example.demochi.ui.theme.Gray800

@Composable
fun MomentReviewScreen(
    sceneId: String,
    onBackClick: () -> Unit
) {
    val moments = remember { 
        mutableStateListOf<Moment>().apply {
            addAll(MockData.moments[sceneId] ?: MockData.moments["default"] ?: emptyList())
        }
    }
    val keptMoments = remember { mutableStateListOf<Moment>() }
    var selectedTabIndex by remember { mutableIntStateOf(0) }
    val sceneName = remember {
        MockData.scenes.find { it.id == sceneId }?.name ?: sceneId.capitalize()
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
            ) {
                // Header
                ReviewHeader(
                    sceneName = sceneName,
                    onBackClick = onBackClick
                )
                
                // Tabs
                TabRow(
                    selectedTabIndex = selectedTabIndex,
                    containerColor = Color.White,
                    contentColor = Blue600
                ) {
                    Tab(
                        selected = selectedTabIndex == 0,
                        onClick = { selectedTabIndex = 0 },
                        text = {
                            Text(
                                text = "${stringResource(R.string.pending)} (${moments.size})",
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    )
                    Tab(
                        selected = selectedTabIndex == 1,
                        onClick = { selectedTabIndex = 1 },
                        text = {
                            Text(
                                text = "${stringResource(R.string.kept)} (${keptMoments.size})",
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    )
                }
                
                HorizontalDivider(color = Gray200)
                
                // Content based on selected tab
                when (selectedTabIndex) {
                    0 -> PendingMomentsList(
                        moments = moments,
                        onKeep = { moment ->
                            moments.remove(moment)
                            keptMoments.add(moment)
                        },
                        onDiscard = { moment ->
                            moments.remove(moment)
                        }
                    )
                    1 -> KeptMomentsList(moments = keptMoments)
                }
            }
        }
    }
}

@Composable
fun ReviewHeader(
    sceneName: String,
    onBackClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onBackClick) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = stringResource(R.string.back),
                tint = Blue600
            )
        }
        
        Text(
            text = stringResource(R.string.review_moments_from, sceneName),
            style = MaterialTheme.typography.titleLarge.copy(
                fontWeight = FontWeight.Bold,
                color = Gray800
            ),
            textAlign = TextAlign.Center,
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
fun PendingMomentsList(
    moments: List<Moment>,
    onKeep: (Moment) -> Unit,
    onDiscard: (Moment) -> Unit
) {
    val visibleMoments = remember { mutableStateListOf<Moment>().apply { addAll(moments) } }
    
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(
            items = visibleMoments,
            key = { it.id }
        ) { moment ->
            MomentCard(
                moment = moment,
                onKeep = {
                    visibleMoments.remove(moment)
                    onKeep(moment)
                },
                onDiscard = {
                    visibleMoments.remove(moment)
                    onDiscard(moment)
                }
            )
        }
    }
}

@Composable
fun KeptMomentsList(moments: List<Moment>) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(
            items = moments,
            key = { it.id }
        ) { moment ->
            MomentCard(
                moment = moment,
                showActions = false
            )
        }
    }
}

@Composable
fun MomentCard(
    moment: Moment,
    showActions: Boolean = true,
    onKeep: () -> Unit = {},
    onDiscard: () -> Unit = {}
) {
    var visible by remember { mutableStateOf(true) }
    var showVideo by remember { mutableStateOf(false) }
    val coroutineScope = rememberCoroutineScope()
    
    AnimatedVisibility(
        visible = visible,
        exit = fadeOut(animationSpec = tween(300)) + 
               scaleOut(animationSpec = tween(300), targetScale = 0.95f)
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                // Video or Image with play button overlay
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(Gray100)
                        .clickable { 
                            if (moment.videoUrl != null) {
                                showVideo = !showVideo
                            }
                        }
                ) {
                    if (showVideo && moment.videoUrl != null) {
                        VideoPlayer(
                            videoUrl = moment.videoUrl,
                            modifier = Modifier.fillMaxSize(),
                            autoPlay = true,
                            scaleType = VideoScaleType.FILL
                        )
                    } else {
                        if (moment.videoUrl != null) {
                            // 显示视频的第一帧作为缩略图
                            VideoThumbnail(
                                videoUrl = moment.videoUrl,
                                fallbackImageUrl = moment.imageUrl,
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop
                            )
                        } else {
                            // 显示普通图片
                            AsyncImage(
                                model = ImageRequest.Builder(LocalContext.current)
                                    .data(moment.imageUrl)
                                    .crossfade(true)
                                    .build(),
                                contentDescription = null,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                        }
                        
                        // 只有当有视频URL时才显示播放按钮
                        if (moment.videoUrl != null) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(Color.Black.copy(alpha = 0.2f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.PlayArrow,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(48.dp)
                                )
                            }
                        }
                    }
                }
                
                // Moment details
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 12.dp)
                ) {
                    Text(
                        text = moment.time,
                        style = MaterialTheme.typography.bodyMedium.copy(color = Gray500)
                    )
                    
                    Spacer(modifier = Modifier.height(4.dp))
                    
                    Text(
                        text = stringResource(R.string.key_action, moment.action),
                        style = MaterialTheme.typography.bodyLarge.copy(
                            fontWeight = FontWeight.SemiBold,
                            color = Gray800
                        )
                    )
                }
                
                // Action buttons
                if (showActions) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Button(
                            onClick = {
                                visible = false
                                coroutineScope.launch {
                                    kotlinx.coroutines.delay(300)
                                    onDiscard()
                                }
                            },
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Gray200,
                                contentColor = Gray600
                            ),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = stringResource(R.string.discard),
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                        
                        Button(
                            onClick = {
                                visible = false
                                coroutineScope.launch {
                                    kotlinx.coroutines.delay(300)
                                    onKeep()
                                }
                            },
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Blue100,
                                contentColor = Blue700
                            ),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = stringResource(R.string.keep),
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }
            }
        }
    }
}

private fun String.capitalize(): String {
    return this.replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() }
}
