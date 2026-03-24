package com.cmrbca.blogs

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose:setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.cmrbca.blogs.ui.theme.CMRBCABlogsTheme
import com.cmrbca.blogs.ui.screens.HomeScreen
import com.cmrbca.blogs.ui.screens.MemoriesScreen
import com.cmrbca.blogs.ui.screens.ChatScreen
import com.cmrbca.blogs.ui.screens.ProfileScreen
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CMRBCABlogsTheme {
                MainContainer()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainContainer() {
    val navController = rememberNavController()
    var selectedItem by remember { mutableIntStateOf(0) }
    val items = listOf("Home", "Memories", "Chat", "Profile")
    val icons = listOf(Icons.Filled.Home, Icons.Filled.PlayArrow, Icons.Filled.Email, Icons.Filled.Person)

    Scaffold(
        bottomBar = {
            NavigationBar(containerColor = androidx.compose.ui.graphics.Color.White) {
                items.forEachIndexed { index, item ->
                    NavigationBarItem(
                        icon = { Icon(icons[index], contentDescription = item) },
                        label = { Text(item) },
                        selected = selectedItem == index,
                        onClick = {
                            selectedItem = index
                            navController.navigate(item.lowercase())
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = com.cmrbca.blogs.ui.theme.PinkPrimary,
                            unselectedIconColor = com.cmrbca.blogs.ui.theme.TextMuted,
                            indicatorColor = com.cmrbca.blogs.ui.theme.BackgroundPink
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("home") { HomeScreen() }
            composable("memories") { MemoriesScreen() }
            composable("chat") { ChatScreen() }
            composable("profile") { ProfileScreen() }
        }
    }
}
