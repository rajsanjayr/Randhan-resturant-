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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.Reservation
import com.example.ui.components.CustomTextField
import com.example.ui.components.GlassCard
import com.example.ui.components.AtmosphericBackground
import com.example.ui.theme.EmeraldGreen
import com.example.ui.theme.GoldClassic
import com.example.ui.theme.MatteBlack
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.viewmodel.RandhanViewModel

@Composable
fun BookTableScreen(
    viewModel: RandhanViewModel,
    scrollState: ScrollState
) {
    // Collect reservations from Room
    val reservationList by viewModel.reservations.collectAsState()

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

        // Screen Header
        Text(
            text = "TABLE RESERVATION",
            style = MaterialTheme.typography.labelLarge,
            color = GoldClassic,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Reserve Your Experience",
            style = MaterialTheme.typography.displayMedium,
            color = Color.White,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Experience authentic slow-cooked royal delicacies under the starry Assam sky.",
            style = MaterialTheme.typography.bodyMedium,
            color = TextSecondary,
            modifier = Modifier.padding(top = 4.dp, bottom = 16.dp)
        )

        // Success Alert
        AnimatedVisibility(
            visible = viewModel.reservationSuccess != null,
            enter = slideInVertically() + fadeIn(),
            exit = slideOutVertically() + fadeOut()
        ) {
            viewModel.reservationSuccess?.let { successMsg ->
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
                                text = "Booking Confirmed!",
                                fontWeight = FontWeight.Bold,
                                style = MaterialTheme.typography.titleMedium
                            )
                            Spacer(modifier = Modifier.weight(1f))
                            IconButton(onClick = { viewModel.dismissReservationBanner() }) {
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

        // Reservation Form Card
        GlassCard(
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Guest Details",
                style = MaterialTheme.typography.titleLarge,
                color = GoldClassic,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            // Full Name Input
            CustomTextField(
                value = viewModel.reserveName,
                onValueChange = { viewModel.reserveName = it },
                label = "Full Name",
                placeholder = "e.g., Saurav Rajbongshi",
                leadingIcon = { Icon(Icons.Default.Person, contentDescription = null, tint = GoldClassic) },
                testTag = "reserve_name_input"
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Phone Input
            CustomTextField(
                value = viewModel.reservePhone,
                onValueChange = { viewModel.reservePhone = it },
                label = "Phone Number",
                placeholder = "e.g., +91 60034 55516",
                leadingIcon = { Icon(Icons.Default.Phone, contentDescription = null, tint = GoldClassic) },
                testTag = "reserve_phone_input"
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Guest Count Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Groups, contentDescription = null, tint = GoldClassic)
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = "Guests: ${viewModel.reserveGuests}",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )

                // Simple increment/decrement
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    IconButton(
                        onClick = {
                            val count = (viewModel.reserveGuests.toIntOrNull() ?: 2) - 1
                            if (count >= 1) viewModel.reserveGuests = count.toString()
                        },
                        modifier = Modifier.size(36.dp)
                    ) {
                        Icon(Icons.Default.RemoveCircleOutline, contentDescription = "Decrease", tint = GoldClassic)
                    }
                    IconButton(
                        onClick = {
                            val count = (viewModel.reserveGuests.toIntOrNull() ?: 2) + 1
                            if (count <= 15) viewModel.reserveGuests = count.toString()
                        },
                        modifier = Modifier.size(36.dp)
                    ) {
                        Icon(Icons.Default.AddCircleOutline, contentDescription = "Increase", tint = GoldClassic)
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Date and Time inputs
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                CustomTextField(
                    value = viewModel.reserveDate,
                    onValueChange = { viewModel.reserveDate = it },
                    label = "Date",
                    placeholder = "e.g., 12 July 2026",
                    leadingIcon = { Icon(Icons.Default.CalendarToday, contentDescription = null, tint = GoldClassic) },
                    modifier = Modifier.weight(1f),
                    testTag = "reserve_date_input"
                )

                CustomTextField(
                    value = viewModel.reserveTime,
                    onValueChange = { viewModel.reserveTime = it },
                    label = "Time",
                    placeholder = "e.g., 7:30 PM",
                    leadingIcon = { Icon(Icons.Default.Schedule, contentDescription = null, tint = GoldClassic) },
                    modifier = Modifier.weight(1f),
                    testTag = "reserve_time_input"
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Notes / Dietary considerations
            CustomTextField(
                value = viewModel.reserveNotes,
                onValueChange = { viewModel.reserveNotes = it },
                label = "Special Notes / Dietary Requests",
                placeholder = "e.g., Prefers non-spicy, celebrating anniversary",
                singleLine = false,
                modifier = Modifier.height(80.dp),
                testTag = "reserve_notes_input"
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Submit Button
            Button(
                onClick = { viewModel.submitReservation() },
                enabled = viewModel.reserveName.isNotBlank() && viewModel.reservePhone.isNotBlank() && 
                          viewModel.reserveDate.isNotBlank() && viewModel.reserveTime.isNotBlank(),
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
                    .testTag("reserve_confirm_btn")
            ) {
                Text("Confirm Royal Reservation", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Live Booking History Section
        Text(
            text = "YOUR ACTIVE RESERVATIONS",
            style = MaterialTheme.typography.labelLarge,
            color = GoldClassic,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Booking History & Details",
            style = MaterialTheme.typography.titleLarge,
            color = Color.White,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        if (reservationList.isEmpty()) {
            GlassCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 48.dp)
            ) {
                Text(
                    text = "No active reservations found. Make your first booking above!",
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
                reservationList.forEach { booking ->
                    BookingHistoryCard(booking = booking, onCancel = { viewModel.deleteReservation(booking.id) })
                }
            }
        }
    }
}
}

@Composable
fun BookingHistoryCard(
    booking: Reservation,
    onCancel: () -> Unit
) {
    GlassCard(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("booking_card_${booking.id}")
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = booking.name,
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
                
                // Cancel button
                IconButton(
                    onClick = onCancel,
                    modifier = Modifier.size(32.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Cancel booking",
                        tint = MaterialTheme.colorScheme.error,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            HorizontalDivider(color = Color(0x1AD4AF37), thickness = 1.dp)

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Groups, contentDescription = null, tint = GoldClassic, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = "${booking.guestCount} Guests", color = TextSecondary, fontSize = 12.sp)
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.CalendarToday, contentDescription = null, tint = GoldClassic, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = booking.date, color = TextSecondary, fontSize = 12.sp)
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Schedule, contentDescription = null, tint = GoldClassic, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = booking.time, color = TextSecondary, fontSize = 12.sp)
                }
            }

            if (booking.notes.isNotBlank()) {
                Text(
                    text = "Notes: ${booking.notes}",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary.copy(alpha = 0.8f),
                    fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
                )
            }
        }
    }
}
