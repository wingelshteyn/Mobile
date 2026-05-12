package ru.vladik.mobikiui.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.vladik.mobikiui.data.StaticData
import ru.vladik.mobikiui.ui.components.GlassCard
import ru.vladik.mobikiui.ui.theme.AstrollColors

@Composable
fun WeatherScreen() {
  val w = StaticData.weather
  Column(modifier = Modifier.fillMaxSize()) {
    GlassCard(modifier = Modifier.padding(16.dp)) {
      Text(
        text = w.city,
        color = AstrollColors.textPrimary,
        fontWeight = FontWeight.ExtraBold,
        fontSize = 16.sp,
        style = MaterialTheme.typography.titleLarge
      )
      Text(text = w.condition, color = AstrollColors.textDimmed, fontSize = 12.sp)
      Text(
        modifier = Modifier.padding(top = 12.dp),
        text = "${w.tempC}°C  (ощущается как ${w.feelsLikeC}°C)",
        color = AstrollColors.accentSelected,
        fontSize = 14.sp,
        fontWeight = FontWeight.Bold
      )
      Text(
        modifier = Modifier.padding(top = 8.dp),
        text = "Ветер: ${w.wind} • Влажность: ${w.humidity}",
        color = AstrollColors.textDimmed,
        fontSize = 12.sp
      )
    }
  }
}

