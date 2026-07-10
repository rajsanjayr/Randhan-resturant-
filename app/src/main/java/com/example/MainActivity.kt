package com.example

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.*
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ContactSupport
import androidx.compose.material.icons.automirrored.outlined.ContactSupport
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.DemoBanner
import com.example.ui.components.FloatingContactFABs
import com.example.ui.components.PremiumLoadingScreen
import com.example.ui.components.ScrollProgressBar
import com.example.ui.screens.*
import com.example.ui.theme.GoldClassic
import com.example.ui.theme.MatteBlack
import com.example.ui.theme.MyApplicationTheme
import com.example.viewmodel.RandhanViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: RandhanViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Edge-to-edge support configuration
        enableEdgeToEdge()
        
        setContent {
            MyApplicationTheme {
                var showLoadingScreen by remember { mutableStateOf(true) }

                Box(modifier = Modifier.fillMaxSize()) {
                    val context = LocalContext.current
                
                // Track scrolls across different screens to animate progress bars
                val homeScrollState = rememberScrollState()
                val menuScrollState = rememberScrollState()
                val bookScrollState = rememberScrollState()
                val contactScrollState = rememberScrollState()

                // Resolve scroll progress based on selected tab
                val currentScrollProgress = remember(
                    viewModel.currentTab,
                    homeScrollState.value, homeScrollState.maxValue,
                    menuScrollState.value, menuScrollState.maxValue,
                    bookScrollState.value, bookScrollState.maxValue,
                    contactScrollState.value, contactScrollState.maxValue
                ) {
                    val activeState = when (viewModel.currentTab) {
                        0 -> homeScrollState
                        1 -> menuScrollState
                        2 -> bookScrollState
                        4 -> contactScrollState
                        else -> null
                    }
                    if (activeState != null && activeState.maxValue > 0) {
                        activeState.value.toFloat() / activeState.maxValue
                    } else {
                        0f
                    }
                }

                Scaffold(
                    modifier = Modifier.fillMaxSize().background(MatteBlack),
                    topBar = {
                        Column(modifier = Modifier.statusBarsPadding()) {
                            // Presentation warning header
                            DemoBanner()
                            
                            // Visual scroll indicator
                            ScrollProgressBar(progress = currentScrollProgress)
                        }
                    },
                    bottomBar = {
                        // Standard M3 bottom navigation row
                        NavigationBar(
                            containerColor = Color(0xFF0F0F0F),
                            contentColor = Color.White,
                            tonalElevation = 8.dp,
                            modifier = Modifier.testTag("bottom_nav")
                        ) {
                            NavigationBarItem(
                                selected = viewModel.currentTab == 0,
                                onClick = { viewModel.currentTab = 0 },
                                label = { Text("Home", fontSize = 11.sp, color = if (viewModel.currentTab == 0) GoldClassic else Color.White) },
                                icon = {
                                    Icon(
                                        imageVector = if (viewModel.currentTab == 0) Icons.Filled.Home else Icons.Outlined.Home,
                                        contentDescription = "Home",
                                        tint = if (viewModel.currentTab == 0) GoldClassic else Color.White
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(indicatorColor = Color(0x33D4AF37)),
                                modifier = Modifier.testTag("nav_item_home")
                            )

                            NavigationBarItem(
                                selected = viewModel.currentTab == 1,
                                onClick = { viewModel.currentTab = 1 },
                                label = { Text("Menu", fontSize = 11.sp, color = if (viewModel.currentTab == 1) GoldClassic else Color.White) },
                                icon = {
                                    Icon(
                                        imageVector = if (viewModel.currentTab == 1) Icons.Filled.RestaurantMenu else Icons.Outlined.RestaurantMenu,
                                        contentDescription = "Menu",
                                        tint = if (viewModel.currentTab == 1) GoldClassic else Color.White
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(indicatorColor = Color(0x33D4AF37)),
                                modifier = Modifier.testTag("nav_item_menu")
                            )

                            NavigationBarItem(
                                selected = viewModel.currentTab == 2,
                                onClick = { viewModel.currentTab = 2 },
                                label = { Text("Reserve", fontSize = 11.sp, color = if (viewModel.currentTab == 2) GoldClassic else Color.White) },
                                icon = {
                                    Icon(
                                        imageVector = if (viewModel.currentTab == 2) Icons.Filled.CalendarMonth else Icons.Outlined.CalendarMonth,
                                        contentDescription = "Reserve",
                                        tint = if (viewModel.currentTab == 2) GoldClassic else Color.White
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(indicatorColor = Color(0x33D4AF37)),
                                modifier = Modifier.testTag("nav_item_reserve")
                            )

                            NavigationBarItem(
                                selected = viewModel.currentTab == 3,
                                onClick = { viewModel.currentTab = 3 },
                                label = { Text("Gallery", fontSize = 11.sp, color = if (viewModel.currentTab == 3) GoldClassic else Color.White) },
                                icon = {
                                    Icon(
                                        imageVector = if (viewModel.currentTab == 3) Icons.Filled.PhotoLibrary else Icons.Outlined.PhotoLibrary,
                                        contentDescription = "Gallery",
                                        tint = if (viewModel.currentTab == 3) GoldClassic else Color.White
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(indicatorColor = Color(0x33D4AF37)),
                                modifier = Modifier.testTag("nav_item_gallery")
                            )

                            NavigationBarItem(
                                selected = viewModel.currentTab == 4,
                                onClick = { viewModel.currentTab = 4 },
                                label = { Text("Contact", fontSize = 11.sp, color = if (viewModel.currentTab == 4) GoldClassic else Color.White) },
                                icon = {
                                    Icon(
                                        imageVector = if (viewModel.currentTab == 4) Icons.AutoMirrored.Filled.ContactSupport else Icons.AutoMirrored.Outlined.ContactSupport,
                                        contentDescription = "Contact",
                                        tint = if (viewModel.currentTab == 4) GoldClassic else Color.White
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(indicatorColor = Color(0x33D4AF37)),
                                modifier = Modifier.testTag("nav_item_contact")
                            )
                        }
                    },
                    floatingActionButton = {
                        // Display floating accessibility buttons on Home & Contact pages
                        if (viewModel.currentTab == 0 || viewModel.currentTab == 4) {
                            FloatingContactFABs(
                                onCallClick = { triggerDialer(context) },
                                onWhatsAppClick = { triggerWhatsAppChat(context) }
                            )
                        }
                    }
                ) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                            .background(MatteBlack)
                    ) {
                        // Smooth fades when switching tabs
                        when (viewModel.currentTab) {
                            0 -> HomeScreen(
                                onNavigateToTab = { tabIndex -> viewModel.currentTab = tabIndex },
                                scrollState = homeScrollState
                            )
                            1 -> MenuScreen(
                                viewModel = viewModel,
                                scrollState = menuScrollState
                            )
                            2 -> BookTableScreen(
                                viewModel = viewModel,
                                scrollState = bookScrollState
                            )
                            3 -> GalleryScreen(
                                viewModel = viewModel,
                                onNavigateToTab = { tabIndex -> viewModel.currentTab = tabIndex }
                            )
                            4 -> ContactScreen(
                                viewModel = viewModel,
                                scrollState = contactScrollState
                            )
                        }
                    }
                }

                if (showLoadingScreen) {
                    PremiumLoadingScreen(onFinished = { showLoadingScreen = false })
                }
            }
        }
    }
}
}

// Global intent shortcuts
fun triggerDialer(context: Context) {
    val intent = Intent(Intent.ACTION_DIAL).apply {
        data = Uri.parse("tel:+916003455516")
    }
    context.startActivity(intent)
}

fun triggerWhatsAppChat(context: Context) {
    val number = "916003455516" // Country code prefix included
    val msg = "Hello Randhan Restaurant, I am inquiring from the presentation mobile application."
    val uri = Uri.parse("https://api.whatsapp.com/send?phone=$number&text=${Uri.encode(msg)}")
    val intent = Intent(Intent.ACTION_VIEW, uri)
    try {
        context.startActivity(intent)
    } catch (e: Exception) {
        // Fallback dialer if whatsapp client is missing
        triggerDialer(context)
    }
}
