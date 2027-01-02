package com.aithergroup.aither.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Bg = Color(0xFF090910)
private val Panel = Color(0xFF151522)
private val Muted = Color(0xFF9996AA)
private val Purple = Color(0xFFAD91FF)
private val Blue = Color(0xFF70C9F5)
private enum class Tab { HOME, VOICE, PROFILE }

@Composable
fun AitherApp() {
    var tab by remember { mutableStateOf(Tab.HOME) }
    var prompt by remember { mutableStateOf("") }
    var previewMessage by remember { mutableStateOf<String?>(null) }
    Scaffold(
        containerColor = Bg,
        bottomBar = {
            NavigationBar(containerColor = Color(0xFF101019), tonalElevation = 0.dp) {
                NavigationBarItem(tab == Tab.HOME, { tab = Tab.HOME; previewMessage = null }, { Icon(Icons.Outlined.Home, "Home") }, label = { Text("Home") }, colors = navColors())
                NavigationBarItem(tab == Tab.VOICE, { tab = Tab.VOICE; previewMessage = null }, { Icon(Icons.Outlined.GraphicEq, "Voice") }, label = { Text("Voice") }, colors = navColors())
                NavigationBarItem(tab == Tab.PROFILE, { tab = Tab.PROFILE; previewMessage = null }, { Icon(Icons.Outlined.PersonOutline, "Profile") }, label = { Text("Profile") }, colors = navColors())
            }
        }
    ) { inset ->
        Box(Modifier.fillMaxSize().padding(inset)) {
            when (tab) {
                Tab.HOME -> if (previewMessage == null) HomeContent(prompt, { prompt = it }, { if (prompt.isNotBlank()) previewMessage = prompt }, { tab = Tab.VOICE }) else MessagePreview(previewMessage!!, { previewMessage = null })
                Tab.VOICE -> VoicePreview()
                Tab.PROFILE -> ProfileContent()
            }
        }
    }
}

@Composable private fun navColors() = NavigationBarItemDefaults.colors(selectedIconColor = Purple, selectedTextColor = Purple, indicatorColor = Color(0xFF29213E), unselectedIconColor = Muted, unselectedTextColor = Muted)

@Composable private fun HomeContent(prompt: String, onPrompt: (String) -> Unit, onSend: () -> Unit, onVoice: () -> Unit) {
    Column(Modifier.fillMaxSize().background(Bg).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp, vertical = 18.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(44.dp).clip(RoundedCornerShape(15.dp)).background(Brush.linearGradient(listOf(Color(0xFF493477), Color(0xFF182D4C)))), contentAlignment = Alignment.Center) { Icon(Icons.Outlined.AutoAwesome, null, tint = Color.White) }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) { Text("AITHER", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 20.sp, letterSpacing = 1.4.sp); Text("YOUR AI WORKSPACE", color = Muted, fontSize = 9.sp, letterSpacing = 1.7.sp) }
            Surface(color = Color(0xFF1D1A2C), shape = CircleShape) { Text("GUEST", Modifier.padding(horizontal = 12.dp, vertical = 8.dp), color = Purple, fontSize = 10.sp, fontWeight = FontWeight.Bold) }
        }
        Spacer(Modifier.height(42.dp))
        Text("YOUR IDEAS,", color = Muted, fontSize = 11.sp, letterSpacing = 2.2.sp, fontWeight = FontWeight.SemiBold)
        Text("WITHOUT LIMITS.", color = Color.White, fontSize = 28.sp, lineHeight = 34.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(10.dp))
        Text("Think, create and explore with your AI workspace.", color = Muted, fontSize = 14.sp, lineHeight = 21.sp)
        Spacer(Modifier.height(25.dp))
        Surface(color = Panel, shape = RoundedCornerShape(22.dp), modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(17.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(36.dp).clip(RoundedCornerShape(12.dp)).background(Color(0xFF30244D)), contentAlignment = Alignment.Center) { Icon(Icons.Outlined.AutoAwesome, null, tint = Purple) }
                    Spacer(Modifier.width(10.dp)); Column(Modifier.weight(1f)) { Text("NEXORA ONE", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp); Text("GENERAL AI MODEL", color = Muted, fontSize = 9.sp, letterSpacing = 1.3.sp) }
                    Surface(color = Color(0xFF25213A), shape = CircleShape) { Text("FREE", Modifier.padding(horizontal = 10.dp, vertical = 5.dp), color = Purple, fontSize = 9.sp, fontWeight = FontWeight.Bold) }
                }
                Spacer(Modifier.height(13.dp)); Text("Your everyday AI workspace for ideas, writing and problem-solving.", color = Muted, fontSize = 12.sp, lineHeight = 18.sp)
                Spacer(Modifier.height(10.dp)); Text("Live model connection · Coming in a future update", color = Color(0xFFBBA9E9), fontSize = 10.sp)
            }
        }
        Spacer(Modifier.height(25.dp)); Text("START SOMETHING", color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 13.sp, letterSpacing = 1.1.sp); Spacer(Modifier.height(12.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            QuickCard(Modifier.weight(1f), Icons.Outlined.EditNote, "Write", "Draft ideas")
            QuickCard(Modifier.weight(1f), Icons.Outlined.Code, "Code", "Build projects")
            QuickCard(Modifier.weight(1f), Icons.Outlined.Lightbulb, "Learn", "Explore topics")
        }
        Spacer(Modifier.height(25.dp)); Text("WHAT'S ON YOUR MIND?", color = Muted, fontSize = 10.sp, fontWeight = FontWeight.SemiBold, letterSpacing = 1.4.sp); Spacer(Modifier.height(9.dp))
        Surface(color = Panel, shape = RoundedCornerShape(20.dp), modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(12.dp)) {
                TextField(value = prompt, onValueChange = onPrompt, modifier = Modifier.fillMaxWidth().heightIn(min = 82.dp), placeholder = { Text("Ask AITHER anything...", color = Muted, fontSize = 13.sp) }, colors = TextFieldDefaults.colors(focusedContainerColor = Color.Transparent, unfocusedContainerColor = Color.Transparent, focusedTextColor = Color.White, unfocusedTextColor = Color.White, focusedIndicatorColor = Color.Transparent, unfocusedIndicatorColor = Color.Transparent, cursorColor = Purple))
                Row(verticalAlignment = Alignment.CenterVertically) { TextButton(onClick = onVoice) { Icon(Icons.Outlined.GraphicEq, null, tint = Blue); Spacer(Modifier.width(5.dp)); Text("Voice mode", color = Blue, fontSize = 11.sp) }; Spacer(Modifier.weight(1f)); IconButton(onClick = onSend, enabled = prompt.isNotBlank()) { Surface(shape = CircleShape, color = if (prompt.isNotBlank()) Purple else Color(0xFF393544)) { Icon(Icons.Outlined.ArrowUpward, "Preview message", tint = Color.White, modifier = Modifier.padding(10.dp).size(18.dp)) } } }
            }
        }
        Spacer(Modifier.height(14.dp)); Text("Guest access · Explore without an account", color = Muted, fontSize = 10.sp, modifier = Modifier.align(Alignment.CenterHorizontally)); Spacer(Modifier.height(12.dp))
    }
}

@Composable private fun QuickCard(modifier: Modifier, icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, subtitle: String) {
    Surface(modifier, color = Panel, shape = RoundedCornerShape(17.dp)) { Column(Modifier.padding(12.dp)) { Icon(icon, null, tint = Purple, modifier = Modifier.size(21.dp)); Spacer(Modifier.height(12.dp)); Text(title, color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 12.sp); Text(subtitle, color = Muted, fontSize = 9.sp) } }
}

@Composable private fun MessagePreview(message: String, onBack: () -> Unit) {
    Column(Modifier.fillMaxSize().background(Bg).padding(20.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) { IconButton(onClick = onBack) { Icon(Icons.Outlined.ArrowBack, "Back", tint = Color.White) }; Column { Text("New conversation", color = Color.White, fontWeight = FontWeight.SemiBold); Text("NEXORA ONE · PREVIEW", color = Purple, fontSize = 9.sp) } }
        Spacer(Modifier.height(28.dp)); Surface(color = Panel, shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) { Text(message, Modifier.padding(16.dp), color = Color.White, fontSize = 14.sp) }
        Spacer(Modifier.height(20.dp)); Surface(color = Color(0xFF211B32), shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) { Column(Modifier.padding(16.dp)) { Text("AITHER PREVIEW", color = Purple, fontWeight = FontWeight.Bold, fontSize = 10.sp); Spacer(Modifier.height(7.dp)); Text("Your message is ready. Live AI responses will be enabled when the AITHER backend is connected.", color = Color(0xFFE0DCEC), fontSize = 13.sp, lineHeight = 20.sp) } }
    }
}

@Composable private fun VoicePreview() {
    var muted by remember { mutableStateOf(false) }; var active by remember { mutableStateOf(true) }
    Column(Modifier.fillMaxSize().background(Bg).padding(horizontal = 24.dp, vertical = 22.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) { Column(Modifier.weight(1f)) { Text("AITHER", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.4.sp); Text("VOICE EXPERIENCE", color = Muted, fontSize = 9.sp, letterSpacing = 1.6.sp) }; Text(if (active) "● PREVIEW" else "○ ENDED", color = if (active) Color(0xFF70D6A0) else Muted, fontSize = 10.sp) }
        Spacer(Modifier.weight(1f))
        Box(Modifier.size(220.dp).clip(CircleShape).background(Brush.radialGradient(listOf(Color(0xFF7651C9), Color(0xFF286EAA), Color(0xFF11111D)))), contentAlignment = Alignment.Center) { Box(Modifier.size(132.dp).clip(CircleShape).background(Brush.radialGradient(listOf(Color(0xFFBBA4FF), Color(0xFF51458D)))), contentAlignment = Alignment.Center) { Icon(Icons.Outlined.GraphicEq, null, tint = Color.White, modifier = Modifier.size(46.dp)) } }
        Spacer(Modifier.height(34.dp)); Text(if (active) "Ready when you are" else "Session ended", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.SemiBold); Spacer(Modifier.height(8.dp)); Text("NEXORA ONE", color = Purple, fontSize = 10.sp, letterSpacing = 1.4.sp)
        Spacer(Modifier.weight(1f)); Text("VOICE PREVIEW", color = Purple, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.6.sp); Spacer(Modifier.height(7.dp)); Text("Microphone, speech recognition and AI audio are not connected yet.", color = Muted, fontSize = 11.sp, lineHeight = 17.sp)
        Spacer(Modifier.height(20.dp)); Row(horizontalArrangement = Arrangement.spacedBy(22.dp), verticalAlignment = Alignment.CenterVertically) {
            FilledTonalIconButton(onClick = { muted = !muted }, enabled = active, modifier = Modifier.size(58.dp)) { Icon(if (muted) Icons.Outlined.MicOff else Icons.Outlined.Mic, "Toggle microphone preview") }
            FilledIconButton(onClick = { active = !active; muted = false }, modifier = Modifier.size(66.dp), colors = IconButtonDefaults.filledIconButtonColors(containerColor = Color(0xFFB75C79))) { Icon(if (active) Icons.Outlined.CallEnd else Icons.Outlined.Refresh, "End or restart preview", tint = Color.White) }
        }; Spacer(Modifier.height(22.dp))
    }
}

@Composable private fun ProfileContent() {
    Column(Modifier.fillMaxSize().background(Bg).padding(22.dp)) {
        Text("Your space", color = Color.White, fontSize = 26.sp, fontWeight = FontWeight.Bold); Spacer(Modifier.height(7.dp)); Text("Explore AITHER as a guest. Sign-in and account sync will arrive in a future release.", color = Muted, fontSize = 13.sp, lineHeight = 20.sp); Spacer(Modifier.height(25.dp))
        Surface(color = Panel, shape = RoundedCornerShape(20.dp), modifier = Modifier.fillMaxWidth()) { Row(Modifier.padding(17.dp), verticalAlignment = Alignment.CenterVertically) { Icon(Icons.Outlined.PersonOutline, null, tint = Purple, modifier = Modifier.size(28.dp)); Spacer(Modifier.width(13.dp)); Column { Text("Guest session", color = Color.White, fontWeight = FontWeight.SemiBold); Text("Browsing without an account", color = Muted, fontSize = 11.sp) } } }
        Spacer(Modifier.height(12.dp)); Surface(color = Panel, shape = RoundedCornerShape(20.dp), modifier = Modifier.fillMaxWidth()) { Column(Modifier.padding(17.dp)) { Text("AITHER ANDROID", color = Color.White, fontWeight = FontWeight.SemiBold); Spacer(Modifier.height(5.dp)); Text("Alpha 0.1 · Native Android experience", color = Muted, fontSize = 11.sp); Text("Some features are previews until service integration is complete.", color = Muted, fontSize = 11.sp) } }
    }
}
