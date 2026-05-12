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
import ru.vladik.mobikiui.ui.components.GlassCard
import ru.vladik.mobikiui.ui.theme.AstrollColors

@Composable
fun MapScreen() {
  Column(modifier = Modifier.fillMaxSize()) {
    GlassCard(modifier = Modifier.padding(16.dp)) {
      Text(
        text = "Карта (заглушка)",
        color = AstrollColors.textPrimary,
        fontWeight = FontWeight.ExtraBold,
        fontSize = 14.sp,
        style = MaterialTheme.typography.titleMedium
      )
      Text(
        text = "В практической UI карта может быть статичным экраном без интеграции сервисов.",
        color = AstrollColors.textDimmed,
        fontSize = 12.sp
      )
    }
  }
}

