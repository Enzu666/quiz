package com.example.quizatron.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.quizatron.viewmodel.QuizViewModel

@Composable
fun QuizScreen(viewModel: QuizViewModel, onFinish: () -> Unit) {

    // Quando o ViewModel avisa que acabou, a View navega para o resultado
    LaunchedEffect(viewModel.finished) {
        if (viewModel.finished) onFinish()
    }

    val question = viewModel.currentQuestion
    val selected = viewModel.selectedIndex

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Rosa)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        QuizLogo(size = 36.dp)

        Spacer(Modifier.height(24.dp))

        Surface(
            color = VerdeClaro,
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.dp, Color.Black)
        ) {
            Text(
                "Pergunta ${viewModel.currentIndex + 1} de ${viewModel.total}",
                fontSize = 22.sp,
                modifier = Modifier.padding(horizontal = 32.dp, vertical = 12.dp)
            )
        }

        Spacer(Modifier.height(16.dp))

        Card(
            colors = CardDefaults.cardColors(containerColor = Color.White),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(Modifier.padding(16.dp)) {
                Text(question.text, fontSize = 20.sp)
                Spacer(Modifier.height(16.dp))

                question.options.forEachIndexed { index, option ->
                    // Desafio 3: cores das respostas
                    val cor = when {
                        selected == null -> Color.White
                        index == question.correctIndex -> VerdeCerto      // correta sempre verde
                        index == selected -> VermelhoErrado               // escolhida errada
                        else -> Color.White
                    }

                    OutlinedButton(
                        onClick = { viewModel.selectAnswer(index) },
                        enabled = selected == null,
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = cor,
                            contentColor = Color.Black,
                            disabledContainerColor = cor,
                            disabledContentColor = Color.Black
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                    ) {
                        Text(option, modifier = Modifier.fillMaxWidth())
                    }
                    Spacer(Modifier.height(10.dp))
                }
            }
        }
    }
}
