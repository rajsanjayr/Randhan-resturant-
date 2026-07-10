package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocalCafe
import androidx.compose.material.icons.filled.RestaurantMenu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.components.CustomTextField
import com.example.ui.components.GlassCard
import com.example.ui.components.AtmosphericBackground
import com.example.ui.theme.EmeraldGreen
import com.example.ui.theme.GoldClassic
import com.example.ui.theme.MatteBlack
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.viewmodel.MenuItem
import com.example.viewmodel.RandhanViewModel

@Composable
fun MenuScreen(
    viewModel: RandhanViewModel,
    scrollState: ScrollState
) {
    val categories = listOf("All", "Meals", "Curries", "Snacks", "Beverages", "Indo-Chinese")

    // Filter logic based on category tab selection and search query
    val filteredItems = viewModel.menuItems.filter { item ->
        val matchesCategory = viewModel.selectedCategory == "All" || item.category == viewModel.selectedCategory
        val matchesSearch = item.name.contains(viewModel.searchQuery, ignoreCase = true) || 
                            item.description.contains(viewModel.searchQuery, ignoreCase = true)
        matchesCategory && matchesSearch
    }

    AtmosphericBackground(
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(horizontal = 24.dp)
        ) {
        Spacer(modifier = Modifier.height(24.dp))

        // Screen Heading
        Text(
            text = "SAMPLE LUXURY MENU",
            style = MaterialTheme.typography.labelLarge,
            color = GoldClassic,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "A Curated Assam Gastronomy",
            style = MaterialTheme.typography.displayMedium,
            color = Color.White,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Search Bar
        CustomTextField(
            value = viewModel.searchQuery,
            onValueChange = { viewModel.searchQuery = it },
            label = "Search exquisite dishes...",
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search icon", tint = GoldClassic) },
            testTag = "menu_search_input"
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Category Tabs (Horizontal Scroll)
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp)
        ) {
            items(categories) { category ->
                val isSelected = viewModel.selectedCategory == category
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(if (isSelected) GoldClassic else Color(0x1AD4AF37))
                        .border(1.dp, if (isSelected) GoldClassic else Color(0x33D4AF37), RoundedCornerShape(20.dp))
                        .clickable { viewModel.selectedCategory = category }
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    Text(
                        text = category,
                        color = if (isSelected) MatteBlack else Color.White,
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.labelLarge,
                        fontSize = 12.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Sample Price Disclaimer
        GlassCard(
            modifier = Modifier.fillMaxWidth(),
            borderColor = Color(0x1AE91E63) // Subtle reddish outline for notice
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(
                    imageVector = Icons.Default.RestaurantMenu,
                    contentDescription = null,
                    tint = GoldClassic,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Prices shown are sample prices for demonstration only.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = GoldClassic,
                    fontWeight = FontWeight.Medium,
                    textAlign = TextAlign.Center
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Items Grid/List using custom Column list for scroll compatibility
        if (filteredItems.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 48.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Default.LocalCafe,
                        contentDescription = null,
                        tint = GoldClassic.copy(alpha = 0.5f),
                        modifier = Modifier.size(48.dp)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "No culinary items match your search.",
                        color = TextSecondary,
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }
        } else {
            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                filteredItems.forEach { item ->
                    MenuCard(item = item)
                }
            }
        }

        Spacer(modifier = Modifier.height(64.dp))
    }
}
}

@Composable
fun MenuCard(item: MenuItem) {
    GlassCard(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("menu_item_${item.name.lowercase().replace(" ", "_")}")
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Optional image container for items that have images (like tea)
            if (item.iconResId != null && item.iconResId == 1) {
                Image(
                    painter = painterResource(id = R.drawable.img_tea),
                    contentDescription = item.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(90.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .border(1.dp, Color(0x33D4AF37), RoundedCornerShape(8.dp))
                )
                Spacer(modifier = Modifier.width(16.dp))
            } else {
                // Customized dynamic geometric culinary placeholder
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(Brush.radialGradient(colors = listOf(Color(0xFF1B2C24), Color(0xFF0F1512))))
                        .border(1.dp, Color(0x22D4AF37), RoundedCornerShape(8.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.RestaurantMenu,
                        contentDescription = null,
                        tint = GoldClassic.copy(alpha = 0.3f),
                        modifier = Modifier.size(32.dp)
                    )
                }
                Spacer(modifier = Modifier.width(16.dp))
            }

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = item.name,
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.weight(1f, fill = false)
                    )
                    Text(
                        text = "₹${item.price}",
                        style = MaterialTheme.typography.titleMedium,
                        color = GoldClassic,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = item.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary,
                    lineHeight = 18.sp
                )

                Spacer(modifier = Modifier.height(6.dp))

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(4.dp))
                        .background(Color(0x3350C878))
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = item.category,
                        color = Color(0xFF50C878),
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}
