package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Casino
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.R
import com.example.data.BookingRecord
import com.example.data.Destination
import com.example.data.ItineraryItem
import com.example.data.TravelPackage
import com.example.data.TripTortureCatalog
import com.example.ui.theme.CoralMutedContainer
import com.example.ui.theme.DeepBlueGrey
import com.example.ui.theme.ElevatedCardNavy
import com.example.ui.theme.ErrorCrimson
import com.example.ui.theme.GlassBorder
import com.example.ui.theme.MidnightNavy
import com.example.ui.theme.MutedGold
import com.example.ui.theme.MutedGrey
import com.example.ui.theme.OffWhite
import com.example.ui.theme.SoftTeal
import com.example.ui.theme.SuccessMint
import com.example.ui.theme.VibrantCoral

@Composable
fun DestinationDetailsModal(
    destination: Destination,
    isWishlisted: Boolean,
    onDismiss: () -> Unit,
    onToggleWishlist: () -> Unit,
    onPlanCustomTrip: () -> Unit,
    onBookPackage: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = MaterialTheme.shapes.extraLarge,
            color = DeepBlueGrey,
            border = BorderStroke(1.dp, GlassBorder),
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(max = 640.dp)
                .testTag("destination_details_modal")
        ) {
            Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(190.dp)
                ) {
                    Image(
                        painter = painterResource(id = destination.imageResId),
                        contentDescription = destination.name,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxWidth().height(190.dp)
                    )
                    Box(
                        modifier = Modifier
                            .matchParentSize()
                            .background(
                                Brush.verticalGradient(
                                    listOf(Color.Transparent, DeepBlueGrey)
                                )
                            )
                    )
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(8.dp)
                            .background(MidnightNavy.copy(alpha = 0.7f), RoundedCornerShape(50))
                    ) {
                        Icon(Icons.Filled.Close, contentDescription = "Close details", tint = OffWhite)
                    }
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(16.dp)
                    ) {
                        Text(destination.region, style = MaterialTheme.typography.labelSmall, color = MutedGold)
                        Text(destination.name, style = MaterialTheme.typography.displaySmall, color = OffWhite)
                    }
                }

                Column(modifier = Modifier.padding(18.dp)) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = CoralMutedContainer,
                        border = BorderStroke(1.dp, VibrantCoral.copy(alpha = 0.5f))
                    ) {
                        Text(
                            text = "“${destination.sarcasticRoast}”",
                            style = MaterialTheme.typography.bodyMedium,
                            color = OffWhite,
                            modifier = Modifier.padding(12.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                    Text(destination.fullDescription, style = MaterialTheme.typography.bodyMedium, color = OffWhite.copy(alpha = 0.9f))

                    Spacer(modifier = Modifier.height(14.dp))
                    Text("TOP ATTRACTIONS", style = MaterialTheme.typography.labelMedium, color = MutedGold)
                    Spacer(modifier = Modifier.height(6.dp))
                    destination.attractions.forEach { spot ->
                        Text("• $spot", style = MaterialTheme.typography.bodyMedium, color = MutedGrey)
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                    Text("SUGGESTED ACTIVITIES", style = MaterialTheme.typography.labelMedium, color = SoftTeal)
                    Spacer(modifier = Modifier.height(6.dp))
                    destination.suggestedActivities.forEach { act ->
                        Text("• $act", style = MaterialTheme.typography.bodyMedium, color = OffWhite)
                    }

                    Spacer(modifier = Modifier.height(14.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text("PACKAGES FROM", style = MaterialTheme.typography.labelSmall, color = MutedGrey)
                            Text(
                                text = "${TripTortureCatalog.formatInr(destination.startingPriceInr)} • ${destination.defaultDays} Days",
                                style = MaterialTheme.typography.titleMedium,
                                color = VibrantCoral
                            )
                        }
                        IconButton(onClick = onToggleWishlist) {
                            Icon(
                                imageVector = if (isWishlisted) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                                contentDescription = "Toggle wishlist",
                                tint = if (isWishlisted) VibrantCoral else OffWhite
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                        OutlinedButton(
                            onClick = onPlanCustomTrip,
                            border = BorderStroke(1.dp, SoftTeal),
                            modifier = Modifier.weight(1f).height(48.dp)
                        ) {
                            Text("Plan Trip", color = SoftTeal)
                        }
                        Button(
                            onClick = onBookPackage,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = VibrantCoral,
                                contentColor = MidnightNavy
                            ),
                            modifier = Modifier.weight(1f).height(48.dp)
                        ) {
                            Text("Add to Cart")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PackageDetailsModal(
    pkg: TravelPackage,
    onDismiss: () -> Unit,
    onBookNow: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = MaterialTheme.shapes.extraLarge,
            color = DeepBlueGrey,
            border = BorderStroke(1.dp, GlassBorder),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(pkg.category.label.uppercase(), style = MaterialTheme.typography.labelMedium, color = MutedGold)
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Filled.Close, contentDescription = "Close", tint = OffWhite)
                    }
                }
                Text(pkg.title, style = MaterialTheme.typography.headlineMedium, color = OffWhite)
                Spacer(modifier = Modifier.height(6.dp))
                Text("“${pkg.sarcasticTagline}”", style = MaterialTheme.typography.bodyMedium, color = SoftTeal)
                Spacer(modifier = Modifier.height(14.dp))
                Text("Destination: ${pkg.destinationName} (${pkg.days} Days)", style = MaterialTheme.typography.bodyMedium, color = OffWhite)
                Text("Stay: ${pkg.hotelCategory}", style = MaterialTheme.typography.bodyMedium, color = MutedGrey)
                Text("Transport: ${pkg.transportInfo}", style = MaterialTheme.typography.bodyMedium, color = MutedGrey)
                Spacer(modifier = Modifier.height(10.dp))
                Text("INCLUDED ACTIVITIES", style = MaterialTheme.typography.labelMedium, color = MutedGold)
                pkg.activities.forEach { act ->
                    Text("• $act", style = MaterialTheme.typography.bodyMedium, color = OffWhite)
                }
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${TripTortureCatalog.formatInr(pkg.pricePerPersonInr)} / person",
                        style = MaterialTheme.typography.titleLarge,
                        color = VibrantCoral
                    )
                    Button(
                        onClick = onBookNow,
                        colors = ButtonDefaults.buttonColors(containerColor = VibrantCoral, contentColor = MidnightNavy),
                        modifier = Modifier.height(48.dp)
                    ) {
                        Icon(Icons.Filled.ShoppingBag, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Add to Cart")
                    }
                }
            }
        }
    }
}

@Composable
fun SurpriseDestinationModal(
    destination: Destination,
    message: String,
    isWishlisted: Boolean,
    onDismiss: () -> Unit,
    onExplore: () -> Unit,
    onToggleWishlist: () -> Unit,
    onSpinAgain: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = MaterialTheme.shapes.extraLarge,
            color = DeepBlueGrey,
            border = BorderStroke(1.5.dp, MutedGold),
            modifier = Modifier.fillMaxWidth().testTag("surprise_modal")
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.Casino, contentDescription = null, tint = MutedGold)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("DESTINY HAS SPOKEN", style = MaterialTheme.typography.labelMedium, color = MutedGold)
                }
                Spacer(modifier = Modifier.height(10.dp))
                Image(
                    painter = painterResource(id = destination.imageResId),
                    contentDescription = destination.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp)
                        .clip(RoundedCornerShape(16.dp))
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(destination.name, style = MaterialTheme.typography.displaySmall, color = OffWhite)
                Text(message, style = MaterialTheme.typography.bodyMedium, color = SoftTeal)
                Spacer(modifier = Modifier.height(14.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                    OutlinedButton(
                        onClick = onToggleWishlist,
                        border = BorderStroke(1.dp, GlassBorder),
                        modifier = Modifier.weight(1f).height(48.dp)
                    ) {
                        Icon(
                            imageVector = if (isWishlisted) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                            contentDescription = null,
                            tint = VibrantCoral,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(if (isWishlisted) "Saved" else "Wishlist", color = OffWhite)
                    }
                    Button(
                        onClick = onExplore,
                        colors = ButtonDefaults.buttonColors(containerColor = VibrantCoral, contentColor = MidnightNavy),
                        modifier = Modifier.weight(1f).height(48.dp)
                    ) {
                        Icon(Icons.Filled.Explore, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Explore")
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    TextButton(onClick = onSpinAgain) { Text("Spin Again", color = MutedGold) }
                    TextButton(onClick = onDismiss) { Text("Close", color = MutedGrey) }
                }
            }
        }
    }
}

@Composable
fun EditItineraryDialog(
    item: ItineraryItem,
    onDismiss: () -> Unit,
    onSave: (String, String, Int, String) -> Unit
) {
    var departure by remember(item.id) { mutableStateOf(item.departureDate) }
    var ret by remember(item.id) { mutableStateOf(item.returnDate) }
    var travellers by remember(item.id) { mutableIntStateOf(item.travellers) }
    var notes by remember(item.id) { mutableStateOf(item.notes) }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = DeepBlueGrey,
        title = { Text("Edit ${item.destinationName}", color = OffWhite) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = departure,
                    onValueChange = { departure = it },
                    label = { Text("Departure Date") },
                    singleLine = true
                )
                OutlinedTextField(
                    value = ret,
                    onValueChange = { ret = it },
                    label = { Text("Return Date") },
                    singleLine = true
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Travellers", color = OffWhite)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = { travellers = (travellers - 1).coerceAtLeast(1) }) {
                            Icon(Icons.Filled.Remove, contentDescription = "Decrease", tint = VibrantCoral)
                        }
                        Text("$travellers", color = OffWhite)
                        IconButton(onClick = { travellers = (travellers + 1).coerceAtMost(20) }) {
                            Icon(Icons.Filled.Add, contentDescription = "Increase", tint = SoftTeal)
                        }
                    }
                }
                OutlinedTextField(
                    value = notes,
                    onValueChange = { notes = it },
                    label = { Text("Trip Notes") }
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { onSave(departure, ret, travellers, notes) },
                colors = ButtonDefaults.buttonColors(containerColor = VibrantCoral, contentColor = MidnightNavy)
            ) { Text("Save") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel", color = MutedGrey) }
        }
    )
}

@Composable
fun ExitIntentionDialog(
    onContinuePlanning: () -> Unit,
    onLeaveAnyway: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onContinuePlanning,
        containerColor = DeepBlueGrey,
        title = {
            Text("Leaving already? Your vacation hasn't even started.", color = MutedGold)
        },
        text = {
            Text(
                "You have unsaved trip-planning edits. Are you actually going to abandon your dreams and go back to work?",
                color = OffWhite
            )
        },
        confirmButton = {
            Button(
                onClick = onContinuePlanning,
                colors = ButtonDefaults.buttonColors(containerColor = VibrantCoral, contentColor = MidnightNavy)
            ) { Text("Keep Planning") }
        },
        dismissButton = {
            TextButton(onClick = onLeaveAnyway) { Text("Leave Anyway", color = MutedGrey) }
        }
    )
}

@Composable
fun BookingConfirmationModal(
    booking: BookingRecord,
    onDismiss: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = MaterialTheme.shapes.extraLarge,
            color = DeepBlueGrey,
            border = BorderStroke(1.5.dp, SuccessMint),
            modifier = Modifier.fillMaxWidth().testTag("booking_confirmation_modal")
        ) {
            Column(modifier = Modifier.padding(22.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = SuccessMint, modifier = Modifier.size(28.dp))
                    Spacer(modifier = Modifier.width(10.dp))
                    Text("SIMULATED BOOKING CONFIRMED", style = MaterialTheme.typography.labelMedium, color = SuccessMint)
                }
                Spacer(modifier = Modifier.height(12.dp))
                Text("Booking confirmed! आता फिरायला जा, काम नंतर कर.", style = MaterialTheme.typography.headlineMedium, color = OffWhite)
                Spacer(modifier = Modifier.height(6.dp))
                Text(booking.sarcasticNote, style = MaterialTheme.typography.bodyMedium, color = SoftTeal)
                Spacer(modifier = Modifier.height(14.dp))
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = ElevatedCardNavy,
                    border = BorderStroke(1.dp, GlassBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("Reference: ${booking.referenceCode}", style = MaterialTheme.typography.titleMedium, color = MutedGold)
                        Text("Destination: ${booking.destinationSummary}", style = MaterialTheme.typography.bodyMedium, color = OffWhite)
                        Text("Dates: ${booking.travelDatesSummary}", style = MaterialTheme.typography.bodyMedium, color = OffWhite)
                        Text("Travellers: ${booking.travellers}", style = MaterialTheme.typography.bodyMedium, color = MutedGrey)
                        HorizontalDivider(color = GlassBorder, modifier = Modifier.padding(vertical = 6.dp))
                        Text(
                            "Total: ${TripTortureCatalog.formatInr(booking.totalAmountInr)}",
                            style = MaterialTheme.typography.titleLarge,
                            color = VibrantCoral
                        )
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
                Text(stringResource(R.string.simulated_disclaimer), style = MaterialTheme.typography.labelSmall, color = MutedGrey)
                Spacer(modifier = Modifier.height(14.dp))
                Button(
                    onClick = onDismiss,
                    colors = ButtonDefaults.buttonColors(containerColor = VibrantCoral, contentColor = MidnightNavy),
                    modifier = Modifier.fillMaxWidth().height(48.dp)
                ) {
                    Text("View in My Bookings")
                }
            }
        }
    }
}

@Composable
fun BookingDetailsDialog(
    booking: BookingRecord,
    onDismiss: () -> Unit,
    onCancelBooking: () -> Unit
) {
    val isCancelled = booking.status.contains("Cancelled", ignoreCase = true)
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = DeepBlueGrey,
        title = { Text("Booking ${booking.referenceCode}", color = MutedGold) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("Traveller: ${booking.fullName}", color = OffWhite)
                Text("Email: ${booking.email}", color = MutedGrey)
                Text("Phone: ${booking.phone}", color = MutedGrey)
                Text("Destination: ${booking.destinationSummary}", color = OffWhite)
                Text("Dates: ${booking.travelDatesSummary}", color = OffWhite)
                Text("Status: ${booking.status}", color = SoftTeal)
                Text("Total: ${TripTortureCatalog.formatInr(booking.totalAmountInr)}", color = VibrantCoral)
                Spacer(modifier = Modifier.height(4.dp))
                Text(stringResource(R.string.simulated_disclaimer), style = MaterialTheme.typography.labelSmall, color = MutedGrey)
            }
        },
        confirmButton = {
            Button(
                onClick = onDismiss,
                colors = ButtonDefaults.buttonColors(containerColor = SoftTeal, contentColor = MidnightNavy)
            ) { Text("Done") }
        },
        dismissButton = {
            if (!isCancelled) {
                TextButton(onClick = onCancelBooking) { Text("Cancel Booking", color = ErrorCrimson) }
            }
        }
    )
}

@Composable
fun CancelBookingConfirmDialog(
    booking: BookingRecord,
    onDismiss: () -> Unit,
    onConfirmCancel: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = DeepBlueGrey,
        title = { Text("Getting cold feet?", color = ErrorCrimson) },
        text = {
            Text(
                "Cancel simulated booking ${booking.referenceCode} (${booking.destinationSummary})? Your group chat will judge you.",
                color = OffWhite
            )
        },
        confirmButton = {
            Button(
                onClick = onConfirmCancel,
                colors = ButtonDefaults.buttonColors(containerColor = ErrorCrimson, contentColor = MidnightNavy)
            ) { Text("Yes, Cancel It") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Keep Trip", color = SoftTeal) }
        }
    )
}
