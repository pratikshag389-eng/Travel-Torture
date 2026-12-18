package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.ConfirmationNumber
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.BookingRecord
import com.example.data.CartItem
import com.example.data.Destination
import com.example.data.TripTortureCatalog
import com.example.data.TripsSubTab
import com.example.ui.TripTortureUiState
import com.example.ui.components.GlassCard
import com.example.ui.components.SarcasticFooter
import com.example.ui.components.SectionHeader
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
import com.example.ui.theme.TealMutedContainer
import com.example.ui.theme.VibrantCoral

@Composable
fun TripsHubScreen(
    uiState: TripTortureUiState,
    onSelectSubTab: (TripsSubTab) -> Unit,
    // Cart & Checkout
    onUpdateCartTravellers: (String, Int) -> Unit,
    onRemoveFromCart: (String) -> Unit,
    onCheckoutNameChange: (String) -> Unit,
    onCheckoutEmailChange: (String) -> Unit,
    onCheckoutPhoneChange: (String) -> Unit,
    onCheckoutDatesChange: (String) -> Unit,
    onConfirmSimulatedBooking: () -> Unit,
    // Wishlist
    onOpenDestination: (Destination) -> Unit,
    onToggleWishlist: (String) -> Unit,
    // Bookings
    onOpenBookingDetails: (BookingRecord) -> Unit,
    onRequestCancelBooking: (BookingRecord) -> Unit,
    // Cross-nav
    onNavigateExplore: () -> Unit,
    onNavigatePackages: () -> Unit,
    onNavigatePlanner: () -> Unit
) {
    val subTabs = TripsSubTab.entries
    val selectedIndex = subTabs.indexOf(uiState.tripsSubTab).coerceAtLeast(0)

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TabRow(
            selectedTabIndex = selectedIndex,
            containerColor = DeepBlueGrey,
            contentColor = OffWhite,
            indicator = { tabPositions ->
                TabRowDefaults.SecondaryIndicator(
                    modifier = Modifier.tabIndicatorOffset(tabPositions[selectedIndex]),
                    color = VibrantCoral
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 900.dp)
        ) {
            subTabs.forEach { tab ->
                val count = when (tab) {
                    TripsSubTab.CART -> uiState.cartItems.size
                    TripsSubTab.WISHLIST -> uiState.wishlistIds.size
                    TripsSubTab.BOOKINGS -> uiState.bookings.size
                }
                Tab(
                    selected = tab == uiState.tripsSubTab,
                    onClick = { onSelectSubTab(tab) },
                    text = {
                        Text(
                            text = if (count > 0) "${tab.label} ($count)" else tab.label,
                            style = MaterialTheme.typography.labelLarge
                        )
                    },
                    modifier = Modifier.testTag("trips_subtab_${tab.name.lowercase()}")
                )
            }
        }

        Box(modifier = Modifier.fillMaxSize()) {
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 860.dp)
                    .align(Alignment.TopCenter)
            ) {
                when (uiState.tripsSubTab) {
                    TripsSubTab.CART -> {
                        item(key = "cart_header") {
                            SectionHeader(
                                eyebrow = "CART & SIMULATED CHECKOUT",
                                title = "About to spend your savings? Respect.",
                                subtitle = "Adjust travellers, apply your emotional support discount, and simulate booking."
                            )
                        }
                        if (uiState.cartItems.isEmpty()) {
                            item(key = "cart_empty") {
                                EmptyCard(
                                    title = "Your cart is tragically empty.",
                                    message = "Zero packages selected. Browse packages and let's start making questionable choices.",
                                    ctaLabel = "Browse Packages",
                                    onCtaClick = onNavigatePackages
                                )
                            }
                        } else {
                            items(uiState.cartItems, key = { it.packageId }) { item ->
                                CartItemCard(
                                    item = item,
                                    onChangeTravellers = { delta -> onUpdateCartTravellers(item.packageId, delta) },
                                    onRemove = { onRemoveFromCart(item.packageId) }
                                )
                            }
                            item(key = "checkout_card") {
                                CheckoutFormCard(
                                    uiState = uiState,
                                    onNameChange = onCheckoutNameChange,
                                    onEmailChange = onCheckoutEmailChange,
                                    onPhoneChange = onCheckoutPhoneChange,
                                    onDatesChange = onCheckoutDatesChange,
                                    onConfirm = onConfirmSimulatedBooking
                                )
                            }
                        }
                    }

                    TripsSubTab.WISHLIST -> {
                        val saved = TripTortureCatalog.destinations.filter { uiState.wishlistIds.contains(it.id) }
                        item(key = "wishlist_header") {
                            SectionHeader(
                                eyebrow = "SAVED DREAMS (${saved.size})",
                                title = "The Wishlist",
                                subtitle = "Destinations you keep starring instead of actually visiting."
                            )
                        }
                        if (saved.isEmpty()) {
                            item(key = "wishlist_empty") {
                                EmptyCard(
                                    title = stringResource(R.string.wishlist_empty_roast),
                                    message = "Tap the heart on any destination in Explore to save it here.",
                                    ctaLabel = "Explore Destinations",
                                    onCtaClick = onNavigateExplore
                                )
                            }
                        } else {
                            items(saved, key = { it.id }) { dest ->
                                WishlistDestinationCard(
                                    destination = dest,
                                    onExplore = { onOpenDestination(dest) },
                                    onRemove = { onToggleWishlist(dest.id) }
                                )
                            }
                        }
                    }

                    TripsSubTab.BOOKINGS -> {
                        item(key = "bookings_header") {
                            SectionHeader(
                                eyebrow = "MY BOOKINGS (${uiState.bookings.size})",
                                title = "Simulated Hall of Fame",
                                subtitle = stringResource(R.string.simulated_disclaimer)
                            )
                        }
                        if (uiState.bookings.isEmpty()) {
                            item(key = "bookings_empty") {
                                EmptyCard(
                                    title = "No confirmed trips yet. Only dreams.",
                                    message = "Add a travel package to your cart and complete the simulated checkout.",
                                    ctaLabel = "Browse Packages",
                                    onCtaClick = onNavigatePackages
                                )
                            }
                        } else {
                            items(uiState.bookings, key = { it.referenceCode }) { booking ->
                                BookingRecordCard(
                                    booking = booking,
                                    onViewDetails = { onOpenBookingDetails(booking) },
                                    onCancel = { onRequestCancelBooking(booking) }
                                )
                            }
                        }
                    }
                }

                item(key = "trips_footer") {
                    SarcasticFooter(
                        onNavigateExplore = onNavigateExplore,
                        onNavigatePackages = onNavigatePackages,
                        onNavigatePlanner = onNavigatePlanner
                    )
                }
            }
        }
    }
}

@Composable
private fun EmptyCard(
    title: String,
    message: String,
    ctaLabel: String,
    onCtaClick: () -> Unit
) {
    GlassCard(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(28.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = Icons.Filled.FavoriteBorder,
                contentDescription = null,
                tint = MutedGold,
                modifier = Modifier.size(40.dp)
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                color = OffWhite
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = message,
                style = MaterialTheme.typography.bodyMedium,
                color = MutedGrey
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = onCtaClick,
                colors = ButtonDefaults.buttonColors(
                    containerColor = VibrantCoral,
                    contentColor = MidnightNavy
                ),
                modifier = Modifier.height(48.dp)
            ) {
                Text(ctaLabel, style = MaterialTheme.typography.labelLarge)
            }
        }
    }
}

@Composable
private fun CartItemCard(
    item: CartItem,
    onChangeTravellers: (Int) -> Unit,
    onRemove: () -> Unit
) {
    GlassCard(modifier = Modifier.fillMaxWidth().testTag("cart_item_${item.packageId}")) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = TripTortureCatalog.drawableForName(item.imageResName)),
                contentDescription = item.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(84.dp)
                    .clip(RoundedCornerShape(14.dp))
            )
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${item.destinationName.uppercase()} • ${item.days} DAYS",
                    style = MaterialTheme.typography.labelSmall,
                    color = MutedGold
                )
                Text(
                    text = item.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = OffWhite
                )
                Text(
                    text = "${TripTortureCatalog.formatInr(item.pricePerPersonInr)} / person",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MutedGrey
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = { onChangeTravellers(-1) },
                            modifier = Modifier.testTag("cart_minus_${item.packageId}")
                        ) {
                            Icon(Icons.Filled.Remove, contentDescription = "Decrease travellers", tint = VibrantCoral)
                        }
                        Text(
                            text = "${item.travellers}",
                            style = MaterialTheme.typography.titleMedium,
                            color = OffWhite
                        )
                        IconButton(
                            onClick = { onChangeTravellers(1) },
                            modifier = Modifier.testTag("cart_plus_${item.packageId}")
                        ) {
                            Icon(Icons.Filled.Add, contentDescription = "Increase travellers", tint = SoftTeal)
                        }
                    }
                    Text(
                        text = TripTortureCatalog.formatInr(item.pricePerPersonInr * item.travellers),
                        style = MaterialTheme.typography.titleMedium,
                        color = VibrantCoral
                    )
                }
            }
            IconButton(
                onClick = onRemove,
                modifier = Modifier.testTag("cart_remove_${item.packageId}")
            ) {
                Icon(Icons.Filled.DeleteOutline, contentDescription = "Remove from cart", tint = ErrorCrimson)
            }
        }
    }
}

@Composable
private fun CheckoutFormCard(
    uiState: TripTortureUiState,
    onNameChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onPhoneChange: (String) -> Unit,
    onDatesChange: (String) -> Unit,
    onConfirm: () -> Unit
) {
    GlassCard(
        modifier = Modifier.fillMaxWidth(),
        borderColor = VibrantCoral.copy(alpha = 0.65f)
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Text(
                text = "BILLING DAMAGE SUMMARY",
                style = MaterialTheme.typography.labelMedium,
                color = MutedGold
            )
            Spacer(modifier = Modifier.height(10.dp))
            SummaryLine("Subtotal (${uiState.totalCartTravellers} traveller(s))", TripTortureCatalog.formatInr(uiState.cartSubtotalInr))
            SummaryLine(uiState.cartDiscountLabel, "- ${TripTortureCatalog.formatInr(uiState.cartDiscountInr)}", SoftTeal)
            HorizontalDivider(color = GlassBorder, modifier = Modifier.padding(vertical = 10.dp))
            SummaryLine("Final Total", TripTortureCatalog.formatInr(uiState.cartFinalTotalInr), VibrantCoral, bold = true)

            Spacer(modifier = Modifier.height(18.dp))
            Text(
                text = "TRAVELLER DETAILS (SIMULATED CHECKOUT)",
                style = MaterialTheme.typography.labelMedium,
                color = MutedGold
            )
            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                value = uiState.checkoutName,
                onValueChange = onNameChange,
                label = { Text("Full Name") },
                singleLine = true,
                colors = checkoutFieldColors(),
                modifier = Modifier.fillMaxWidth().testTag("checkout_name_input")
            )
            Spacer(modifier = Modifier.height(10.dp))
            OutlinedTextField(
                value = uiState.checkoutEmail,
                onValueChange = onEmailChange,
                label = { Text("Email Address") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                singleLine = true,
                colors = checkoutFieldColors(),
                modifier = Modifier.fillMaxWidth().testTag("checkout_email_input")
            )
            Spacer(modifier = Modifier.height(10.dp))
            OutlinedTextField(
                value = uiState.checkoutPhone,
                onValueChange = onPhoneChange,
                label = { Text("Phone Number") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                singleLine = true,
                colors = checkoutFieldColors(),
                modifier = Modifier.fillMaxWidth().testTag("checkout_phone_input")
            )
            Spacer(modifier = Modifier.height(10.dp))
            OutlinedTextField(
                value = uiState.checkoutDatesNote,
                onValueChange = onDatesChange,
                label = { Text("Preferred Travel Dates") },
                singleLine = true,
                colors = checkoutFieldColors(),
                modifier = Modifier.fillMaxWidth().testTag("checkout_dates_input")
            )

            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = stringResource(R.string.simulated_disclaimer),
                style = MaterialTheme.typography.labelSmall,
                color = MutedGrey
            )
            Spacer(modifier = Modifier.height(14.dp))

            Button(
                onClick = onConfirm,
                colors = ButtonDefaults.buttonColors(
                    containerColor = VibrantCoral,
                    contentColor = MidnightNavy
                ),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("confirm_booking_button")
            ) {
                Icon(Icons.Filled.ShoppingBag, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Confirm Simulated Booking",
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    }
}

@Composable
private fun checkoutFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedContainerColor = MidnightNavy,
    unfocusedContainerColor = ElevatedCardNavy,
    focusedBorderColor = VibrantCoral,
    unfocusedBorderColor = GlassBorder,
    focusedTextColor = OffWhite,
    unfocusedTextColor = OffWhite,
    focusedLabelColor = VibrantCoral,
    unfocusedLabelColor = MutedGrey
)

@Composable
private fun SummaryLine(
    label: String,
    value: String,
    valueColor: androidx.compose.ui.graphics.Color = OffWhite,
    bold: Boolean = false
) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 3.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = if (bold) MaterialTheme.typography.titleMedium else MaterialTheme.typography.bodyMedium,
            color = if (bold) OffWhite else MutedGrey
        )
        Text(
            text = value,
            style = if (bold) MaterialTheme.typography.titleLarge else MaterialTheme.typography.labelLarge,
            color = valueColor
        )
    }
}

@Composable
private fun WishlistDestinationCard(
    destination: Destination,
    onExplore: () -> Unit,
    onRemove: () -> Unit
) {
    GlassCard(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onExplore)
            .testTag("wishlist_card_${destination.id}")
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = destination.imageResId),
                contentDescription = destination.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(84.dp)
                    .clip(RoundedCornerShape(14.dp))
            )
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = destination.region,
                    style = MaterialTheme.typography.labelSmall,
                    color = MutedGold
                )
                Text(
                    text = destination.name,
                    style = MaterialTheme.typography.titleLarge,
                    color = OffWhite
                )
                Text(
                    text = "From ${TripTortureCatalog.formatInr(destination.startingPriceInr)} • ${destination.defaultDays} Days",
                    style = MaterialTheme.typography.bodyMedium,
                    color = SoftTeal
                )
            }
            IconButton(
                onClick = onRemove,
                modifier = Modifier.testTag("wishlist_remove_${destination.id}")
            ) {
                Icon(
                    imageVector = Icons.Filled.Favorite,
                    contentDescription = "Remove ${destination.name} from wishlist",
                    tint = VibrantCoral
                )
            }
        }
    }
}

@Composable
private fun BookingRecordCard(
    booking: BookingRecord,
    onViewDetails: () -> Unit,
    onCancel: () -> Unit
) {
    val isCancelled = booking.status.contains("Cancelled", ignoreCase = true)
    val badgeColor = if (isCancelled) ErrorCrimson else SuccessMint
    val badgeContainer = if (isCancelled) CoralMutedContainer else TealMutedContainer

    GlassCard(
        modifier = Modifier.fillMaxWidth().testTag("booking_card_${booking.referenceCode}"),
        borderColor = badgeColor.copy(alpha = 0.6f)
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Filled.ConfirmationNumber,
                        contentDescription = null,
                        tint = MutedGold,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = booking.referenceCode,
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                        color = MutedGold
                    )
                }
                Surface(
                    shape = RoundedCornerShape(50),
                    color = badgeContainer,
                    border = BorderStroke(1.dp, badgeColor.copy(alpha = 0.7f))
                ) {
                    Text(
                        text = booking.status,
                        style = MaterialTheme.typography.labelSmall,
                        color = badgeColor,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = booking.destinationSummary,
                style = MaterialTheme.typography.headlineMedium,
                color = OffWhite
            )
            Text(
                text = "${booking.travelDatesSummary} • ${booking.travellers} traveller(s)",
                style = MaterialTheme.typography.bodyMedium,
                color = MutedGrey
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = booking.sarcasticNote,
                style = MaterialTheme.typography.bodyMedium,
                color = SoftTeal
            )

            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("SIMULATED TOTAL", style = MaterialTheme.typography.labelSmall, color = MutedGrey)
                    Text(
                        text = TripTortureCatalog.formatInr(booking.totalAmountInr),
                        style = MaterialTheme.typography.titleLarge,
                        color = VibrantCoral
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(
                        onClick = onViewDetails,
                        border = BorderStroke(1.dp, GlassBorder),
                        modifier = Modifier.height(48.dp)
                    ) {
                        Text("Details", color = OffWhite)
                    }
                    if (!isCancelled) {
                        OutlinedButton(
                            onClick = onCancel,
                            border = BorderStroke(1.dp, ErrorCrimson.copy(alpha = 0.7f)),
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("cancel_booking_${booking.referenceCode}")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Cancel,
                                contentDescription = null,
                                tint = ErrorCrimson,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Cancel", color = ErrorCrimson)
                        }
                    }
                }
            }
        }
    }
}
