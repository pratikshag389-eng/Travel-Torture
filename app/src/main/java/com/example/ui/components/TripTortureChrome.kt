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
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FlightTakeoff
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.SarcasticToast
import com.example.data.ToastTone
import com.example.ui.theme.CoralMutedContainer
import com.example.ui.theme.DeepBlueGrey
import com.example.ui.theme.ElevatedCardNavy
import com.example.ui.theme.ErrorCrimson
import com.example.ui.theme.GlassBorder
import com.example.ui.theme.GoldMutedContainer
import com.example.ui.theme.MidnightNavy
import com.example.ui.theme.MutedGold
import com.example.ui.theme.MutedGrey
import com.example.ui.theme.OffWhite
import com.example.ui.theme.ScrimDark
import com.example.ui.theme.SoftTeal
import com.example.ui.theme.SuccessMint
import com.example.ui.theme.VibrantCoral

@Composable
fun TripTortureTopBar(
    tagline: String,
    wishlistCount: Int,
    cartCount: Int,
    bookingsCount: Int,
    onLogoClick: () -> Unit,
    onWishlistClick: () -> Unit,
    onCartClick: () -> Unit,
    onBookingsClick: () -> Unit
) {
    Surface(
        color = MidnightNavy.copy(alpha = 0.96f),
        border = BorderStroke(1.dp, GlassBorder.copy(alpha = 0.55f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .clickable(onClick = onLogoClick)
                        .padding(end = 8.dp, top = 4.dp, bottom = 4.dp)
                        .testTag("top_bar_logo")
                ) {
                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(
                                Brush.linearGradient(
                                    colors = listOf(VibrantCoral, MutedGold)
                                )
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.FlightTakeoff,
                            contentDescription = "Trip Torture Logo",
                            tint = MidnightNavy,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = "TRIP TORTURE",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.ExtraBold
                            ),
                            color = OffWhite,
                            maxLines = 1
                        )
                        Text(
                            text = tagline,
                            style = MaterialTheme.typography.labelSmall,
                            color = MutedGold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    BadgedTopIcon(
                        count = wishlistCount,
                        contentDescription = "Open Wishlist",
                        testTag = "nav_wishlist_button",
                        badgeColor = VibrantCoral,
                        onClick = onWishlistClick
                    ) {
                        Icon(
                            imageVector = if (wishlistCount > 0) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                            contentDescription = null,
                            tint = if (wishlistCount > 0) VibrantCoral else OffWhite,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    BadgedTopIcon(
                        count = bookingsCount,
                        contentDescription = "Open My Bookings",
                        testTag = "nav_bookings_button",
                        badgeColor = SoftTeal,
                        onClick = onBookingsClick
                    ) {
                        Icon(
                            imageVector = Icons.Filled.ReceiptLong,
                            contentDescription = null,
                            tint = OffWhite,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    BadgedTopIcon(
                        count = cartCount,
                        contentDescription = "Open Cart",
                        testTag = "nav_cart_button",
                        badgeColor = VibrantCoral,
                        onClick = onCartClick
                    ) {
                        Icon(
                            imageVector = Icons.Filled.ShoppingBag,
                            contentDescription = null,
                            tint = if (cartCount > 0) MutedGold else OffWhite,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun BadgedTopIcon(
    count: Int,
    contentDescription: String,
    testTag: String,
    badgeColor: Color,
    onClick: () -> Unit,
    icon: @Composable () -> Unit
) {
    Box(contentAlignment = Alignment.Center) {
        IconButton(
            onClick = onClick,
            modifier = Modifier.testTag(testTag)
        ) {
            icon()
        }
        if (count > 0) {
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 6.dp, end = 6.dp)
                    .size(16.dp)
                    .clip(CircleShape)
                    .background(badgeColor),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (count > 9) "9+" else count.toString(),
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = MidnightNavy
                )
            }
        }
    }
}

@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    borderColor: Color = GlassBorder,
    containerColor: Color = DeepBlueGrey.copy(alpha = 0.88f),
    content: @Composable ColumnScope.() -> Unit
) {
    Surface(
        modifier = modifier,
        shape = MaterialTheme.shapes.large,
        color = containerColor,
        border = BorderStroke(1.dp, borderColor.copy(alpha = 0.7f)),
        tonalElevation = 4.dp
    ) {
        Column(content = content)
    }
}

@Composable
fun SectionHeader(
    eyebrow: String,
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = eyebrow.uppercase(),
            style = MaterialTheme.typography.labelMedium,
            color = VibrantCoral
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.displaySmall,
            color = OffWhite
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodyMedium,
            color = MutedGrey
        )
    }
}

@Composable
fun SarcasticToastBanner(
    toast: SarcasticToast?,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    AnimatedVisibility(
        visible = toast != null,
        enter = slideInVertically(initialOffsetY = { -it }) + fadeIn(),
        exit = slideOutVertically(targetOffsetY = { -it }) + fadeOut(),
        modifier = modifier
    ) {
        toast?.let { active ->
            val (accent, container) = when (active.tone) {
                ToastTone.SUCCESS -> SuccessMint to ElevatedCardNavy
                ToastTone.ERROR -> ErrorCrimson to CoralMutedContainer
                ToastTone.INFO -> SoftTeal to ElevatedCardNavy
                ToastTone.ROAST -> MutedGold to GoldMutedContainer
            }
            val icon = when (active.tone) {
                ToastTone.SUCCESS -> Icons.Filled.CheckCircle
                ToastTone.ERROR -> Icons.Filled.ErrorOutline
                else -> Icons.Filled.AutoAwesome
            }
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = container.copy(alpha = 0.97f),
                border = BorderStroke(1.dp, accent.copy(alpha = 0.8f)),
                shadowElevation = 10.dp,
                modifier = Modifier
                    .widthIn(max = 560.dp)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .testTag("sarcastic_toast")
            ) {
                Row(
                    modifier = Modifier.padding(start = 14.dp, top = 8.dp, bottom = 8.dp, end = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = accent,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = active.message,
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                        color = OffWhite,
                        modifier = Modifier.weight(1f)
                    )
                    IconButton(onClick = onDismiss) {
                        Icon(
                            imageVector = Icons.Filled.Close,
                            contentDescription = "Dismiss notification",
                            tint = MutedGrey,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun DramaticLoadingOverlay(message: String?) {
    if (message == null) return
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(ScrimDark)
            .clickable(enabled = true, onClick = {}),
        contentAlignment = Alignment.Center
    ) {
        Surface(
            shape = MaterialTheme.shapes.large,
            color = DeepBlueGrey,
            border = BorderStroke(1.dp, MutedGold.copy(alpha = 0.7f)),
            modifier = Modifier
                .padding(24.dp)
                .widthIn(max = 360.dp)
        ) {
            Column(
                modifier = Modifier.padding(28.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                CircularProgressIndicator(
                    color = VibrantCoral,
                    trackColor = GlassBorder,
                    strokeWidth = 3.dp,
                    modifier = Modifier.size(44.dp)
                )
                Spacer(modifier = Modifier.height(18.dp))
                Text(
                    text = "PLEASE HOLD YOUR BREATH",
                    style = MaterialTheme.typography.labelMedium,
                    color = MutedGold
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = message,
                    style = MaterialTheme.typography.titleMedium,
                    color = OffWhite
                )
            }
        }
    }
}

@Composable
fun SarcasticFooter(
    onNavigateExplore: () -> Unit,
    onNavigatePackages: () -> Unit,
    onNavigatePlanner: () -> Unit,
    modifier: Modifier = Modifier
) {
    GlassCard(
        modifier = modifier.fillMaxWidth(),
        containerColor = MidnightNavy.copy(alpha = 0.9f),
        borderColor = GlassBorder
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(28.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(VibrantCoral),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.FlightTakeoff,
                        contentDescription = null,
                        tint = MidnightNavy,
                        modifier = Modifier.size(16.dp)
                    )
                }
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = "TRIP TORTURE",
                    style = MaterialTheme.typography.titleMedium,
                    color = OffWhite
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = stringResource(R.string.tagline),
                style = MaterialTheme.typography.bodyMedium,
                color = MutedGrey
            )
            Spacer(modifier = Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                Text(
                    text = "Explore",
                    style = MaterialTheme.typography.labelLarge,
                    color = SoftTeal,
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .clickable(onClick = onNavigateExplore)
                        .padding(vertical = 8.dp, horizontal = 4.dp)
                )
                Text(
                    text = "Packages",
                    style = MaterialTheme.typography.labelLarge,
                    color = SoftTeal,
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .clickable(onClick = onNavigatePackages)
                        .padding(vertical = 8.dp, horizontal = 4.dp)
                )
                Text(
                    text = "Planner",
                    style = MaterialTheme.typography.labelLarge,
                    color = SoftTeal,
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .clickable(onClick = onNavigatePlanner)
                        .padding(vertical = 8.dp, horizontal = 4.dp)
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "support@triptorture.demo • +91 98765 43210 • Pune & Mumbai",
                style = MaterialTheme.typography.labelSmall,
                color = MutedGrey
            )
            Spacer(modifier = Modifier.height(8.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(ElevatedCardNavy)
                    .border(1.dp, MutedGold.copy(alpha = 0.4f), RoundedCornerShape(10.dp))
                    .padding(12.dp)
            ) {
                Text(
                    text = stringResource(R.string.footer_roast),
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                    color = MutedGold
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "© 2026 Trip Torture • Beauty and the Bug (Ragebait UI Edition)",
                style = MaterialTheme.typography.labelSmall,
                color = MutedGrey.copy(alpha = 0.7f)
            )
        }
    }
}
