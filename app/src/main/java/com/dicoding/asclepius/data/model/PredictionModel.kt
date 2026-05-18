package com.dicoding.asclepius.data.model


data class PredictionModel(
    val id: String,
    val source: String,
    val label: String,
    val score: Float,
)
