package com.example.quizatron

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.quizatron.ui.QuizScreen
import com.example.quizatron.ui.ResultScreen
import com.example.quizatron.ui.StartScreen
import com.example.quizatron.viewmodel.QuizViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                val navController = rememberNavController()
                // Um único ViewModel compartilhado entre as 3 telas
                val quizViewModel: QuizViewModel = viewModel()

                NavHost(navController = navController, startDestination = "start") {

                    composable("start") {
                        StartScreen(
                            viewModel = quizViewModel,
                            onStart = { navController.navigate("quiz") }
                        )
                    }

                    composable("quiz") {
                        QuizScreen(
                            viewModel = quizViewModel,
                            onFinish = {
                                navController.navigate("result") {
                                    popUpTo("quiz") { inclusive = true }
                                }
                            }
                        )
                    }

                    composable("result") {
                        ResultScreen(
                            viewModel = quizViewModel,
                            onRestart = {
                                quizViewModel.restart()
                                navController.navigate("start") {
                                    popUpTo("start") { inclusive = true }
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}
