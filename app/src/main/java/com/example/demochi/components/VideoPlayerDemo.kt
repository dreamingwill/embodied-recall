package com.example.demochi.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun VideoPlayerDemo(
    videoUrl: String,
    modifier: Modifier = Modifier
) {
    var currentScaleType by remember { mutableStateOf(VideoScaleType.FILL) }
    
    Column(modifier = modifier) {
        // 视频播放器
        VideoPlayer(
            videoUrl = videoUrl,
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp),
            scaleType = currentScaleType,
            autoPlay = false
        )
        
        // 缩放模式切换按钮
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { currentScaleType = VideoScaleType.FIT },
                modifier = Modifier.weight(1f)
            ) {
                Text("适应 (FIT)")
            }
            
            Button(
                onClick = { currentScaleType = VideoScaleType.FILL },
                modifier = Modifier.weight(1f)
            ) {
                Text("填充 (FILL)")
            }
            
            Button(
                onClick = { currentScaleType = VideoScaleType.STRETCH },
                modifier = Modifier.weight(1f)
            ) {
                Text("拉伸 (STRETCH)")
            }
        }
        
        // 说明文字
        Text(
            text = when (currentScaleType) {
                VideoScaleType.FIT -> "适应模式：保持宽高比，完整显示视频，可能有黑边"
                VideoScaleType.FILL -> "填充模式：保持宽高比，填满容器，可能裁剪部分内容"
                VideoScaleType.STRETCH -> "拉伸模式：填满容器，可能改变宽高比"
            },
            modifier = Modifier.padding(8.dp)
        )
    }
}
