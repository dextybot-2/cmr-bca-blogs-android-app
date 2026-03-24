package com.cmrbca.blogs.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cmrbca.blogs.ui.theme.*

@Composable
fun MemoriesScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundPink)
            .padding(16.dp)
    ) {
        Text(
            text = "Memories 🎥",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = PinkPrimary,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(6) { index ->
                MemoryItem(index)
            }
        }
    }
}

@Composable
fun MemoryItem(index: Int) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(24.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color.Black)
            ) {
                // Video Placeholder
                Text("▶", color = Color.White, modifier = Modifier.align(androidx.compose.ui.Alignment.Center))
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text("Memory #$index", fontWeight = FontWeight.Bold, color = TextMain)
        }
    }
}
