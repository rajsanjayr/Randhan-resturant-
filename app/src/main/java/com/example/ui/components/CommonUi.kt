package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.GlassBorder
import com.example.ui.theme.GlassCardBg
import com.example.ui.theme.GoldClassic
import com.example.ui.theme.MatteBlack

// Atmospheric Glowing Background for higher immersive branding
@Composable
fun AtmosphericBackground(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MatteBlack)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            // Draw top-right emerald glow (from HTML: top-[-10%] right-[-20%] w-64 h-64 bg-emerald-600/10 blur-[100px])
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(Color(0x1F10B981), Color.Transparent),
                    center = androidx.compose.ui.geometry.Offset(size.width * 0.9f, size.height * 0.05f),
                    radius = size.width * 0.7f
                ),
                radius = size.width * 0.7f,
                center = androidx.compose.ui.geometry.Offset(size.width * 0.9f, size.height * 0.05f)
            )

            // Draw bottom-left gold glow (from HTML: bottom-[10%] left-[-20%] w-80 h-80 bg-[#D4AF37]/5 blur-[120px])
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(Color(0x0FDFB122), Color.Transparent),
                    center = androidx.compose.ui.geometry.Offset(size.width * 0.1f, size.height * 0.85f),
                    radius = size.width * 0.8f
                ),
                radius = size.width * 0.8f,
                center = androidx.compose.ui.geometry.Offset(size.width * 0.1f, size.height * 0.85f)
            )
        }

        // Main Foreground container
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopStart) {
            content()
        }
    }
}

// Premium Glassmorphism Card
@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 16.dp,
    borderWidth: Dp = 1.dp,
    borderColor: Color = GlassBorder,
    content: @Composable ColumnScope.() -> Unit
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(cornerRadius))
            .background(GlassCardBg)
            .border(borderWidth, borderColor, RoundedCornerShape(cornerRadius))
            .padding(16.dp)
    ) {
        Column(content = content)
    }
}

// Top Demo Warning Banner (Mandatory Display Rule)
@Composable
fun DemoBanner() {
    Surface(
        color = Color(0xCC064E3B), // Dark Green/Emerald-950/80 background
        contentColor = Color(0xFF34D399), // Emerald-400 text color
        modifier = Modifier
            .fillMaxWidth()
            .border(width = 0.5.dp, color = Color(0x4D10B981)) // border-emerald-500/30
            .testTag("demo_banner")
    ) {
        Row(
            modifier = Modifier
                .padding(horizontal = 16.dp, vertical = 6.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = "DEMO WEBSITE – PRESENTATION ONLY – NOT OFFICIAL",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.Center,
                fontSize = 9.sp,
                lineHeight = 12.sp,
                letterSpacing = 2.sp,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

// Custom Glassmorphism Styled Text Input
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    placeholder: String = "",
    leadingIcon: @Composable (() -> Unit)? = null,
    singleLine: Boolean = true,
    testTag: String = ""
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.8f)) },
        placeholder = { Text(placeholder, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)) },
        leadingIcon = leadingIcon,
        singleLine = singleLine,
        shape = RoundedCornerShape(12.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = GoldClassic,
            unfocusedBorderColor = GlassBorder,
            focusedContainerColor = Color(0x33FFFFFF),
            unfocusedContainerColor = Color(0x33FFFFFF),
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White
        ),
        modifier = modifier
            .fillMaxWidth()
            .testTag(testTag)
            .minimumInteractiveComponentSize()
    )
}

// Floating Call Button (Always Accessible on right bottom)
@Composable
fun FloatingContactFABs(
    onCallClick: () -> Unit,
    onWhatsAppClick: () -> Unit,
    showWhatsApp: Boolean = true
) {
    Column(
        horizontalAlignment = Alignment.End,
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier
            .padding(16.dp)
            .navigationBarsPadding()
    ) {
        // Custom Styled Floating Call Action Button
        FloatingActionButton(
            onClick = onCallClick,
            containerColor = GoldClassic,
            contentColor = MatteBlack,
            shape = CircleShape,
            modifier = Modifier
                .size(56.dp)
                .testTag("fab_call")
        ) {
            Icon(
                imageVector = Icons.Default.Call,
                contentDescription = "Call Randhan Restaurant"
            )
        }
    }
}

// Scroll progress bar indicator
@Composable
fun ScrollProgressBar(progress: Float) {
    LinearProgressIndicator(
        progress = { progress },
        modifier = Modifier
            .fillMaxWidth()
            .height(3.dp),
        color = GoldClassic,
        trackColor = Color.Transparent,
    )
}
