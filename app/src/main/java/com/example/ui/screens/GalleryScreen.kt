package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.RestaurantMenu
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
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.R
import com.example.ui.components.GlassCard
import com.example.ui.components.AtmosphericBackground
import com.example.ui.theme.EmeraldGreen
import com.example.ui.theme.GlassBorder
import com.example.ui.theme.GoldClassic
import com.example.ui.theme.MatteBlack
import com.example.ui.theme.TextSecondary
import com.example.viewmodel.GalleryItem
import com.example.viewmodel.RandhanViewModel

@Composable
fun GalleryScreen(
    viewModel: RandhanViewModel,
    onNavigateToTab: (Int) -> Unit
) {
    // 12 Premium local dishes
    val items = listOf(
        GalleryItem(
            title = "Assamese Thali",
            category = "Royal Platter",
            description = "A grand presentation of aromatic Joha rice, regional dal, khar, multiple fire-roasted vegetable mashes (pitika), and local dynamic side-dishes.",
            localDrawableResId = R.drawable.img_luxury_hero,
            secondaryText = "₹180"
        ),
        GalleryItem(
            title = "Chicken Thali",
            category = "Local Meal",
            description = "Traditional local meal containing crispy golden shallow-fried chicken, dynamic garden-fresh vegetables, and home-style gravy.",
            localDrawableResId = R.drawable.img_luxury_hero,
            secondaryText = "₹250"
        ),
        GalleryItem(
            title = "Fish Curry",
            category = "Regional sour",
            description = "Famous Masor Tenga. Fresh local catch simmered in a light, sour tomato-and-lemon base with mustard tempering.",
            localDrawableResId = null,
            secondaryText = "₹220"
        ),
        GalleryItem(
            title = "Duck Curry",
            category = "Festive Special",
            description = "Succulent premium local duck cooked with Ash Gourd (Kumura), ginger, whole black peppercorns, and regional wild coriander.",
            localDrawableResId = null,
            secondaryText = "₹350"
        ),
        GalleryItem(
            title = "Mutton Curry",
            category = "Traditional Slow-cook",
            description = "Local Baksa goat meat slow-braised homestyle with ginger, potatoes, garlic, and fresh ground spices.",
            localDrawableResId = null,
            secondaryText = "₹320"
        ),
        GalleryItem(
            title = "Chicken Fry",
            category = "Spicy Starters",
            description = "Succulent quarters of spring chicken shallow-fried with fresh curry leaves, julienned ginger, onions, and local spices.",
            localDrawableResId = null,
            secondaryText = "₹220"
        ),
        GalleryItem(
            title = "Veg Meal",
            category = "Nutritious Greens",
            description = "Light, pure vegetarian platter featuring regional leafy vegetables, lentils, dynamic mashes, and organic condiments.",
            localDrawableResId = null,
            secondaryText = "₹150"
        ),
        GalleryItem(
            title = "Fried Rice",
            category = "Indo-Chinese Wok",
            description = "Long-grain basmati stir-fried at intense high temperatures with crisp dynamic farm veggies, spring onions, and light soy.",
            localDrawableResId = null,
            secondaryText = "₹140"
        ),
        GalleryItem(
            title = "Chow Mein",
            category = "Local Street Style",
            description = "Popular Assam-style stir-fried premium thin noodles tossed with shredded cabbage, carrots, chilies, and fresh chopped coriander.",
            localDrawableResId = null,
            secondaryText = "₹130"
        ),
        GalleryItem(
            title = "Premium Tea",
            category = "Baksa Estate CTC",
            description = "Steaming-hot, organic milk tea brewed rich and strong from CTC leaves harvested locally in the rolling hills of Baksa district.",
            localDrawableResId = R.drawable.img_tea,
            secondaryText = "₹20"
        ),
        GalleryItem(
            title = "Brewed Coffee",
            category = "Aromatic Roast",
            description = "Freshly pressed high-altitude coffee beans whipped with velvety sweet hot milk, topped with cocoa powder dusting.",
            localDrawableResId = null,
            secondaryText = "₹40"
        ),
        GalleryItem(
            title = "Sweet Kheer",
            category = "Traditional Dessert",
            description = "Slow-reduced aromatic Joha rice pudding sweetened with organic jaggery, loaded with cashews, raisins, and a hint of green cardamom.",
            localDrawableResId = null,
            secondaryText = "₹60"
        )
    )

    AtmosphericBackground(
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp)
        ) {
            Spacer(modifier = Modifier.height(24.dp))

        // Screen Headers
        Text(
            text = "CULINARY ART GALLERY",
            style = MaterialTheme.typography.labelLarge,
            color = GoldClassic,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "A Visual Symphony",
            style = MaterialTheme.typography.displayMedium,
            color = Color.White,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Tap any gastronomic creation to view preparation details, description, and sample pricing.",
            style = MaterialTheme.typography.bodyMedium,
            color = TextSecondary,
            modifier = Modifier.padding(top = 4.dp, bottom = 16.dp)
        )

        // 12 items vertical grid (Lazy Loading by default in Compose)
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .testTag("gallery_grid")
        ) {
            items(items) { item ->
                GalleryCard(
                    item = item,
                    onClick = { viewModel.activeGalleryItem = item }
                )
            }
        }

        Spacer(modifier = Modifier.height(64.dp))

        // Premium Interactive Lightbox Dialog
        viewModel.activeGalleryItem?.let { activeItem ->
            LightboxDialog(
                item = activeItem,
                onDismiss = { viewModel.activeGalleryItem = null },
                onReserveClick = {
                    viewModel.activeGalleryItem = null
                    onNavigateToTab(2) // Book Table Tab
                }
            )
        }
    }
}
}

@Composable
fun GalleryCard(
    item: GalleryItem,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(160.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0xCC1A1A1A))
            .border(1.dp, Color(0x1AD4AF37), RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .testTag("gallery_item_${item.title.lowercase().replace(" ", "_")}")
    ) {
        if (item.localDrawableResId != null) {
            Image(
                painter = painterResource(id = item.localDrawableResId),
                contentDescription = item.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        } else {
            // High-end stylized placeholder
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(Color(0xFF1B2C24), Color(0xFF0F1512))
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.RestaurantMenu,
                    contentDescription = null,
                    tint = GoldClassic.copy(alpha = 0.2f),
                    modifier = Modifier.size(40.dp)
                )
            }
        }

        // Dark gradient overlay for bottom text contrast
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(Color.Transparent, Color(0xDD000000))
                    )
                )
        )

        // Labels
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(12.dp)
        ) {
            Text(
                text = item.category.uppercase(),
                color = GoldClassic,
                fontSize = 8.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = item.title,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp
            )
        }
    }
}

@Composable
fun LightboxDialog(
    item: GalleryItem,
    onDismiss: () -> Unit,
    onReserveClick: () -> Unit
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .wrapContentHeight()
                .clip(RoundedCornerShape(20.dp))
                .border(1.dp, GoldClassic, RoundedCornerShape(20.dp))
                .testTag("lightbox_dialog"),
            color = MatteBlack
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Header (Title and Close Button)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = item.category.uppercase(),
                            color = GoldClassic,
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            fontSize = 10.sp
                        )
                        Text(
                            text = item.title,
                            color = Color.White,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .size(36.dp)
                            .background(Color(0x33FFFFFF), RoundedCornerShape(18.dp))
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close lightbox",
                            tint = Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }

                // Main Image
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .border(1.dp, GlassBorder, RoundedCornerShape(12.dp))
                ) {
                    if (item.localDrawableResId != null) {
                        Image(
                            painter = painterResource(id = item.localDrawableResId),
                            contentDescription = item.title,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    } else {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(Brush.radialGradient(colors = listOf(Color(0xFF1F2E27), MatteBlack))),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.RestaurantMenu,
                                contentDescription = null,
                                tint = GoldClassic.copy(alpha = 0.3f),
                                modifier = Modifier.size(48.dp)
                            )
                        }
                    }
                }

                // Details & Price
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "SAMPLE PRICE",
                        color = TextSecondary,
                        style = MaterialTheme.typography.labelLarge,
                        fontSize = 10.sp
                    )
                    Text(
                        text = item.secondaryText,
                        color = GoldClassic,
                        style = MaterialTheme.typography.displaySmall,
                        fontWeight = FontWeight.Bold
                    )
                }

                Text(
                    text = item.description,
                    color = TextSecondary,
                    style = MaterialTheme.typography.bodyLarge,
                    lineHeight = 22.sp
                )

                // Actions
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedButton(
                        onClick = onDismiss,
                        border = BorderStroke(1.dp, GlassBorder),
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Back To Gallery")
                    }

                    Button(
                        onClick = onReserveClick,
                        colors = ButtonDefaults.buttonColors(containerColor = EmeraldGreen, contentColor = Color.White),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.weight(1.5f)
                    ) {
                        Text("Reserve Table Now", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
