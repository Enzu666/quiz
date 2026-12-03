package com.example.quizatron.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Cores usadas no app
val AzulClaro = Color(0xFF66DCFC)
val Rosa = Color(0xFFFF94D4)
val Amarelo = Color(0xFFFFDD2D)
val VerdeClaro = Color(0xFF6FD8A8)
val VerdeCerto = Color(0xFF4CAF50)
val VermelhoErrado = Color(0xFFE53935)

// Logo feita com bolinhas. Se tiver o PNG do logo, troque por Image(painterResource(R.drawable.logo), ...)
@Composable
fun QuizLogo(size: Dp = 48.dp) {
    val letras = listOf("Q" to AzulClaro, "U" to Amarelo, "I" to Rosa, "Z" to VerdeClaro)
    Row(verticalAlignment = Alignment.CenterVertically) {
        letras.forEach { (letra, cor) ->
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(size)
                    .clip(CircleShape)
                    .background(cor)
                    .border(2.dp, Color.Black, CircleShape)
            ) {
                Text(
                    text = letra,
                    fontWeight = FontWeight.Bold,
                    fontSize = (size.value / 2).sp,
                    color = Color.Black
                )
            }
            Spacer(Modifier.width(6.dp))
        }
    }
}
