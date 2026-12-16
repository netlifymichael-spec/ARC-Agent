package com.arcagent.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF0B1020)
private val Panel = Color(0xFF141C30)
private val Panel2 = Color(0xFF1B2740)
private val Cyan = Color(0xFF63D9E8)
private val Muted = Color(0xFF9AA9C2)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { ArcAgentApp() }
    }
}

@Composable
fun ArcAgentApp() {
    var selectedTab by remember { mutableStateOf("Home") }
    var prompt by remember { mutableStateOf("") }
    var notice by remember { mutableStateOf("Your agent workspace is ready to configure.") }

    MaterialTheme(colorScheme = darkColorScheme(
        background = Ink, surface = Panel, primary = Cyan,
        onBackground = Color.White, onSurface = Color.White
    )) {
        Scaffold(containerColor = Ink, bottomBar = {
            NavigationBar(containerColor = Color(0xFF10182A), contentColor = Muted) {
                listOf("Home" to Icons.Rounded.Home, "Skills" to Icons.Rounded.GridView,
                    "Activity" to Icons.Rounded.Timeline, "Settings" to Icons.Rounded.Settings).forEach { (name, icon) ->
                    NavigationBarItem(selected = selectedTab == name, onClick = { selectedTab = name },
                        icon = { Icon(icon, contentDescription = name) },
                        label = { Text(name, fontSize = 10.sp) },
                        colors = NavigationBarItemDefaults.colors(selectedIconColor = Cyan,
                            selectedTextColor = Cyan, indicatorColor = Panel2,
                            unselectedIconColor = Muted, unselectedTextColor = Muted))
                }
            }
        }) { padding ->
            LazyColumn(
                modifier = Modifier.fillMaxSize().background(Ink).padding(padding),
                contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 22.dp, bottom = 24.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                item { Header() }
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(if (selectedTab == "Home") "Good afternoon." else selectedTab,
                            color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.Bold)
                        Text("What should we work on?", color = Muted, fontSize = 14.sp)
                    }
                }
                item {
                    Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Panel),
                        modifier = Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(18.dp), horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(14.dp)) {
                            Box(Modifier.size(104.dp).clip(CircleShape).background(
                                Brush.radialGradient(listOf(Color(0xFF28566A), Color(0xFF16243B), Panel))),
                                contentAlignment = Alignment.Center) {
                                Box(Modifier.size(72.dp).clip(CircleShape).border(1.dp, Cyan.copy(alpha=.7f), CircleShape), contentAlignment = Alignment.Center) {
                                    Icon(Icons.Rounded.GraphicEq, null, tint = Cyan, modifier = Modifier.size(36.dp))
                                }
                            }
                            Text("ARC is standing by", color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 17.sp)
                            Text("Voice, vision and actions will connect here.", color = Muted, fontSize = 12.sp)
                            OutlinedTextField(value = prompt, onValueChange = { prompt = it },
                                modifier = Modifier.fillMaxWidth(), placeholder = { Text("Tell ARC what to do…", color = Muted) },
                                leadingIcon = { Icon(Icons.Rounded.AutoAwesome, null, tint = Cyan) },
                                trailingIcon = { IconButton(onClick = { notice = if (prompt.isBlank()) "Type a task first." else "Prototype only: task received — ${prompt.take(48)}"; prompt = "" }) { Icon(Icons.Rounded.ArrowUpward, "Submit", tint = Cyan) } },
                                shape = RoundedCornerShape(16.dp), colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = Cyan, unfocusedBorderColor = Color(0xFF33415B),
                                    focusedTextColor = Color.White, unfocusedTextColor = Color.White,
                                    cursorColor = Cyan))
                            Text(notice, color = Muted, fontSize = 11.sp)
                        }
                    }
                }
                item { SectionTitle("QUICK ACCESS", "Your tools") }
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            QuickTile("Camera vision", "Live camera + OCR", Icons.Rounded.PhotoCamera, Modifier.weight(1f)) { notice = "Camera vision is planned; permission and CameraX integration are not connected yet." }
                            QuickTile("Files", "Read and organize", Icons.Rounded.FolderOpen, Modifier.weight(1f)) { notice = "File access will use Android's Storage Access Framework." }
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            QuickTile("Web research", "Search and summarize", Icons.Rounded.Language, Modifier.weight(1f)) { notice = "Web research engine is not connected in this prototype." }
                            QuickTile("Device tools", "Android actions", Icons.Rounded.PhoneAndroid, Modifier.weight(1f)) { notice = "Device actions will be permission-gated and verified." }
                        }
                    }
                }
                item { SectionTitle("AGENT STATUS", "Foundation build") }
                item {
                    Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(18.dp)) {
                        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            StatusLine("Interface", "Ready", true)
                            StatusLine("AI model", "Not connected", false)
                            StatusLine("Voice input / output", "Not connected", false)
                            StatusLine("Camera and OCR", "Not connected", false)
                            StatusLine("Background task runner", "Not connected", false)
                        }
                    }
                }
                item { Text("ARC AGENT  •  BUILD 0.1.0  •  PRIVATE PROJECT", color = Color(0xFF65738B), fontSize = 9.sp, letterSpacing = 1.1.sp) }
            }
        }
    }
}

@Composable private fun Header() {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(42.dp).clip(RoundedCornerShape(14.dp)).background(Brush.linearGradient(listOf(Cyan, Color(0xFF426DAD)))), contentAlignment = Alignment.Center) {
            Text("A", color = Ink, fontSize = 23.sp, fontWeight = FontWeight.Black)
        }
        Spacer(Modifier.width(11.dp))
        Column {
            Text("ARC AGENT", color = Color.White, fontWeight = FontWeight.Bold, letterSpacing = 2.sp, fontSize = 14.sp)
            Text("PERSONAL AI SYSTEM", color = Muted, fontSize = 9.sp, letterSpacing = 1.5.sp)
        }
        Spacer(Modifier.weight(1f))
        Surface(color = Color(0xFF18313A), shape = CircleShape) {
            Row(Modifier.padding(horizontal = 10.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(6.dp).clip(CircleShape).background(Cyan))
                Spacer(Modifier.width(6.dp)); Text("LOCAL UI", color = Cyan, fontSize = 9.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable private fun SectionTitle(kicker: String, title: String) {
    Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
        Text(kicker, color = Cyan, fontSize = 9.sp, letterSpacing = 1.6.sp, fontWeight = FontWeight.Bold)
        Text(title, color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
    }
}

@Composable private fun QuickTile(title: String, subtitle: String, icon: ImageVector, modifier: Modifier, onClick: () -> Unit) {
    Card(modifier = modifier.clickable(onClick = onClick), colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(18.dp)) {
        Column(Modifier.fillMaxWidth().padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Icon(icon, null, tint = Cyan, modifier = Modifier.size(23.dp))
            Text(title, color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
            Text(subtitle, color = Muted, fontSize = 10.sp)
        }
    }
}

@Composable private fun StatusLine(label: String, value: String, ready: Boolean) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(7.dp).clip(CircleShape).background(if (ready) Cyan else Color(0xFF69758A)))
        Spacer(Modifier.width(10.dp))
        Text(label, color = Color(0xFFD8E0EF), fontSize = 12.sp, modifier = Modifier.weight(1f))
        Text(value, color = if (ready) Cyan else Muted, fontSize = 11.sp)
    }
}
