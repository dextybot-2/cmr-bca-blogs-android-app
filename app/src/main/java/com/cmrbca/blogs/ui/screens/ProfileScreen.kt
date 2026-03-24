package com.cmrbca.blogs.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cmrbca.blogs.ui.theme.*

@Composable
fun ProfileScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundPink)
            .verticalScroll(rememberScrollState())
    ) {
        // Banner
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(140.dp)
                .background(PinkPrimary)
        )

        // Profile Info
        Column(
            modifier = Modifier
                .padding(horizontal = 24.dp)
                .offset(y = (-50).dp)
        ) {
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape)
                    .background(Color.White)
                    .border(4.dp, Color.White, CircleShape)
            ) {
                // Profile Image Placeholder
                Box(modifier = Modifier.fillMaxSize().background(PinkSecondary))
            }

            Spacer(modifier = Modifier.height(8.dp))
            Text("Jessy & Aishu 🎀", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = TextMain)
            Text("User ID: #12345", fontSize = 14.sp, color = TextMuted)

            Spacer(modifier = Modifier.height(24.dp))
            
            // Edit Profile Card
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(24.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text("Edit Profile ✨", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = PinkPrimary)
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    OutlinedTextField(
                        value = "Jessy & Aishu",
                        onValueChange = {},
                        label = { Text("Display Name") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )
                    
                    Spacer(modifier = Modifier.height(12.dp))
                    
                    OutlinedTextField(
                        value = "We love coding and sharing our college stories! 🌸",
                        onValueChange = {},
                        label = { Text("Bio") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )
                    
                    Spacer(modifier = Modifier.height(20.dp))
                    
                    Button(
                        onClick = {},
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = PinkPrimary),
                        shape = RoundedCornerShape(50.dp)
                    ) {
                        Text("Save Changes 💖")
                    }
                }
            }
        }
    }
}
