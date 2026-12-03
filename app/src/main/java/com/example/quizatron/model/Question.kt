package com.example.quizatron.model

data class Question(
    val text: String,
    val options: List<String>,
    val correctIndex: Int
)
