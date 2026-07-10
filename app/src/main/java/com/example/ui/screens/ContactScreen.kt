package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.CustomTextField
import com.example.ui.components.GlassCard
import com.example.ui.components.AtmosphericBackground
import com.example.ui.theme.EmeraldGreen
import com.example.ui.theme.GlassBorder
import com.example.ui.theme.GoldClassic
import com.example.ui.theme.MatteBlack
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.viewmodel.RandhanViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun ContactScreen(
    viewModel: RandhanViewModel,
    scrollState: ScrollState
) {
    val context = LocalContext.current
    val inboxMessages by viewModel.contactMessages.collectAsState()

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
            text = "CONNECT WITH US",
            style = MaterialTheme.typography.labelLarge,
            color = GoldClassic,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Randhan Restaurant",
            style = MaterialTheme.typography.displayMedium,
            color = Color.White,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "We are always ready to elevate your culinary celebrations.",
            style = MaterialTheme.typography.bodyMedium,
            color = TextSecondary,
            modifier = Modifier.padding(top = 4.dp, bottom = 16.dp)
        )

        // Contact details cards
        GlassCard(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                // Address Row
                Row(verticalAlignment = Alignment.Top) {
                    Icon(Icons.Default.LocationOn, contentDescription = "Location", tint = GoldClassic, modifier = Modifier.size(24.dp))
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text("Location & Address", fontWeight = FontWeight.Bold, color = Color.White)
                        Text("Goreswar Bus Stand, Baksa, Assam, India", color = TextSecondary)
                        Spacer(modifier = Modifier.height(8.dp))
                        Button(
                            onClick = { triggerMap(context) },
                            colors = ButtonDefaults.buttonColors(containerColor = GoldClassic, contentColor = MatteBlack),
                            shape = RoundedCornerShape(6.dp),
                            modifier = Modifier.testTag("contact_map_btn")
                        ) {
                            Text("Open in Google Maps", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }

                HorizontalDivider(color = GlassBorder)

                // Phone Row
                Row(verticalAlignment = Alignment.Top) {
                    Icon(Icons.Default.Phone, contentDescription = "Phone", tint = GoldClassic, modifier = Modifier.size(24.dp))
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text("Phone Reservation", fontWeight = FontWeight.Bold, color = Color.White)
                        Text("+91 60034 55516", color = TextSecondary)
                        Spacer(modifier = Modifier.height(8.dp))
                        Button(
                            onClick = { triggerCall(context) },
                            colors = ButtonDefaults.buttonColors(containerColor = EmeraldGreen, contentColor = Color.White),
                            shape = RoundedCornerShape(6.dp),
                            modifier = Modifier.testTag("contact_call_btn")
                        ) {
                            Text("Call Proprietor Now", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }

                HorizontalDivider(color = GlassBorder)

                // Business Hours Row
                Row(verticalAlignment = Alignment.Top) {
                    Icon(Icons.Default.Schedule, contentDescription = "Hours", tint = GoldClassic, modifier = Modifier.size(24.dp))
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text("Business Hours", fontWeight = FontWeight.Bold, color = Color.White)
                        Text("Open Daily: 7:00 AM – 9:00 PM", color = TextSecondary)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Success message banner for Contact Form
        AnimatedVisibility(
            visible = viewModel.contactSuccess != null,
            enter = slideInVertically() + fadeIn(),
            exit = slideOutVertically() + fadeOut()
        ) {
            viewModel.contactSuccess?.let { successMsg ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = EmeraldGreen, contentColor = Color.White),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 12.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.CheckCircle, contentDescription = "Success", tint = Color.White)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Message Sent!",
                                fontWeight = FontWeight.Bold,
                                style = MaterialTheme.typography.titleMedium
                            )
                            Spacer(modifier = Modifier.weight(1f))
                            IconButton(onClick = { viewModel.dismissContactBanner() }) {
                                Icon(Icons.Default.Close, contentDescription = "Close banner", tint = Color.White)
                            }
                        }
                        Text(
                            text = successMsg,
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(top = 8.dp)
                        )
                    }
                }
            }
        }

        // Message inquiry contact form
        GlassCard(
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Send a Message",
                style = MaterialTheme.typography.titleLarge,
                color = GoldClassic,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            // Name
            CustomTextField(
                value = viewModel.contactName,
                onValueChange = { viewModel.contactName = it },
                label = "Full Name",
                placeholder = "e.g., Saurav Rajbongshi",
                leadingIcon = { Icon(Icons.Default.Person, contentDescription = null, tint = GoldClassic) },
                testTag = "contact_name_input"
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Email
            CustomTextField(
                value = viewModel.contactEmail,
                onValueChange = { viewModel.contactEmail = it },
                label = "Email Address (Optional)",
                placeholder = "e.g., guest@randhan.com",
                leadingIcon = { Icon(Icons.Default.Email, contentDescription = null, tint = GoldClassic) },
                testTag = "contact_email_input"
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Phone
            CustomTextField(
                value = viewModel.contactPhone,
                onValueChange = { viewModel.contactPhone = it },
                label = "Phone Number",
                placeholder = "e.g., +91 60034 55516",
                leadingIcon = { Icon(Icons.Default.Phone, contentDescription = null, tint = GoldClassic) },
                testTag = "contact_phone_input"
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Message Body
            CustomTextField(
                value = viewModel.contactMessageText,
                onValueChange = { viewModel.contactMessageText = it },
                label = "Your message",
                placeholder = "Inquire about catering, birthday bookings, special catering menus...",
                singleLine = false,
                modifier = Modifier.height(120.dp),
                testTag = "contact_msg_input"
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Submit Button
            Button(
                onClick = { viewModel.submitContactMessage() },
                enabled = viewModel.contactName.isNotBlank() && viewModel.contactPhone.isNotBlank() && viewModel.contactMessageText.isNotBlank(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = GoldClassic,
                    disabledContainerColor = Color(0x33D4AF37),
                    contentColor = MatteBlack,
                    disabledContentColor = Color.White.copy(alpha = 0.5f)
                ),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .testTag("contact_submit_btn")
            ) {
                Text("Send Royal Inquiry", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // 3. Admin Feedbacks Console (Local presentation-only inbox log)
        Text(
            text = "PRESENTATION DEMO INBOX",
            style = MaterialTheme.typography.labelLarge,
            color = GoldClassic,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Active Messages Inbox Log",
            style = MaterialTheme.typography.titleLarge,
            color = Color.White,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        if (inboxMessages.isEmpty()) {
            GlassCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 48.dp)
            ) {
                Text(
                    text = "No messages sent yet. Submit the contact form above to see live updates!",
                    color = TextSecondary,
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp)
                )
            }
        } else {
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 64.dp)
            ) {
                inboxMessages.forEach { msg ->
                    InboxMessageCard(msg = msg)
                }
            }
        }
    }
}
}

@Composable
fun InboxMessageCard(msg: com.example.data.ContactMessage) {
    val dateString = try {
        val sdf = SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault())
        sdf.format(Date(msg.timestamp))
    } catch (e: Exception) {
        "Just now"
    }

    GlassCard(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = msg.name,
                    color = GoldClassic,
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = dateString,
                    color = TextSecondary.copy(alpha = 0.5f),
                    fontSize = 10.sp
                )
            }

            Text(
                text = "Phone: ${msg.phone} | Email: ${if (msg.email.isNotBlank()) msg.email else "N/A"}",
                color = TextSecondary,
                fontSize = 11.sp
            )

            Spacer(modifier = Modifier.height(4.dp))
            HorizontalDivider(color = Color(0x1AD4AF37), thickness = 1.dp)
            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = msg.message,
                color = Color.White,
                style = MaterialTheme.typography.bodyMedium,
                lineHeight = 18.sp
            )
        }
    }
}
