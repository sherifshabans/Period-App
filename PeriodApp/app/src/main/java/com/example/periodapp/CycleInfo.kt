package com.example.periodapp

import java.time.LocalDate

data class CycleInfo(
    val phase: CyclePhase,
    val dayInCycle: Int,
    val nextPeriodDate: LocalDate,
    val ovulationDate: LocalDate,
    val fertilityWindow: Pair<LocalDate, LocalDate>
)
