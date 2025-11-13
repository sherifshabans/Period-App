package com.example.periodapp

import java.time.LocalDate

data class PeriodRecord(
    val startDate: LocalDate,
    val endDate: LocalDate? = null,
    val cycleLength: Int = 28,
    val symptoms: List<String> = emptyList()
)