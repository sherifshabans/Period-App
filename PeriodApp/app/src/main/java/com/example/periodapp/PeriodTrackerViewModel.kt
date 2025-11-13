package com.example.periodapp

import android.content.Context
import android.os.Build
import android.provider.Settings.Global.putInt
import android.provider.Settings.Global.putString
import androidx.annotation.RequiresApi
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.NightsStay
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import java.time.LocalDate
import java.time.temporal.ChronoUnit
@RequiresApi(Build.VERSION_CODES.O)
class PeriodTrackerViewModel(context: Context) : ViewModel() {
    private val prefs = context.getSharedPreferences("PeriodTrackerPrefs", Context.MODE_PRIVATE)

    var lastPeriodDate by mutableStateOf<LocalDate?>(loadLastPeriodDate())
    var cycleLength by mutableStateOf(loadCycleLength())
    var periodLength by mutableStateOf(loadPeriodLength())
    var isEditing by mutableStateOf(false)

    @RequiresApi(Build.VERSION_CODES.O)
    private fun loadLastPeriodDate(): LocalDate? {
        val dateString = prefs.getString("lastPeriodDate", null)
        return dateString?.let { LocalDate.parse(it) }
    }

    private fun loadCycleLength(): Int {
        return prefs.getInt("cycleLength", 28)
    }

    private fun loadPeriodLength(): Int {
        return prefs.getInt("periodLength", 5)
    }

    fun saveData(newDate: LocalDate? = null) {
        prefs.edit().apply {
            newDate?.let {
                lastPeriodDate = it
                putString("lastPeriodDate", it.toString())
            }
            putInt("cycleLength", cycleLength)
            putInt("periodLength", periodLength)
            apply()
        }
        isEditing = false
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun getPhaseInfo(): PhaseInfo? {
        val lastDate = lastPeriodDate ?: return null
        val today = LocalDate.now()
        val daysSince = ChronoUnit.DAYS.between(lastDate, today).toInt()
        val dayInCycle = (daysSince % cycleLength) + 1

        return when {
            dayInCycle <= periodLength -> PhaseInfo(
                phase = CyclePhase.MENSTRUATION,
                arabicName = "الحيض",
                englishName = "Menstruation",
                emoji = "🌺",
                description = "فترة الحيض - اهتمي بنفسك وخذي قسط من الراحة",
                colors = listOf(Color(0xFFEF5350), Color(0xFFEC407A)),
                icon = Icons.Default.WaterDrop
            )
            dayInCycle <= periodLength + 4 -> PhaseInfo(
                phase = CyclePhase.FOLLICULAR,
                arabicName = "المرحلة الجريبية",
                englishName = "Follicular Phase",
                emoji = "🌸",
                description = "طاقتك في ازدياد - وقت مناسب للنشاطات",
                colors = listOf(Color(0xFFEC407A), Color(0xFFAB47BC)),
                icon = Icons.Default.AutoAwesome
            )
            dayInCycle in 12..16 -> PhaseInfo(
                phase = CyclePhase.OVULATION,
                arabicName = "التبويض",
                englishName = "Ovulation",
                emoji = "✨",
                description = "فترة الخصوبة العالية - ذروة طاقتك",
                colors = listOf(Color(0xFF66BB6A), Color(0xFF26A69A)),
                icon = Icons.AutoMirrored.Filled.TrendingUp
            )
            dayInCycle in 17 until cycleLength - 5 -> PhaseInfo(
                phase = CyclePhase.LUTEAL,
                arabicName = "مرحلة الجسم الأصفر",
                englishName = "Luteal Phase",
                emoji = "🌼",
                description = "طاقتك مستقرة - حافظي على روتينك",
                colors = listOf(Color(0xFFFFCA28), Color(0xFFFF9800)),
                icon = Icons.Default.WbSunny
            )
            else -> PhaseInfo(
                phase = CyclePhase.PREMENSTRUAL,
                arabicName = "ما قبل الحيض",
                englishName = "Premenstrual",
                emoji = "🌙",
                description = "قد تشعرين ببعض التقلبات - كوني لطيفة مع نفسك",
                colors = listOf(Color(0xFFFF9800), Color(0xFFEF5350)),
                icon = Icons.Default.NightsStay
            )
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun getDayInCycle(): Int {
        val lastDate = lastPeriodDate ?: return 0
        val today = LocalDate.now()
        val daysSince = ChronoUnit.DAYS.between(lastDate, today).toInt()
        return (daysSince % cycleLength) + 1
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun getNextPeriodDate(): LocalDate? {
        return lastPeriodDate?.plusDays(cycleLength.toLong())
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun getOvulationDate(): LocalDate? {
        return lastPeriodDate?.plusDays(14)
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun getDaysUntil(targetDate: LocalDate?): Int {
        targetDate ?: return 0
        return ChronoUnit.DAYS.between(LocalDate.now(), targetDate).toInt()
    }
}
