package com.example.periodapp


import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

// Main Screen
@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PeriodTrackerApp() {
    val context = LocalContext.current
    val viewModel: PeriodTrackerViewModel = remember { PeriodTrackerViewModel(context) }
    val phaseInfo = viewModel.getPhaseInfo()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFFCE4EC),
                        Color(0xFFF3E5F5),
                        Color(0xFFE3F2FD)
                    )
                )
            )
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // Header
            item {
                HeaderSection()
            }

            // Current Phase Hero Card
            item {
                phaseInfo?.let { phase ->
                    CurrentPhaseHeroCard(phase, viewModel.getDayInCycle(), viewModel.cycleLength)
                }
            }

            // Data Input Card
            item {
                DataInputCard(viewModel)
            }

            // Important Dates
            item {
                viewModel.lastPeriodDate?.let {
                    ImportantDatesSection(viewModel)
                }
            }

            // Health Tips
            item {
                HealthTipsCard()
            }

            // Bottom Spacing
            item {
                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }
}
