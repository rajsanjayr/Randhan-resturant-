package com.example.ui.screens

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.components.GlassCard
import com.example.ui.components.AtmosphericBackground
import com.example.ui.theme.EmeraldGreen
import com.example.ui.theme.GoldClassic
import com.example.ui.theme.MatteBlack
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun HomeScreen(
    onNavigateToTab: (Int) -> Unit,
    scrollState: ScrollState
) {
    val context = LocalContext.current
    
    // Smooth infinite pulse animation for Michelin badge
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val pulseAlpha by infiniteTransition.animateFloat(
        initialValue = 0.4f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "alpha"
    )

    AtmosphericBackground(
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
        ) {
            // 1. Cinematic Hero Section
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(480.dp)
            ) {
                // Background culinary image
                Image(
                    painter = painterResource(id = R.drawable.img_luxury_hero),
                    contentDescription = "Randhan Restaurant Culinary Presentation",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )

                // Radiant dark gradient overlay for Michelin look
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            brush = Brush.verticalGradient(
                                colors = listOf(
                                    Color.Transparent,
                                    Color(0x66000000),
                                    MatteBlack
                                )
                            )
                        )
                )

                // Hero Typography Content Overlay
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(24.dp)
                        .fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Beautiful custom-styled Michelin Inspired chip (glowing emerald dot & border)
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier
                            .clip(RoundedCornerShape(100.dp))
                            .background(Color(0x0F10B981)) // bg-emerald-500/5
                            .border(1.dp, Color(0x3310B981), RoundedCornerShape(100.dp)) // border-emerald-500/20
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(6.dp)
                                .clip(CircleShape)
                                .background(Color(0xFF34D399).copy(alpha = pulseAlpha)) // glowing emerald-400 dot
                        )
                        Text(
                            text = "MICHELIN INSPIRED",
                            style = MaterialTheme.typography.labelLarge,
                            color = Color(0xFF34D399),
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Medium,
                            letterSpacing = 1.5.sp
                        )
                    }

                    // Serif italic customized display text: "The Soul of Assam"
                    Text(
                        text = buildAnnotatedString {
                            append("The Soul of ")
                            withStyle(style = SpanStyle(color = GoldClassic, fontStyle = FontStyle.Italic)) {
                                append("Assam")
                            }
                        },
                        style = MaterialTheme.typography.displayLarge.copy(
                            fontSize = 44.sp,
                            lineHeight = 44.sp
                        ),
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "A cinematic journey through authentic slow-cooked royal delicacies and premium hospitality under the starry Assam sky.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(alpha = 0.6f),
                        lineHeight = 20.sp,
                        modifier = Modifier.padding(top = 2.dp)
                    )

                    Text(
                        text = "Goreswar Bus Stand, Baksa, Assam",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary,
                        fontWeight = FontWeight.Medium
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                // Core Call to Action row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = { onNavigateToTab(1) }, // Menu Tab
                        colors = ButtonDefaults.buttonColors(containerColor = GoldClassic, contentColor = MatteBlack),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("hero_view_menu_btn")
                    ) {
                        Text("View Menu", fontWeight = FontWeight.Bold)
                    }

                    Button(
                        onClick = { onNavigateToTab(2) }, // Book Table Tab
                        colors = ButtonDefaults.buttonColors(containerColor = EmeraldGreen, contentColor = Color.White),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("hero_book_table_btn")
                    ) {
                        Text("Reserve Table", fontWeight = FontWeight.Bold)
                    }
                }

                // Call / Get Directions Secondary Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = { triggerCall(context) },
                        border = BorderStroke(1.dp, GoldClassic),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = GoldClassic),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(40.dp)
                            .testTag("hero_call_btn")
                    ) {
                        Icon(Icons.Default.Phone, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Call Now", fontSize = 12.sp)
                    }

                    OutlinedButton(
                        onClick = { triggerMap(context) },
                        border = BorderStroke(1.dp, GoldClassic),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = GoldClassic),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(40.dp)
                            .testTag("hero_directions_btn")
                    ) {
                        Text("📍 Get Directions", fontSize = 12.sp)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // 2. About Section
        Column(
            modifier = Modifier.padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "OUR HERITAGE",
                style = MaterialTheme.typography.labelLarge,
                color = GoldClassic,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Authentic Assamese Soul\nIn Every Ingredient",
                style = MaterialTheme.typography.displayMedium,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Nestled at Goreswar Bus Stand in Baksa, Assam, Randhan Restaurant brings the timeless recipes of the Brahmaputra Valley directly to your plate. Our kitchen honors traditional slow-cooking methods, using organic local herbs, freshly pressed mustard oils, and farm-to-table farm ingredients to curate an unforgettable gourmet journey.",
                style = MaterialTheme.typography.bodyLarge,
                color = TextSecondary,
                lineHeight = 22.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Heritage highlight cards
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                AboutHighlightCard(
                    icon = Icons.Default.Eco,
                    title = "Organic Crops",
                    desc = "Fresh Ingredients",
                    modifier = Modifier.weight(1f)
                )
                AboutHighlightCard(
                    icon = Icons.Default.Restaurant,
                    title = "Assamese Soul",
                    desc = "100% Authentic",
                    modifier = Modifier.weight(1f)
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                AboutHighlightCard(
                    icon = Icons.Default.FamilyRestroom,
                    title = "Cozy & Family",
                    desc = "Friendly Spaces",
                    modifier = Modifier.weight(1f)
                )
                AboutHighlightCard(
                    icon = Icons.Default.VerifiedUser,
                    title = "Clean Kitchen",
                    desc = "Ultra-Hygienic",
                    modifier = Modifier.weight(1f)
                )
            }
        }

        Spacer(modifier = Modifier.height(48.dp))

        // 3. Why Choose Us Section
        Column(
            modifier = Modifier.padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "THE RANDHAN EXPERIENCE",
                style = MaterialTheme.typography.labelLarge,
                color = GoldClassic,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Why Discerning Families Choose Us",
                style = MaterialTheme.typography.displayMedium,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )

            val features = listOf(
                FeatureItem(Icons.Default.Eco, "Fresh Ingredients", "Handpicked daily from organic regional fields."),
                FeatureItem(Icons.Default.Bolt, "Fast & Premium Service", "Attentive, Michelin-standard local hospitality."),
                FeatureItem(Icons.Default.ThumbUp, "Authentic Assamese Taste", "Recipes handed down across generations."),
                FeatureItem(Icons.Default.CurrencyRupee, "Affordable Luxury", "Unrivalled culinary depth at honest pricing."),
                FeatureItem(Icons.Default.Groups, "Elegant Family Dining", "Spacious, peaceful glass-styled seating."),
                FeatureItem(Icons.Default.LocalParking, "Spacious Parking", "Secure, convenient car and bike spaces."),
                FeatureItem(Icons.Default.CleanHands, "Hygienic Environment", "Cleanest restrooms and open sterile kitchen.")
            )

            features.forEach { feature ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(
                        imageVector = feature.icon,
                        contentDescription = null,
                        tint = EmeraldGreen,
                        modifier = Modifier
                            .size(24.dp)
                            .padding(top = 2.dp)
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text(
                            text = feature.title,
                            style = MaterialTheme.typography.titleMedium,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = feature.description,
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextSecondary
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(48.dp))

        // 4. Five-Star Sample Reviews
        Column(
            modifier = Modifier.padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "DISCERNING VOICES",
                style = MaterialTheme.typography.labelLarge,
                color = GoldClassic,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Guest Testimonials",
                style = MaterialTheme.typography.displayMedium,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )

            val testimonials = listOf(
                ReviewItem("Saurav R.", "★★★★★", "Excellent Assamese food. The Duck Curry with Ash Gourd is out of this world! Incredible hospitality."),
                ReviewItem("Kavita B.", "★★★★★", "Wonderful family atmosphere. Extremely well-designed restaurant. Kids enjoyed the traditional platters."),
                ReviewItem("Pranjal D.", "★★★★★", "Highly recommended. The authenticity in their Masor Tenga fish curry is marvelous. Must visit when in Baksa."),
                ReviewItem("Nilotpal S.", "★★★★★", "Very clean restaurant. Food is served piping hot, and hygiene standards are extremely impressive."),
                ReviewItem("Ananya K.", "★★★★★", "Amazing customer service. The staff treats everyone like royalty. Organic tea is phenomenal!")
            )

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {
                items(testimonials) { item ->
                    GlassCard(
                        modifier = Modifier
                            .width(280.dp)
                            .height(180.dp)
                    ) {
                        Text(
                            text = item.stars,
                            color = GoldClassic,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "\"${item.text}\"",
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextPrimary,
                            maxLines = 4,
                            fontStyle = FontStyle.Italic
                        )
                        Spacer(modifier = Modifier.weight(1f))
                        Text(
                            text = "- ${item.name}",
                            style = MaterialTheme.typography.labelLarge,
                            color = GoldClassic,
                            textAlign = TextAlign.End,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }

            Text(
                text = "These reviews are sample content for demonstration purposes.",
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary.copy(alpha = 0.7f),
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
            )
        }

        Spacer(modifier = Modifier.height(64.dp))

        // 5. Beautiful Premium Footer
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF070707))
                .border(BorderStroke(1.dp, Color(0x1AD4AF37)), RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
                .padding(24.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Randhan Restaurant",
                    style = MaterialTheme.typography.titleLarge,
                    color = GoldClassic,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Goreswar Bus Stand, Baksa, Assam, India\nPhone: +91 60034 55516",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary,
                    textAlign = TextAlign.Center
                )
                
                HorizontalDivider(color = Color(0x1AD4AF37), thickness = 1.dp, modifier = Modifier.padding(vertical = 8.dp))

                Text(
                    text = "© 2026 Randhan Restaurant • Demo Website for Presentation",
                    style = MaterialTheme.typography.labelLarge,
                    color = TextSecondary.copy(alpha = 0.5f)
                )
            }
        }
    }
}
}

@Composable
fun AboutHighlightCard(
    icon: ImageVector,
    title: String,
    desc: String,
    modifier: Modifier = Modifier
) {
    GlassCard(
        modifier = modifier.height(100.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = GoldClassic,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                fontSize = 12.sp,
                textAlign = TextAlign.Center
            )
            Text(
                text = desc,
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary,
                fontSize = 10.sp,
                textAlign = TextAlign.Center
            )
        }
    }
}

// Data structures
data class FeatureItem(val icon: ImageVector, val title: String, val description: String)
data class ReviewItem(val name: String, val stars: String, val text: String)

// Core actions trigger functions
fun triggerCall(context: Context) {
    val intent = Intent(Intent.ACTION_DIAL).apply {
        data = Uri.parse("tel:+916003455516")
    }
    context.startActivity(intent)
}

fun triggerMap(context: Context) {
    val mapUri = Uri.parse("https://maps.app.goo.gl/qyEVrZp332tiKSNy7?g_st=ac")
    val intent = Intent(Intent.ACTION_VIEW, mapUri)
    try {
        context.startActivity(intent)
    } catch (e: Exception) {
        // Fallback in case URI cannot be resolved, although web URIs should always resolve to browser or maps app
        val webIntent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com/maps/search/?api=1&query=Randhan+Restaurant+Goreswar+Assam"))
        context.startActivity(webIntent)
    }
}
