package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddLocationAlt
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Luggage
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.ItineraryItem
import com.example.data.TripTortureCatalog
import com.example.ui.TripTortureUiState
import com.example.ui.components.GlassCard
import com.example.ui.components.SarcasticFooter
import com.example.ui.components.SectionHeader
import com.example.ui.theme.ElevatedCardNavy
import com.example.ui.theme.ErrorCrimson
import com.example.ui.theme.GlassBorder
import com.example.ui.theme.MidnightNavy
import com.example.ui.theme.MutedGold
import com.example.ui.theme.MutedGrey
import com.example.ui.theme.OffWhite
import com.example.ui.theme.SoftTeal
import com.example.ui.theme.VibrantCoral

@Composable
fun ItineraryScreen(
    uiState: TripTortureUiState,
    onAddNewTrip: () -> Unit,
    onEditItem: (ItineraryItem) -> Unit,
    onRemoveItem: (String) -> Unit,
    onSendToCart: (ItineraryItem) -> Unit,
    onNavigateExplore: () -> Unit,
    onNavigatePackages: () -> Unit
) {
    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 860.dp)
                .align(Alignment.TopCenter)
        ) {
            item(key = "itinerary_header") {
                SectionHeader(
                    eyebrow = "MY ITINERARY (${uiState.itineraryItems.size})",
                    title = "Proof you actually planned something",
                    subtitle = "Updates automatically whenever you edit dates or crew count."
                )
            }

            item(key = "itinerary_summary") {
                GlassCard(
                    modifier = Modifier.fillMaxWidth(),
                    borderColor = MutedGold.copy(alpha = 0.6f)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "TOTAL PLANNED DAMAGE",
                                style = MaterialTheme.typography.labelSmall,
                                color = MutedGold
                            )
                            Text(
                                text = TripTortureCatalog.formatInr(uiState.itineraryTotalInr),
                                style = MaterialTheme.typography.displaySmall,
                                color = VibrantCoral
                            )
                            Text(
                                text = "${uiState.itineraryItems.size} destination(s) queued",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MutedGrey
                            )
                        }
                        Button(
                            onClick = onAddNewTrip,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = SoftTeal,
                                contentColor = MidnightNavy
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("itinerary_add_destination_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.AddLocationAlt,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Add Trip", style = MaterialTheme.typography.labelLarge)
                        }
                    }
                }
            }

            if (uiState.itineraryItems.isEmpty()) {
                item(key = "itinerary_empty") {
                    GlassCard(modifier = Modifier.fillMaxWidth()) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(28.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Luggage,
                                contentDescription = null,
                                tint = MutedGold,
                                modifier = Modifier.size(44.dp)
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = "परत घरी बसणार? काय उपयोग मग!",
                                style = MaterialTheme.typography.titleLarge,
                                color = OffWhite
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "Your itinerary is empty. Use Trip Planner to build a plan and stop making excuses.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MutedGrey
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            Button(
                                onClick = onAddNewTrip,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = VibrantCoral,
                                    contentColor = MidnightNavy
                                ),
                                modifier = Modifier.height(48.dp)
                            ) {
                                Text("Open Trip Planner", style = MaterialTheme.typography.labelLarge)
                            }
                        }
                    }
                }
            } else {
                items(
                    items = uiState.itineraryItems,
                    key = { it.id }
                ) { item ->
                    ItineraryItemCard(
                        item = item,
                        onEdit = { onEditItem(item) },
                        onRemove = { onRemoveItem(item.id) },
                        onSendToCart = { onSendToCart(item) }
                    )
                }
            }

            item(key = "itinerary_footer") {
                SarcasticFooter(
                    onNavigateExplore = onNavigateExplore,
                    onNavigatePackages = onNavigatePackages,
                    onNavigatePlanner = onAddNewTrip
                )
            }
        }
    }
}

@Composable
private fun ItineraryItemCard(
    item: ItineraryItem,
    onEdit: () -> Unit,
    onRemove: () -> Unit,
    onSendToCart: () -> Unit
) {
    GlassCard(modifier = Modifier.fillMaxWidth().testTag("itinerary_card_${item.destinationId}")) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "${item.travelType.uppercase()} • ${item.accommodationTier.uppercase()}",
                        style = MaterialTheme.typography.labelSmall,
                        color = SoftTeal
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = item.destinationName,
                        style = MaterialTheme.typography.headlineMedium,
                        color = OffWhite
                    )
                    Text(
                        text = "${item.departureDate} → ${item.returnDate} • ${item.travellers} traveller(s)",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MutedGold
                    )
                }
                Row {
                    IconButton(onClick = onEdit, modifier = Modifier.testTag("itinerary_edit_${item.id}")) {
                        Icon(
                            imageVector = Icons.Filled.Edit,
                            contentDescription = "Edit itinerary item",
                            tint = SoftTeal
                        )
                    }
                    IconButton(onClick = onRemove, modifier = Modifier.testTag("itinerary_remove_${item.id}")) {
                        Icon(
                            imageVector = Icons.Filled.DeleteOutline,
                            contentDescription = "Remove itinerary item",
                            tint = ErrorCrimson
                        )
                    }
                }
            }

            item.linkedPackageTitle?.let { pkgTitle ->
                Spacer(modifier = Modifier.height(8.dp))
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = ElevatedCardNavy,
                    border = BorderStroke(1.dp, GlassBorder)
                ) {
                    Text(
                        text = "Matched Package: $pkgTitle",
                        style = MaterialTheme.typography.labelMedium,
                        color = OffWhite,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    )
                }
            }

            if (item.notes.isNotBlank()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = item.notes,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MutedGrey
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "ESTIMATED COST",
                        style = MaterialTheme.typography.labelSmall,
                        color = MutedGrey
                    )
                    Text(
                        text = TripTortureCatalog.formatInr(item.estimatedTotalInr),
                        style = MaterialTheme.typography.titleLarge,
                        color = VibrantCoral
                    )
                }

                OutlinedButton(
                    onClick = onSendToCart,
                    border = BorderStroke(1.dp, VibrantCoral),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.height(48.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.ShoppingBag,
                        contentDescription = null,
                        tint = VibrantCoral,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Book Package", color = OffWhite)
                }
            }
        }
    }
}
