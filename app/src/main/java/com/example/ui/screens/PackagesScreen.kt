package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DirectionsBus
import androidx.compose.material.icons.filled.Hotel
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.PackageCategory
import com.example.data.TravelPackage
import com.example.data.TripTortureCatalog
import com.example.ui.TripTortureUiState
import com.example.ui.components.GlassCard
import com.example.ui.components.SarcasticFooter
import com.example.ui.components.SectionHeader
import com.example.ui.theme.DeepBlueGrey
import com.example.ui.theme.ElevatedCardNavy
import com.example.ui.theme.GlassBorder
import com.example.ui.theme.MidnightNavy
import com.example.ui.theme.MutedGold
import com.example.ui.theme.MutedGrey
import com.example.ui.theme.OffWhite
import com.example.ui.theme.SoftTeal
import com.example.ui.theme.VibrantCoral

@Composable
fun PackagesScreen(
    uiState: TripTortureUiState,
    onSelectCategory: (PackageCategory) -> Unit,
    onViewDetails: (TravelPackage) -> Unit,
    onBookNow: (TravelPackage) -> Unit,
    onNavigateExplore: () -> Unit,
    onNavigatePlanner: () -> Unit
) {
    val packages = uiState.filteredPackages

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val isWide = maxWidth >= 700.dp
        val rows = if (isWide) packages.chunked(2) else packages.map { listOf(it) }

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 1040.dp)
                .align(Alignment.TopCenter)
        ) {
            item(key = "packages_header") {
                Column(modifier = Modifier.fillMaxWidth()) {
                    SectionHeader(
                        eyebrow = "CURATED TRAVEL PACKAGES (${packages.size})",
                        title = "Pre-packaged poor decisions",
                        subtitle = "Zero effort required. Just add to cart and ignore your EMI alerts."
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        PackageCategory.entries.forEach { cat ->
                            val selected = cat == uiState.selectedPackageCategory
                            FilterChip(
                                selected = selected,
                                onClick = { onSelectCategory(cat) },
                                label = { Text(cat.label, style = MaterialTheme.typography.labelLarge) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MutedGold,
                                    selectedLabelColor = MidnightNavy,
                                    containerColor = DeepBlueGrey,
                                    labelColor = OffWhite
                                ),
                                border = FilterChipDefaults.filterChipBorder(
                                    enabled = true,
                                    selected = selected,
                                    borderColor = GlassBorder,
                                    selectedBorderColor = MutedGold
                                ),
                                modifier = Modifier.testTag("package_cat_${cat.name.lowercase()}")
                            )
                        }
                    }
                }
            }

            items(
                items = rows,
                key = { row -> row.joinToString("_") { it.id } }
            ) { rowItems ->
                if (isWide) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        rowItems.forEach { pkg ->
                            PackageCard(
                                pkg = pkg,
                                onViewDetails = { onViewDetails(pkg) },
                                onBookNow = { onBookNow(pkg) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                        if (rowItems.size == 1) Spacer(modifier = Modifier.weight(1f))
                    }
                } else {
                    PackageCard(
                        pkg = rowItems.first(),
                        onViewDetails = { onViewDetails(rowItems.first()) },
                        onBookNow = { onBookNow(rowItems.first()) },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            item(key = "packages_footer") {
                SarcasticFooter(
                    onNavigateExplore = onNavigateExplore,
                    onNavigatePackages = {},
                    onNavigatePlanner = onNavigatePlanner
                )
            }
        }
    }
}

@Composable
private fun PackageCard(
    pkg: TravelPackage,
    onViewDetails: () -> Unit,
    onBookNow: () -> Unit,
    modifier: Modifier = Modifier
) {
    GlassCard(modifier = modifier.testTag("package_card_${pkg.id}")) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(168.dp)
        ) {
            Image(
                painter = painterResource(id = pkg.imageResId),
                contentDescription = pkg.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            listOf(Color.Transparent, MidnightNavy.copy(alpha = 0.88f))
                        )
                    )
            )
            Surface(
                shape = RoundedCornerShape(50),
                color = VibrantCoral,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(12.dp)
            ) {
                Text(
                    text = "${pkg.category.label.uppercase()} • ${pkg.days} DAYS",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = MidnightNavy,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                )
            }
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(14.dp)
            ) {
                Text(
                    text = pkg.destinationName.uppercase(),
                    style = MaterialTheme.typography.labelMedium,
                    color = MutedGold
                )
                Text(
                    text = pkg.title,
                    style = MaterialTheme.typography.titleLarge,
                    color = OffWhite
                )
            }
        }

        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "“${pkg.sarcasticTagline}”",
                style = MaterialTheme.typography.bodyMedium,
                color = SoftTeal
            )

            Spacer(modifier = Modifier.height(10.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Filled.Hotel,
                    contentDescription = null,
                    tint = MutedGold,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = pkg.hotelCategory,
                    style = MaterialTheme.typography.bodyMedium,
                    color = OffWhite
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Filled.DirectionsBus,
                    contentDescription = null,
                    tint = MutedGold,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = pkg.transportInfo,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MutedGrey
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                pkg.activities.forEach { act ->
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = ElevatedCardNavy,
                        border = BorderStroke(1.dp, GlassBorder)
                    ) {
                        Text(
                            text = act,
                            style = MaterialTheme.typography.labelSmall,
                            color = OffWhite.copy(alpha = 0.9f),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "PER PERSON",
                        style = MaterialTheme.typography.labelSmall,
                        color = MutedGrey
                    )
                    Text(
                        text = TripTortureCatalog.formatInr(pkg.pricePerPersonInr),
                        style = MaterialTheme.typography.headlineMedium,
                        color = VibrantCoral
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = onViewDetails,
                    border = BorderStroke(1.dp, GlassBorder),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("pkg_details_${pkg.id}")
                ) {
                    Text("View Details", color = OffWhite)
                }
                Button(
                    onClick = onBookNow,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = VibrantCoral,
                        contentColor = MidnightNavy
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("pkg_book_${pkg.id}")
                ) {
                    Icon(
                        imageVector = Icons.Filled.ShoppingBag,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Book Now", style = MaterialTheme.typography.labelLarge)
                }
            }
        }
    }
}
