
package com.fiifii.link

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                FiiFiiLinkHome()
            }
        }
    }
}

private val NeonGreen = Color(0xFFB7F34A)
private val NeonCyan = Color(0xFF00E5F2)
private val DeepBlack = Color(0xFF080B0B)
private val Panel = Color(0xFF151D1B)

@Composable
private fun FiiFiiLinkHome() {

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = DeepBlack
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = "FiiFiiLINK",
                color = NeonGreen,
                fontSize = 34.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 2.sp
            )

            Text(
                text = "PLAY  •  LINK  •  REPEAT",
                color = NeonCyan,
                fontSize = 12.sp,
                letterSpacing = 3.sp
            )

            Spacer(Modifier.height(42.dp))

            ModeButton(
                "JOUER",
                "Lancer une partie"
            ) {}

            Spacer(Modifier.height(14.dp))

            ModeButton(
                "LINK SOLO",
                "Deux consoles sur un téléphone"
            ) {}

            Spacer(Modifier.height(14.dp))

            ModeButton(
                "LINK RÉSEAU",
                "Jouer avec un autre téléphone"
            ) {}

            Spacer(Modifier.height(34.dp))

            Text(
                text = "MOTEUR mGBA",
                color = NeonCyan,
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp
            )

            Text(
                text = "Base Android initialisée",
                color = Color.LightGray,
                fontSize = 11.sp
            )

            Spacer(Modifier.height(24.dp))

            Text(
                text = "FiiFiiLink • VERSION 0.1.0",
                color = Color.Gray,
                fontSize = 10.sp
            )
        }
    }
}

@Composable
private fun ModeButton(
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {

    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(72.dp),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Panel,
            contentColor = NeonGreen
        )
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                title,
                fontWeight = FontWeight.Black,
                fontSize = 16.sp
            )

            Text(
                subtitle,
                color = Color.LightGray,
                fontSize = 10.sp
            )
        }
    }
}
