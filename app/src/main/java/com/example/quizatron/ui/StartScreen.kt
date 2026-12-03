package com.example.quizatron.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.quizatron.viewmodel.QuizViewModel

@Composable
fun StartScreen(viewModel: QuizViewModel, onStart: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AzulClaro)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        QuizLogo(size = 56.dp)

        Spacer(Modifier.height(64.dp))

        Text("QUIZATRON 3000", fontSize = 30.sp, color = Color.Black)

        Spacer(Modifier.height(24.dp))

        // Desafio 2: nome do jogador
        OutlinedTextField(
            value = viewModel.playerName,
            onValueChange = viewModel::onNameChange,
            label = { Text("Seu nome") },
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White
            ),
            modifier = Modifier.fillMaxWidth(0.8f)
        )

        Spacer(Modifier.height(24.dp))

        Button(
            onClick = onStart,
            enabled = viewModel.playerName.isNotBlank(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Amarelo,
                contentColor = Color.Black,
                disabledContainerColor = Amarelo.copy(alpha = 0.5f)
            ),
            border = BorderStroke(1.dp, Color.Black),
            modifier = Modifier
                .fillMaxWidth(0.8f)
                .height(56.dp)
        ) {
            Text("COMEÇAR!", fontSize = 18.sp)
        }
    }
}
