package com.aithergroup.aither.feature.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowUpward
import androidx.compose.material.icons.outlined.AttachFile
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeScreen() {
    var prompt by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF09090F))
            .padding(horizontal = 20.dp, vertical = 18.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    shape = CircleShape,
                    color = Color(0xFF21183D),
                    modifier = Modifier.width(42.dp).height(42.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.AutoAwesome,
                        contentDescription = "AITHER",
                        tint = Color(0xFFB69BFF),
                        modifier = Modifier.padding(10.dp)
                    )
                }
                Spacer(Modifier.width(12.dp))
                Column {
                    Text("AITHER", fontSize = 19.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    Text("Your intelligence, amplified.", fontSize = 11.sp, color = Color(0xFF9A96A8))
                }
            }

            Spacer(Modifier.height(64.dp))
            Text(
                text = "What can I help you\ncreate today?",
                color = Color.White,
                fontSize = 29.sp,
                lineHeight = 36.sp,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(Modifier.height(12.dp))
            Text(
                "Meet your AI workspace. Ask, explore, and build with AITHER.",
                color = Color(0xFFAAA6B8),
                fontSize = 14.sp,
                lineHeight = 21.sp
            )
            Spacer(Modifier.height(28.dp))
            Surface(
                color = Color(0xFF171522),
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text("NEXORA ONE", color = Color(0xFFBCA8FF), fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                    Text("Model connection will be enabled in the backend integration phase.", color = Color(0xFF9A96A8), fontSize = 12.sp)
                }
            }
        }

        Column {
            OutlinedTextField(
                value = prompt,
                onValueChange = { prompt = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Message AITHER…", color = Color(0xFF8D899A)) },
                shape = RoundedCornerShape(20.dp),
                leadingIcon = {
                    IconButton(onClick = { /* Attachment flow will be added later. */ }) {
                        Icon(Icons.Outlined.AttachFile, contentDescription = "Attach file", tint = Color(0xFFB9B1CC))
                    }
                },
                trailingIcon = {
                    IconButton(onClick = { /* Chat API integration will be added later. */ }) {
                        Icon(Icons.Outlined.ArrowUpward, contentDescription = "Send message", tint = Color(0xFFB69BFF))
                    }
                }
            )
            Spacer(Modifier.height(8.dp))
            TextButton(onClick = { /* Model picker will be added later. */ }) {
                Text("Choose an AI model", color = Color(0xFFB69BFF))
            }
        }
    }
}
