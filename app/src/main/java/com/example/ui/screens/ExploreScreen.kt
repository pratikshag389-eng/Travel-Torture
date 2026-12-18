package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Casino
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Sort
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.Destination
import com.example.data.DestinationCategory
import com.example.data.DestinationSort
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
import kotlinx.coroutines.launch

@Composable
fun ExploreScreen(
    uiState: TripTortureUiState,
    onSearchChange: (String) -> Unit,
    onExploreNow: () -> Unit,
    onSurpriseMe: () -> Unit,
    onSelectCategory: (DestinationCategory) -> Unit,
    onSelectSort: (DestinationSort) -> Unit,
    onOpenDestination: (Destination) -> Unit,
    onToggleWishlist: (String) -> Unit,
    onNavigatePackages: () -> Unit,
    onNavigatePlanner: () -> Unit
) {
    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()
    val destinations = uiState.filteredDestinations

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val isWide = maxWidth >= 700.dp
        val rows = remember(destinations, isWide) {
            if (isWide) destinations.chunked(2) else destinations.map { listOf(it) }
        }

        LazyColumn(
            state = listState,
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 1040.dp)
                .align(Alignment.TopCenter)
        ) {
            item(key = "hero_section") {
                HeroSection(
                    searchQuery = uiState.heroSearchQuery,
                    onSearchChange = onSearchChange,
                    onExploreNow = {
                        onExploreNow()
                        scope.launch { listState.animateScrollToItem(1) }
                    },
                    onSurpriseMe = onSurpriseMe
                )
            }

            item(key = "explorer_controls") {
                ExplorerControls(
                    selectedCategory = uiState.selectedCategory,
                    selectedSort = uiState.selectedSort,
                    resultCount = destinations.size,
                    onSelectCategory = onSelectCategory,
                    onSelectSort = onSelectSort
                )
            }

            if (destinations.isEmpty()) {
                item(key = "empty_search") {
                    GlassCard(modifier = Modifier.fillMaxWidth()) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(28.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "404: ESCAPE NOT FOUND",
                                style = MaterialTheme.typography.labelMedium,
                                color = VibrantCoral
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "No destinations match \"${uiState.heroSearchQuery}\". Even our sarcasm couldn't find that place.",
                                style = MaterialTheme.typography.bodyLarge,
                                color = OffWhite
                            )
                            Spacer(modifier = Modifier.height(14.dp))
                            OutlinedButton(
                                onClick = {
                                    onSearchChange("")
                                    onSelectCategory(DestinationCategory.ALL)
                                }
                            ) {
                                Text("Reset Filters", color = SoftTeal)
                            }
                        }
                    }
                }
            } else {
                items(
                    items = rows,
                    key = { row -> row.joinToString("_") { it.id } }
                ) { rowItems ->
                    if (isWide) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            rowItems.forEach { destination ->
                                DestinationCard(
                                    destination = destination,
                                    isWishlisted = uiState.wishlistIds.contains(destination.id),
                                    onExploreDetails = { onOpenDestination(destination) },
                                    onToggleWishlist = { onToggleWishlist(destination.id) },
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            if (rowItems.size == 1) {
                                Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                    } else {
                        DestinationCard(
                            destination = rowItems.first(),
                            isWishlisted = uiState.wishlistIds.contains(rowItems.first().id),
                            onExploreDetails = { onOpenDestination(rowItems.first()) },
                            onToggleWishlist = { onToggleWishlist(rowItems.first().id) },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }

            item(key = "explore_footer") {
                SarcasticFooter(
                    onNavigateExplore = { scope.launch { listState.animateScrollToItem(0) } },
                    onNavigatePackages = onNavigatePackages,
                    onNavigatePlanner = onNavigatePlanner
                )
            }
        }
    }
}

@Composable
private fun HeroSection(
    searchQuery: String,
    onSearchChange: (String) -> Unit,
    onExploreNow: () -> Unit,
    onSurpriseMe: () -> Unit
) {
    Surface(
        shape = MaterialTheme.shapes.extraLarge,
        color = DeepBlueGrey,
        border = BorderStroke(1.dp, GlassBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            Image(
                painter = painterResource(id = R.drawable.hero_coastal_twilight_1797597298434),
                contentDescription = "Luxury twilight coastline",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .matchParentSize()
            )
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                MidnightNavy.copy(alpha = 0.52f),
                                MidnightNavy.copy(alpha = 0.84f),
                                MidnightNavy.copy(alpha = 0.96f)
                            )
                        )
                    )
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = MidnightNavy.copy(alpha = 0.78f),
                        border = BorderStroke(1.dp, MutedGold.copy(alpha = 0.7f))
                    ) {
                        Text(
                            text = "FEATURED • GOA & BALI COASTS",
                            style = MaterialTheme.typography.labelSmall,
                            color = MutedGold,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = VibrantCoral.copy(alpha = 0.18f),
                        border = BorderStroke(1.dp, VibrantCoral.copy(alpha = 0.6f))
                    ) {
                        Text(
                            text = "RAGEBAIT UI",
                            style = MaterialTheme.typography.labelSmall,
                            color = VibrantCoral,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                Text(
                    text = stringResource(R.string.hero_headline),
                    style = MaterialTheme.typography.displayLarge,
                    color = OffWhite
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = stringResource(R.string.hero_subheading),
                    style = MaterialTheme.typography.bodyLarge,
                    color = OffWhite.copy(alpha = 0.85f)
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "“Still scrolling Instagram travel reels? Embarrassing. Book something.”",
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                    color = SoftTeal
                )

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = onSearchChange,
                    placeholder = {
                        Text(
                            text = "Search Goa, Paris, Mountains...",
                            color = MutedGrey
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Filled.Search,
                            contentDescription = "Search destinations",
                            tint = VibrantCoral
                        )
                    },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { onSearchChange("") }) {
                                Icon(
                                    imageVector = Icons.Filled.Close,
                                    contentDescription = "Clear search",
                                    tint = MutedGrey
                                )
                            }
                        }
                    },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                    keyboardActions = KeyboardActions(onSearch = { onExploreNow() }),
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = MidnightNavy.copy(alpha = 0.85f),
                        unfocusedContainerColor = MidnightNavy.copy(alpha = 0.72f),
                        focusedBorderColor = VibrantCoral,
                        unfocusedBorderColor = GlassBorder,
                        focusedTextColor = OffWhite,
                        unfocusedTextColor = OffWhite
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("hero_search_input")
                )

                Spacer(modifier = Modifier.height(14.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Button(
                        onClick = onExploreNow,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = VibrantCoral,
                            contentColor = MidnightNavy
                        ),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp)
                            .testTag("hero_explore_now_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Explore,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Explore Now",
                            style = MaterialTheme.typography.labelLarge
                        )
                    }

                    OutlinedButton(
                        onClick = onSurpriseMe,
                        border = BorderStroke(1.5.dp, MutedGold),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = MidnightNavy.copy(alpha = 0.65f),
                            contentColor = MutedGold
                        ),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp)
                            .testTag("hero_surprise_me_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Casino,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Surprise Me",
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Your boss won't miss you. Probably.",
                    style = MaterialTheme.typography.labelSmall,
                    color = MutedGrey
                )
            }
        }
    }
}

@Composable
private fun ExplorerControls(
    selectedCategory: DestinationCategory,
    selectedSort: DestinationSort,
    resultCount: Int,
    onSelectCategory: (DestinationCategory) -> Unit,
    onSelectSort: (DestinationSort) -> Unit
) {
    var sortExpanded by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxWidth()) {
        SectionHeader(
            eyebrow = "DESTINATION EXPLORER ($resultCount)",
            title = "Pick your financial regret",
            subtitle = "Curated escapes from cheap chaos to Euro panic."
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            DestinationCategory.entries.forEach { category ->
                val selected = category == selectedCategory
                FilterChip(
                    selected = selected,
                    onClick = { onSelectCategory(category) },
                    label = {
                        Text(
                            text = category.label,
                            style = MaterialTheme.typography.labelLarge
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = VibrantCoral,
                        selectedLabelColor = MidnightNavy,
                        containerColor = DeepBlueGrey,
                        labelColor = OffWhite
                    ),
                    border = FilterChipDefaults.filterChipBorder(
                        enabled = true,
                        selected = selected,
                        borderColor = GlassBorder,
                        selectedBorderColor = VibrantCoral
                    ),
                    modifier = Modifier.testTag("category_chip_${category.name.lowercase()}")
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Sorted by ${selectedSort.label}",
                style = MaterialTheme.typography.bodyMedium,
                color = MutedGrey
            )

            Box {
                OutlinedButton(
                    onClick = { sortExpanded = true },
                    border = BorderStroke(1.dp, GlassBorder),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.testTag("sort_dropdown_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Sort,
                        contentDescription = "Sort destinations",
                        tint = SoftTeal,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Sort", color = OffWhite)
                }

                DropdownMenu(
                    expanded = sortExpanded,
                    onDismissRequest = { sortExpanded = false },
                    containerColor = ElevatedCardNavy
                ) {
                    DestinationSort.entries.forEach { option ->
                        DropdownMenuItem(
                            text = {
                                Text(
                                    text = option.label,
                                    color = if (option == selectedSort) VibrantCoral else OffWhite
                                )
                            },
                            onClick = {
                                sortExpanded = false
                                onSelectSort(option)
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun DestinationCard(
    destination: Destination,
    isWishlisted: Boolean,
    onExploreDetails: () -> Unit,
    onToggleWishlist: () -> Unit,
    modifier: Modifier = Modifier
) {
    GlassCard(
        modifier = modifier
            .clip(MaterialTheme.shapes.large)
            .clickable(onClick = onExploreDetails)
            .testTag("destination_card_${destination.id}")
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(190.dp)
        ) {
            Image(
                painter = painterResource(id = destination.imageResId),
                contentDescription = "${destination.name} photo",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Transparent,
                                MidnightNavy.copy(alpha = 0.85f)
                            )
                        )
                    )
            )

            Surface(
                shape = RoundedCornerShape(50),
                color = MidnightNavy.copy(alpha = 0.82f),
                border = BorderStroke(1.dp, SoftTeal.copy(alpha = 0.7f)),
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(12.dp)
            ) {
                Text(
                    text = destination.vibeBadge,
                    style = MaterialTheme.typography.labelSmall,
                    color = SoftTeal,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                )
            }

            Surface(
                shape = CircleShape,
                color = MidnightNavy.copy(alpha = 0.78f),
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(6.dp)
            ) {
                IconButton(
                    onClick = onToggleWishlist,
                    modifier = Modifier.testTag("wishlist_toggle_${destination.id}")
                ) {
                    Icon(
                        imageVector = if (isWishlisted) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                        contentDescription = if (isWishlisted) "Remove ${destination.name} from wishlist" else "Add ${destination.name} to wishlist",
                        tint = if (isWishlisted) VibrantCoral else OffWhite,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }

            Row(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = destination.region,
                        style = MaterialTheme.typography.labelSmall,
                        color = MutedGold
                    )
                    Text(
                        text = destination.name,
                        style = MaterialTheme.typography.headlineMedium,
                        color = OffWhite
                    )
                }
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = MidnightNavy.copy(alpha = 0.85f),
                    border = BorderStroke(1.dp, MutedGold.copy(alpha = 0.5f))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Star,
                            contentDescription = "Rating",
                            tint = MutedGold,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = destination.rating.toString(),
                            style = MaterialTheme.typography.labelMedium,
                            color = OffWhite
                        )
                    }
                }
            }
        }

        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = destination.shortDescription,
                style = MaterialTheme.typography.bodyMedium,
                color = OffWhite.copy(alpha = 0.88f),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "STARTING FROM",
                        style = MaterialTheme.typography.labelSmall,
                        color = MutedGrey
                    )
                    Text(
                        text = TripTortureCatalog.formatInr(destination.startingPriceInr),
                        style = MaterialTheme.typography.titleLarge,
                        color = VibrantCoral
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Filled.Schedule,
                        contentDescription = null,
                        tint = SoftTeal,
                        modifier = Modifier.size(15.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "${destination.defaultDays} Days",
                        style = MaterialTheme.typography.labelMedium,
                        color = SoftTeal
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = onExploreDetails,
                colors = ButtonDefaults.buttonColors(
                    containerColor = ElevatedCardNavy,
                    contentColor = OffWhite
                ),
                border = BorderStroke(1.dp, VibrantCoral.copy(alpha = 0.65f)),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("explore_details_${destination.id}")
            ) {
                Text(
                    text = "Explore Details",
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    }
}
