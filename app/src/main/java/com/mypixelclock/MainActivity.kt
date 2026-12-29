package com.mypixelclock

import android.os.Bundle
import android.text.format.DateFormat
import android.widget.Toast
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.platform.LocalContext
import com.mypixelclock.widget.ClockWidgetProvider
import java.util.Date
import kotlinx.coroutines.delay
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
        val saved = ClockSettings.load(this)
        setContent {
            ClockApp(saved) { dark ->
                val style = if (dark) SystemBarStyle.dark(android.graphics.Color.TRANSPARENT)
                else SystemBarStyle.light(android.graphics.Color.TRANSPARENT, android.graphics.Color.TRANSPARENT)
                enableEdgeToEdge(statusBarStyle = style, navigationBarStyle = style)
            }
        }
    }
}

@Composable
private fun ClockApp(saved: ClockSettings, onTheme: (Boolean) -> Unit) {
    var dark by rememberSaveable { mutableStateOf(saved.dark) }
    var showDate by rememberSaveable { mutableStateOf(saved.showDate) }
    var use24 by rememberSaveable { mutableStateOf(saved.use24) }
    var fontSize by rememberSaveable { mutableFloatStateOf(saved.fontSize) }
    val context = LocalContext.current
    val settings = ClockSettings(dark, showDate, use24, fontSize)
    var now by remember { mutableStateOf(Date()) }
    LaunchedEffect(Unit) {
        while (true) {
            now = Date()
            delay(1000)
        }
    }
    LaunchedEffect(dark) { onTheme(dark) }
    val bg = if (dark) Color(0xFF17191D) else Color(0xFFF2F3F5)
    val fg = if (dark) Color(0xFFF7F7F7) else Color(0xFF17191D)
    MaterialTheme(colorScheme = if (dark) darkColorScheme() else lightColorScheme()) {
        Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
            Column(
                Modifier.fillMaxSize().safeDrawingPadding().verticalScroll(rememberScrollState()).padding(22.dp),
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
                    Text(DateFormat.format(settings.timePattern, now).toString(), color = fg, fontSize = fontSize.sp, fontWeight = FontWeight.Light, letterSpacing = (-2).sp)
                    if (showDate) Text(DateFormat.format("EEEE, MMMM d", now).toString().uppercase(), color = fg.copy(alpha = .68f), fontSize = 11.sp, letterSpacing = 1.2.sp)
                    Text(if (use24) "24-HOUR · MINIMAL 01" else "12-HOUR · MINIMAL 01", color = fg.copy(alpha = .42f), fontSize = 9.sp, letterSpacing = 1.sp)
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
                Button(onClick = {
                    settings.save(context)
                    ClockWidgetProvider.updateAll(context)
                    Toast.makeText(context, "บันทึกแล้ว", Toast.LENGTH_SHORT).show()
                }, modifier = Modifier.fillMaxWidth()) {
                    Text("Apply to widget")
                }
                Text("เพิ่มวิดเจ็ต: กดค้างบนหน้า Home Screen → Widgets → My Pixel Clock", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}
