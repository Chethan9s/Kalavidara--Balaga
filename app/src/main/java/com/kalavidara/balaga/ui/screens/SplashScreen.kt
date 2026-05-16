package com.kalavidara.balaga.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kalavidara.balaga.ui.theme.Saffron
import com.kalavidara.balaga.ui.theme.TurmericYellow
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onFinished: () -> Unit) {
    val alpha by animateFloatAsState(
        targetValue = 1f,
        animationSpec = tween(durationMillis = 800),
        label = "splash_fade"
    )

    LaunchedEffect(Unit) {
        delay(1800)
        onFinished()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Saffron),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.alpha(alpha)
        ) {
            // Drum emoji as icon
            Text("🥁", fontSize = 72.sp)

            Spacer(Modifier.height(24.dp))

            Text(
                text = "ಕಲಾವಿದರ ಬಳಗ",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Serif,
                color = Color.White
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = "Kalavidara Balaga",
                fontSize = 18.sp,
                color = Color.White.copy(alpha = 0.85f)
            )

            Spacer(Modifier.height(4.dp))

            Text(
                text = "Folk Artist Talent Hub",
                fontSize = 13.sp,
                color = Color.White.copy(alpha = 0.7f)
            )

            Spacer(Modifier.height(40.dp))

            // Decorative divider
            Box(
                modifier = Modifier
                    .width(60.dp)
                    .height(2.dp)
                    .background(TurmericYellow)
            )

            Spacer(Modifier.height(40.dp))

            Text(
                text = "Connecting Karnataka's Folk Artists\nwith the World",
                fontSize = 13.sp,
                color = Color.White.copy(alpha = 0.65f),
                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                lineHeight = 20.sp
            )
        }
    }
}
