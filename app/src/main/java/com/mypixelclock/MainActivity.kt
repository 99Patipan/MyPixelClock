package com.mypixelclock

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { ClockApp() }
    }
}

@Composable
private fun ClockApp() {
    var dark by remember { mutableStateOf(true) }
    var showDate by remember { mutableStateOf(true) }
    var use24 by remember { mutableStateOf(true) }
    var fontSize by remember { mutableFloatStateOf(42f) }
    val bg = if (dark) Color(0xFF17191D) else Color(0xFFF2F3F5)
    val fg = if (dark) Color(0xFFF7F7F7) else Color(0xFF17191D)
    MaterialTheme(colorScheme = if (dark) darkColorScheme() else lightColorScheme()) {
        Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
            Column(
                Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(22.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                    Column {
                        Text("MY PIXEL CLOCK", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                        Text("Minimal Studio", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.SemiBold)
                    }
                    TextButton(onClick = { dark = !dark }) { Text(if (dark) "DARK" else "LIGHT") }
                }
                Text("WIDGET PREVIEW", style = MaterialTheme.typography.labelMedium)
                Column(
                    Modifier.fillMaxWidth().background(bg, RoundedCornerShape(22.dp)).padding(22.dp),
                    verticalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    Text(if (use24) "20:48" else "8:48", color = fg, fontSize = fontSize.sp, fontWeight = FontWeight.Light, letterSpacing = (-2).sp)
                    if (showDate) Text("MONDAY, DECEMBER 29", color = fg.copy(alpha = .68f), fontSize = 11.sp, letterSpacing = 1.2.sp)
                    Text("24-HOUR · MINIMAL 01", color = fg.copy(alpha = .42f), fontSize = 9.sp, letterSpacing = 1.sp)
                }
                Text("CUSTOMIZE", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Dark / Light theme")
                    Switch(checked = dark, onCheckedChange = { dark = it })
                }
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Show date")
                    Switch(checked = showDate, onCheckedChange = { showDate = it })
                }
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("24-hour format")
                    Switch(checked = use24, onCheckedChange = { use24 = it })
                }
                Text("Clock size · ${fontSize.toInt()} sp")
                Slider(value = fontSize, onValueChange = { fontSize = it }, valueRange = 24f..72f)
                Button(onClick = { /* Settings screen preview only in starter build */ }, modifier = Modifier.fillMaxWidth()) {
                    Text("Apply settings (starter preview)")
                }
                Text("เพิ่มวิดเจ็ต: กดค้างบนหน้า Home Screen → Widgets → My Pixel Clock", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}
