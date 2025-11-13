package com.example.periodapp

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

data class PhaseInfo(
    val phase: CyclePhase,
    val arabicName: String,
    val englishName: String,
    val emoji: String,
    val description: String,
    val colors: List<Color>,
    val icon: ImageVector
)