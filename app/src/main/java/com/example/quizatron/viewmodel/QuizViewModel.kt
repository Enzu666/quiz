package com.example.quizatron.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.quizatron.model.Question
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class QuizViewModel : ViewModel() {

    val questions = listOf(
        Question(
            "Qual é a capital da França?",
            listOf("Londres", "Berlim", "Paris", "Madri"),
            correctIndex = 2
        ),
        Question(
            "Qual planeta é conhecido como planeta vermelho?",
            listOf("Vênus", "Marte", "Júpiter", "Saturno"),
            correctIndex = 1
        ),
        Question(
            "Qual é o maior oceano do mundo?",
            listOf("Atlântico", "Índico", "Pacífico", "Ártico"),
            correctIndex = 2
        )
    )

    // ----- Estado (observado pela View) -----
    var playerName by mutableStateOf("")
        private set
    var currentIndex by mutableIntStateOf(0)
        private set
    var score by mutableIntStateOf(0)
        private set
    var selectedIndex by mutableStateOf<Int?>(null)
        private set
    var finished by mutableStateOf(false)
        private set

    val currentQuestion: Question
        get() = questions[currentIndex]

    val total: Int
        get() = questions.size

    // ----- Ações (chamadas pela View) -----
    fun onNameChange(name: String) {
        playerName = name
    }

    fun selectAnswer(index: Int) {
        if (selectedIndex != null) return        // evita múltiplos cliques
        selectedIndex = index
        if (index == currentQuestion.correctIndex) score++

        viewModelScope.launch {
            delay(1200)                          // tempo para ver verde/vermelho
            if (currentIndex < total - 1) {
                currentIndex++
                selectedIndex = null
            } else {
                finished = true
            }
        }
    }

    fun restart() {
        currentIndex = 0
        score = 0
        selectedIndex = null
        finished = false
    }
}
