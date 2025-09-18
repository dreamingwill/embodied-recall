package com.example.demochi.components

import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.Canvas
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import androidx.media3.ui.AspectRatioFrameLayout

enum class VideoScaleType {
    FIT,        // 适应容器，保持宽高比，可能有黑边
    FILL,       // 填充容器，保持宽高比，可能裁剪
    STRETCH     // 拉伸填充，可能变形
}

@Composable
fun VideoPlayer(
    videoUrl: String,
    modifier: Modifier = Modifier,
    autoPlay: Boolean = true,
    scaleType: VideoScaleType = VideoScaleType.FILL
) {
    val context = LocalContext.current
    var isPlaying by remember { mutableStateOf(false) }
    var showControls by remember { mutableStateOf(true) }
    var hasEnded by remember { mutableStateOf(false) }
    
    val exoPlayer = remember {
        ExoPlayer.Builder(context).build().apply {
            val mediaItem = MediaItem.fromUri(Uri.parse(videoUrl))
            setMediaItem(mediaItem)
            prepare()
            playWhenReady = autoPlay
            
            addListener(object : Player.Listener {
                override fun onIsPlayingChanged(playing: Boolean) {
                    isPlaying = playing
                }
                
                override fun onPlaybackStateChanged(playbackState: Int) {
                    hasEnded = playbackState == Player.STATE_ENDED
                    if (hasEnded) {
                        isPlaying = false
                        showControls = true
                    }
                }
            })
        }
    }

    DisposableEffect(exoPlayer) {
        onDispose {
            exoPlayer.release()
        }
    }

    Box(modifier = modifier) {
        AndroidView(
            factory = { context ->
                PlayerView(context).apply {
                    player = exoPlayer
                    useController = false // 使用自定义控制器
                    controllerAutoShow = false
                    
                    // 设置视频缩放模式
                    resizeMode = when (scaleType) {
                        VideoScaleType.FIT -> AspectRatioFrameLayout.RESIZE_MODE_FIT
                        VideoScaleType.FILL -> AspectRatioFrameLayout.RESIZE_MODE_ZOOM
                        VideoScaleType.STRETCH -> AspectRatioFrameLayout.RESIZE_MODE_FILL
                    }
                    
                    // 确保视频表面视图正确适配
                    setShowBuffering(PlayerView.SHOW_BUFFERING_WHEN_PLAYING)
                }
            },
            modifier = Modifier
                .fillMaxSize()
                .clickable {
                    showControls = !showControls
                }
        )
        
        // 自定义播放/暂停控制
        if (showControls) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.3f))
                    .clickable {
                        if (hasEnded) {
                            // 重播
                            exoPlayer.seekTo(0)
                            exoPlayer.play()
                            hasEnded = false
                        } else if (isPlaying) {
                            exoPlayer.pause()
                        } else {
                            exoPlayer.play()
                        }
                    },
                contentAlignment = Alignment.Center
            ) {
                when {
                    hasEnded -> {
                        // 自定义重播图标（播放箭头 + 圆弧）
                        Canvas(
                            modifier = Modifier.size(48.dp)
                        ) {
                            val centerX = size.width / 2
                            val centerY = size.height / 2
                            val radius = size.width * 0.3f
                            
                            // 画圆弧（表示重播的循环概念）
                            drawArc(
                                color = Color.White,
                                startAngle = -90f,
                                sweepAngle = 270f,
                                useCenter = false,
                                style = Stroke(width = 4.dp.toPx())
                            )
                            
                            // 画箭头（在圆弧末端）
                            val arrowSize = size.width * 0.1f
                            val arrowX = centerX + radius * 0.8f
                            val arrowY = centerY - radius * 0.8f
                            
                            // 箭头的三角形
                            val path = Path().apply {
                                moveTo(arrowX, arrowY)
                                lineTo(arrowX - arrowSize, arrowY - arrowSize)
                                lineTo(arrowX - arrowSize, arrowY + arrowSize)
                                close()
                            }
                            
                            drawPath(
                                path = path,
                                color = Color.White
                            )
                        }
                    }
                    isPlaying -> {
                        // 自定义暂停图标（两个竖条）
                        Canvas(
                            modifier = Modifier.size(48.dp)
                        ) {
                            val barWidth = size.width * 0.15f
                            val barHeight = size.height * 0.6f
                            val spacing = size.width * 0.2f
                            val startY = (size.height - barHeight) / 2
                            
                            // 左边的竖条
                            drawRect(
                                color = Color.White,
                                topLeft = Offset(
                                    (size.width - spacing - 2 * barWidth) / 2,
                                    startY
                                ),
                                size = androidx.compose.ui.geometry.Size(barWidth, barHeight)
                            )
                            
                            // 右边的竖条
                            drawRect(
                                color = Color.White,
                                topLeft = Offset(
                                    (size.width - spacing - 2 * barWidth) / 2 + barWidth + spacing,
                                    startY
                                ),
                                size = androidx.compose.ui.geometry.Size(barWidth, barHeight)
                            )
                        }
                    }
                    else -> {
                        // 播放图标
                        Icon(
                            imageVector = Icons.Default.PlayArrow,
                            contentDescription = "播放",
                            tint = Color.White,
                            modifier = Modifier.size(48.dp)
                        )
                    }
                }
            }
        }
    }
}
