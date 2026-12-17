
package com.destro.dst

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val DstBackground = Color(0xFF111519)
private val DstAccent = Color(0xFF35C6D9)
private val DstSecondary = Color(0xFF9AA7AE)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                DstHomeScreen()
            }
        }
    }
}

@Composable
fun DstHomeScreen() {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = DstBackground
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(DstBackground),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "DST",
                color = DstAccent,
                fontSize = 42.sp,
                fontWeight = FontWeight.ExtraBold
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "VOICE",
                color = Color.White,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 5.sp
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Your convoy. Your crew. One voice.",
                color = DstSecondary,
                fontSize = 13.sp
            )

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "INITIALIZING SYSTEM",
                color = DstAccent,
                fontSize = 11.sp,
                letterSpacing = 2.sp
            )
        }
    }
}
