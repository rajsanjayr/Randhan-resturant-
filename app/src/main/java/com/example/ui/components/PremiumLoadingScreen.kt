package com.example.ui.components

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.GoldClassic
import com.example.ui.theme.MatteBlack
import kotlinx.coroutines.delay

@Composable
fun PremiumLoadingScreen(
    onFinished: () -> Unit
) {
    var startExitAnimation by remember { mutableStateOf(false) }
    var logoVisible by remember { mutableStateOf(false) }
    var textVisible by remember { mutableStateOf(false) }
    var progress by remember { mutableStateOf(0f) }

    // Infinite rotation for the golden accent elements in the logo
    val infiniteTransition = rememberInfiniteTransition(label = "rotation")
    val rotationAngle by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(4000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "rotation"
    )

    // Pulse scale animation for the logo
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 0.96f,
        targetValue = 1.04f,
        animationSpec = infiniteRepeatable(
            animation = tween(2200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse"
    )

    // LaunchedEffect to control the progression and enter/exit states
    LaunchedEffect(Unit) {
        // Staggered enter transitions
        delay(150)
        logoVisible = true
        delay(450)
        textVisible = true

        // Progress loader simulation
        val duration = 2000L
        val intervals = 40
        val delayPerInterval = duration / intervals
        for (i in 1..intervals) {
            delay(delayPerInterval)
            progress = i.toFloat() / intervals
        }

        // Slight hold at 100%
        delay(300)
        startExitAnimation = true
        delay(700) // allow fade out animation to finish before calling callback
        onFinished()
    }

    AnimatedVisibility(
        visible = !startExitAnimation,
        enter = fadeIn(animationSpec = tween(400)),
        exit = fadeOut(animationSpec = tween(700)) + scaleOut(targetScale = 0.95f, animationSpec = tween(700))
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF030303)) // Absolute pure premium black for high contrast
        ) {
            // Background subtle ambient glows (gorgeous gold and emerald)
            Canvas(modifier = Modifier.fillMaxSize()) {
                // Top-right soft gold glow
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(Color(0x0EAA841D), Color.Transparent),
                        center = androidx.compose.ui.geometry.Offset(size.width * 0.85f, size.height * 0.15f),
                        radius = size.width * 0.7f
                    ),
                    radius = size.width * 0.7f,
                    center = androidx.compose.ui.geometry.Offset(size.width * 0.85f, size.height * 0.15f)
                )

                // Bottom-left soft emerald glow
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(Color(0x0C10B981), Color.Transparent),
                        center = androidx.compose.ui.geometry.Offset(size.width * 0.15f, size.height * 0.85f),
                        radius = size.width * 0.7f
                    ),
                    radius = size.width * 0.7f,
                    center = androidx.compose.ui.geometry.Offset(size.width * 0.15f, size.height * 0.85f)
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                // Centered Logo Container with custom scale and opacity transition
                val logoAlpha by animateFloatAsState(
                    targetValue = if (logoVisible) 1f else 0f,
                    animationSpec = tween(1200, easing = LinearOutSlowInEasing),
                    label = "logoAlpha"
                )
                val logoScale by animateFloatAsState(
                    targetValue = if (logoVisible) 1f else 0.75f,
                    animationSpec = tween(1200, easing = FastOutSlowInEasing),
                    label = "logoScale"
                )

                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(130.dp)
                        .scale(logoScale * pulseScale)
                        .alpha(logoAlpha)
                ) {
                    // Outer Golden Ring with dashed spinning effect (Canvas-drawn)
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val strokeWidth = 1.5.dp.toPx()
                        
                        // Rotated outer dashed ring
                        drawCircle(
                            color = GoldClassic.copy(alpha = 0.35f),
                            style = Stroke(
                                width = strokeWidth,
                                pathEffect = androidx.compose.ui.graphics.PathEffect.dashPathEffect(
                                    floatArrayOf(15f, 15f), rotationAngle
                                )
                            )
                        )

                        // Inner solid delicate golden circle
                        drawCircle(
                            color = GoldClassic.copy(alpha = 0.6f),
                            radius = (size.width / 2) - 14.dp.toPx(),
                            style = Stroke(width = 1.dp.toPx())
                        )
                    }

                    // Centered Golden Crown Emblem / Stylized Initial "R" inside
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "R",
                            style = MaterialTheme.typography.displayLarge.copy(
                                fontFamily = FontFamily.Serif,
                                color = GoldClassic,
                                fontSize = 46.sp,
                                fontWeight = FontWeight.Bold,
                                fontStyle = FontStyle.Italic
                            ),
                            textAlign = TextAlign.Center,
                            modifier = Modifier.offset(y = (-2).dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(36.dp))

                // Typography Section with staggered enter transitions
                val textAlpha by animateFloatAsState(
                    targetValue = if (textVisible) 1f else 0f,
                    animationSpec = tween(1200, easing = LinearOutSlowInEasing),
                    label = "textAlpha"
                )
                val textOffset by animateDpAsState(
                    targetValue = if (textVisible) 0.dp else 18.dp,
                    animationSpec = tween(1200, easing = FastOutSlowInEasing),
                    label = "textOffset"
                )

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .alpha(textAlpha)
                        .offset(y = textOffset)
                ) {
                    Text(
                        text = "Randhan",
                        style = MaterialTheme.typography.displayLarge.copy(
                            fontSize = 38.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 2.sp,
                            color = Color.White
                        ),
                        textAlign = TextAlign.Center
                    )
                    
                    Spacer(modifier = Modifier.height(4.dp))
                    
                    Text(
                        text = "RESTAURANT",
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            letterSpacing = 6.sp,
                            color = GoldClassic
                        ),
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Authentic Taste of Assam",
                        style = MaterialTheme.typography.bodyLarge.copy(
                            fontStyle = FontStyle.Italic,
                            fontSize = 15.sp,
                            color = Color.White.copy(alpha = 0.6f),
                            letterSpacing = 0.5.sp
                        ),
                        textAlign = TextAlign.Center
                    )
                }

                Spacer(modifier = Modifier.height(60.dp))

                // Premium Loading Progress & Spinner (Linear modern tracker + circular indicator)
                val progressAnimation by animateFloatAsState(
                    targetValue = progress,
                    animationSpec = tween(200, easing = LinearEasing),
                    label = "progressAnimation"
                )

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .width(220.dp)
                        .alpha(textAlpha)
                ) {
                    // Linear progress bar
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(2.dp)
                            .background(Color.White.copy(alpha = 0.1f))
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxHeight()
                                .fillMaxWidth(progressAnimation)
                                .background(
                                    brush = Brush.horizontalGradient(
                                        colors = listOf(GoldClassic.copy(alpha = 0.5f), GoldClassic)
                                    )
                                )
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        // Elegant mini-loading spinner
                        Canvas(modifier = Modifier.size(14.dp)) {
                            drawArc(
                                color = GoldClassic.copy(alpha = 0.2f),
                                startAngle = 0f,
                                sweepAngle = 360f,
                                useCenter = false,
                                style = Stroke(width = 1.5.dp.toPx(), cap = StrokeCap.Round)
                            )
                            drawArc(
                                color = GoldClassic,
                                startAngle = rotationAngle,
                                sweepAngle = 90f,
                                useCenter = false,
                                style = Stroke(width = 1.5.dp.toPx(), cap = StrokeCap.Round)
                            )
                        }

                        Spacer(modifier = Modifier.width(10.dp))

                        Text(
                            text = "Loading experience ${(progressAnimation * 100).toInt()}%",
                            style = MaterialTheme.typography.bodyMedium.copy(
                                fontSize = 11.sp,
                                color = Color.White.copy(alpha = 0.4f),
                                letterSpacing = 0.5.sp
                            )
                        )
                    }
                }
            }

            // Minimalist Premium branding tag at the bottom
            Text(
                text = "ESTD. 2026 • BAKSA, ASSAM",
                style = MaterialTheme.typography.labelLarge.copy(
                    fontSize = 8.sp,
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = 3.sp,
                    color = Color.White.copy(alpha = 0.3f)
                ),
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 32.dp)
            )
        }
    }
}
