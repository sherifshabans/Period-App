package com.example.periodapp

import android.app.DatePickerDialog
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Calendar
import java.util.Locale

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun DataInputCard(viewModel: PeriodTrackerViewModel) {
    val context = LocalContext.current
    val dateFormatter = DateTimeFormatter.ofPattern("dd MMMM yyyy", Locale("ar"))

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(12.dp, RoundedCornerShape(24.dp)),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "بياناتك الشخصية",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF212121)
                )

                Button(
                    onClick = {
                        if (viewModel.isEditing) {
                            viewModel.saveData()
                        } else {
                            viewModel.isEditing = true
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (viewModel.isEditing)
                            Color(0xFF4CAF50)
                        else
                            Color(0xFFE91E63)
                    ),
                    shape = RoundedCornerShape(12.dp),
                    elevation = ButtonDefaults.buttonElevation(4.dp)
                ) {
                    Icon(
                        imageVector = if (viewModel.isEditing) Icons.Default.Check else Icons.Default.Edit,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(if (viewModel.isEditing) "حفظ" else "تعديل")
                }
            }

            // Date Selection
            Column {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text("📅", fontSize = 20.sp)
                    Text(
                        text = "تاريخ أول يوم من آخر دورة",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFF424242)
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                if (viewModel.isEditing) {
                    Button(
                        onClick = {
                            val calendar = Calendar.getInstance()
                            viewModel.lastPeriodDate?.let {
                                calendar.set(it.year, it.monthValue - 1, it.dayOfMonth)
                            }

                            DatePickerDialog(
                                context,
                                { _, year, month, day ->
                                    val selectedDate = LocalDate.of(year, month + 1, day)
                                    viewModel.lastPeriodDate = selectedDate
                                },
                                calendar.get(Calendar.YEAR),
                                calendar.get(Calendar.MONTH),
                                calendar.get(Calendar.DAY_OF_MONTH)
                            ).show()
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFF3E5F5)
                        ),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Icon(
                            Icons.Default.CalendarToday,
                            contentDescription = null,
                            tint = Color(0xFF9C27B0)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = viewModel.lastPeriodDate?.format(dateFormatter)
                                ?: "اضغطي لاختيار التاريخ",
                            color = Color(0xFF9C27B0),
                            fontSize = 16.sp
                        )
                    }
                } else {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFFF3E5F5)
                        )
                    ) {
                        Text(
                            text = viewModel.lastPeriodDate?.format(dateFormatter)
                                ?: "لم يتم تحديد التاريخ",
                            modifier = Modifier.padding(16.dp),
                            fontSize = 18.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFF9C27B0)
                        )
                    }
                }
            }

            // Cycle Length Slider
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text("⏱️", fontSize = 20.sp)
                        Text(
                            text = "طول الدورة الشهرية",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFF424242)
                        )
                    }
                    Text(
                        text = "${viewModel.cycleLength} يوم",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF9C27B0)
                    )
                }

                Slider(
                    value = viewModel.cycleLength.toFloat(),
                    onValueChange = { viewModel.cycleLength = it.toInt() },
                    valueRange = 21f..35f,
                    steps = 13,
                    enabled = viewModel.isEditing,
                    colors = SliderDefaults.colors(
                        thumbColor = Color(0xFF9C27B0),
                        activeTrackColor = Color(0xFF9C27B0),
                        disabledThumbColor = Color(0xFF9C27B0).copy(alpha = 0.5f),
                        disabledActiveTrackColor = Color(0xFF9C27B0).copy(alpha = 0.3f)
                    )
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("21 يوم", fontSize = 11.sp, color = Color.Gray)
                    Text("35 يوم", fontSize = 11.sp, color = Color.Gray)
                }
            }

            // Period Length Slider
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text("💧", fontSize = 20.sp)
                        Text(
                            text = "مدة الحيض",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFF424242)
                        )
                    }
                    Text(
                        text = "${viewModel.periodLength} يوم",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFE91E63)
                    )
                }

                Slider(
                    value = viewModel.periodLength.toFloat(),
                    onValueChange = { viewModel.periodLength = it.toInt() },
                    valueRange = 3f..7f,
                    steps = 3,
                    enabled = viewModel.isEditing,
                    colors = SliderDefaults.colors(
                        thumbColor = Color(0xFFE91E63),
                        activeTrackColor = Color(0xFFE91E63),
                        disabledThumbColor = Color(0xFFE91E63).copy(alpha = 0.5f),
                        disabledActiveTrackColor = Color(0xFFE91E63).copy(alpha = 0.3f)
                    )
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("3 أيام", fontSize = 11.sp, color = Color.Gray)
                    Text("7 أيام", fontSize = 11.sp, color = Color.Gray)
                }
            }
        }
    }
}