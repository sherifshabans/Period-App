package com.example.periodapp

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.time.format.DateTimeFormatter
import java.util.Locale

@Composable
fun CurrentPhaseCard(cycleInfo: CycleInfo) {
    val (phaseText, phaseColor, phaseIcon) = when (cycleInfo.phase) {
        CyclePhase.MENSTRUATION -> Triple("الحيض", Color(0xFFE57373), Icons.Default.Warning)
        CyclePhase.FOLLICULAR -> Triple("المرحلة الجريبية", Color(0xFFBA68C8), Icons.Default.Favorite)
        CyclePhase.OVULATION -> Triple("التبويض", Color(0xFF66BB6A), Icons.Default.Star)
        CyclePhase.LUTEAL -> Triple("مرحلة الجسم الأصفر", Color(0xFFFFB74D), Icons.Default.WbSunny)
        CyclePhase.PREMENSTRUAL -> Triple("ما قبل الحيض", Color(0xFFFF8A65), Icons.Default.Notifications)
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(phaseColor.copy(alpha = 0.1f))
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = phaseIcon,
                contentDescription = null,
                modifier = Modifier.size(48.dp),
                tint = phaseColor
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text("المرحلة الحالية", fontSize = 14.sp, color = Color.Gray)
                Text(
                    phaseText,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = phaseColor
                )
                Text(
                    "اليوم ${cycleInfo.dayInCycle} من الدورة",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }
        }
    }
}



@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun ImportantDatesSection(viewModel: PeriodTrackerViewModel) {
    val nextPeriod = viewModel.getNextPeriodDate()
    val ovulation = viewModel.getOvulationDate()
    val dateFormatter = DateTimeFormatter.ofPattern("dd MMMM", Locale("ar"))

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Next Period Card
        Card(
            modifier = Modifier
                .weight(1f)
                .shadow(12.dp, RoundedCornerShape(24.dp)),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.linearGradient(
                            colors = listOf(Color(0xFFEF5350), Color(0xFFEC407A))
                        )
                    )
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.Start
                ) {
                    Icon(
                        imageVector = Icons.Default.CalendarMonth,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(32.dp)
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "الدورة القادمة",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White.copy(alpha = 0.9f)
                    )

                    nextPeriod?.let {
                        Text(
                            text = it.format(dateFormatter),
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Card(
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = Color.White.copy(alpha = 0.25f)
                            )
                        ) {
                            Text(
                                text = "متبقي ${viewModel.getDaysUntil(it)} يوم",
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color.White
                            )
                        }
                    }
                }
            }
        }

        // Ovulation Card
        Card(
            modifier = Modifier
                .weight(1f)
                .shadow(12.dp, RoundedCornerShape(24.dp)),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.linearGradient(
                            colors = listOf(Color(0xFF66BB6A), Color(0xFF26A69A))
                        )
                    )
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.Start
                ) {
                    Icon(
                        imageVector = Icons.Default.Favorite,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(32.dp)
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "موعد التبويض",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White.copy(alpha = 0.9f)
                    )

                    ovulation?.let {
                        Text(
                            text = it.format(dateFormatter),
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Card(
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = Color.White.copy(alpha = 0.25f)
                            )
                        ) {
                            Text(
                                text = "أيام الخصوبة ✨",
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color.White
                            )
                        }
                    }
                }
            }
        }
    }
}