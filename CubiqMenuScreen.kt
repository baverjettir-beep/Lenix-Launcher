package com.cubiq.launcher.v2.ui

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class CubiqMenuState(
    val selectedVersion: String = "1.21.4",
    val selectedRenderer: String = "MobileGlues",
    val ramMb: Int = 2048
)

@Composable
fun CubiqMenuScreen(
    state: CubiqMenuState = CubiqMenuState(),
    onPlayClick: () -> Unit = {},
    onSettingsClick: () -> Unit = {},
    onVersionCycleClick: () -> Unit = {},
    onRendererCycleClick: () -> Unit = {}
) {
    val infiniteTransition = rememberInfiniteTransition(label = "cubiq_v2_menu_anim")

    val shiftX by infiniteTransition.animateFloat(
        initialValue = -400f,
        targetValue = 1400f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 7000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "cubiq_shift_x"
    )

    val shiftY by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1900f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 9000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "cubiq_shift_y"
    )

    val purpleToBlackBrush = Brush.linearGradient(
        colors = listOf(
            Color(0xFF7B2CBF), // Parlak mor
            Color(0xFF4A0E78), // Koyu mor
            Color(0xFF19032E), // Gece moru
            Color(0xFF050507)  // Siyaha yakın koyu zemin
        ),
        start = Offset(shiftX * 0.25f, 0f),
        end = Offset(shiftX, shiftY)
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(purpleToBlackBrush)
            .padding(24.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text(
                text = "CUBIQ LAUNCHER V2",
                color = Color.White,
                fontSize = 28.sp,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 2.sp
            )

            Text(
                text = "Mor → Siyah Dinamik Menü • Patch Tabanı",
                color = Color(0xFFD8B4FE),
                fontSize = 13.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Durum Kartı (Sürüm / Renderer / RAM)
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        width = 1.dp,
                        color = Color(0x55C084FC),
                        shape = RoundedCornerShape(18.dp)
                    ),
                shape = RoundedCornerShape(18.dp),
                color = Color(0x6612061F)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Sürüm: ${state.selectedVersion}",
                            color = Color.White,
                            fontWeight = FontWeight.SemiBold,
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Text(
                            text = "Renderer: ${state.selectedRenderer}",
                            color = Color(0xFFC084FC),
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                    Text(
                        text = "${state.ramMb} MB",
                        color = Color(0xFFE9D5FF),
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // Hızlı Değiştirme Butonları
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = onVersionCycleClick,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White)
                ) {
                    Text("Sürüm", maxLines = 1)
                }
                OutlinedButton(
                    onClick = onRendererCycleClick,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White)
                ) {
                    Text("Renderer", maxLines = 1)
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            Button(
                onClick = onPlayClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF9D4EDD),
                    contentColor = Color.White
                )
            ) {
                Text(
                    text = "OYNA",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            OutlinedButton(
                onClick = onSettingsClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White)
            ) {
                Text(
                    text = "AYARLAR",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}