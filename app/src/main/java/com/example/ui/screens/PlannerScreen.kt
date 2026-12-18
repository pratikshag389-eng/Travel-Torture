package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.BookmarkAdd
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.data.AccommodationTier
import com.example.data.BudgetBreakdown
import com.example.data.RealityCheckSeverity
import com.example.data.TravelType
import com.example.data.TripTortureCatalog
import com.example.ui.TripTortureUiState
import com.example.ui.components.GlassCard
import com.example.ui.components.SarcasticFooter
import com.example.ui.components.SectionHeader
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
import com.example.ui.theme.SoftTeal
import com.example.ui.theme.SuccessMint
import com.example.ui.theme.TealMutedContainer
import com.example.ui.theme.VibrantCoral

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlannerScreen(
    uiState: TripTortureUiState,
    formatDate: (Long) -> String,
    onSelectDestination: (String) -> Unit,
    onSelectDeparture: (Long) -> Unit,
    onSelectReturn: (Long) -> Unit,
    onChangeTravellers: (Int) -> Unit,
    onSelectTravelType: (TravelType) -> Unit,
    onUpdateBudget: (String) -> Unit,
    onSelectAccommodation: (AccommodationTier) -> Unit,
    onCalculateBudget: () -> Unit,
    onAddToItinerary: () -> Unit,
    onResetPlanner: () -> Unit,
    onNavigateExplore: () -> Unit,
    onNavigatePackages: () -> Unit
) {
    var pickingDeparture by remember { mutableStateOf(false) }
    var pickingReturn by remember { mutableStateOf(false) }

    if (pickingDeparture) {
        val pickerState = rememberDatePickerState(initialSelectedDateMillis = uiState.plannerDepartureMillis)
        DatePickerDialog(
            onDismissRequest = { pickingDeparture = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        pickerState.selectedDateMillis?.let(onSelectDeparture)
                        pickingDeparture = false
                    }
                ) { Text("Select", color = VibrantCoral) }
            },
            dismissButton = {
                TextButton(onClick = { pickingDeparture = false }) {
                    Text("Cancel", color = MutedGrey)
                }
            }
        ) {
            DatePicker(state = pickerState)
        }
    }

    if (pickingReturn) {
        val pickerState = rememberDatePickerState(initialSelectedDateMillis = uiState.plannerReturnMillis)
        DatePickerDialog(
            onDismissRequest = { pickingReturn = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        pickerState.selectedDateMillis?.let(onSelectReturn)
                        pickingReturn = false
                    }
                ) { Text("Select", color = VibrantCoral) }
            },
            dismissButton = {
                TextButton(onClick = { pickingReturn = false }) {
                    Text("Cancel", color = MutedGrey)
                }
            }
        ) {
            DatePicker(state = pickerState)
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 820.dp)
                .align(Alignment.TopCenter)
        ) {
            item(key = "planner_header") {
                Column {
                    SectionHeader(
                        eyebrow = "TRIP PLANNER & REALITY CHECK",
                        title = "Planning a trip without checking your bank balance? Brave.",
                        subtitle = "इतका विचार? आधी destination ठरव! Customize dates, crew size, and comfort level."
                    )
                }
            }

            item(key = "planner_form") {
                GlassCard(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Text(
                            text = "1. CHOOSE DESTINATION",
                            style = MaterialTheme.typography.labelMedium,
                            color = MutedGold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            TripTortureCatalog.destinations.forEach { dest ->
                                val selected = dest.id == uiState.plannerDestinationId
                                FilterChip(
                                    selected = selected,
                                    onClick = { onSelectDestination(dest.id) },
                                    label = { Text(dest.name) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = VibrantCoral,
                                        selectedLabelColor = MidnightNavy,
                                        containerColor = ElevatedCardNavy,
                                        labelColor = OffWhite
                                    ),
                                    modifier = Modifier.testTag("planner_dest_${dest.id}")
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = "2. DATES (ATTENDANCE SHORTAGE IS YOUR PROBLEM)",
                            style = MaterialTheme.typography.labelMedium,
                            color = MutedGold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            DateFieldCard(
                                label = "Departure",
                                value = formatDate(uiState.plannerDepartureMillis),
                                onClick = { pickingDeparture = true },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("planner_departure_date")
                            )
                            DateFieldCard(
                                label = "Return",
                                value = formatDate(uiState.plannerReturnMillis),
                                onClick = { pickingReturn = true },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("planner_return_date")
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = "3. TRAVELLERS & SQUAD VIBE",
                            style = MaterialTheme.typography.labelMedium,
                            color = MutedGold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = ElevatedCardNavy,
                            border = BorderStroke(1.dp, GlassBorder),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp, vertical = 6.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text(
                                        text = "Number of Travellers",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = OffWhite
                                    )
                                    Text(
                                        text = if (uiState.plannerTravellers == 1) "Solo character arc" else "${uiState.plannerTravellers} humans",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = SoftTeal
                                    )
                                }
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    IconButton(
                                        onClick = { onChangeTravellers(-1) },
                                        modifier = Modifier.testTag("planner_travellers_minus")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.Remove,
                                            contentDescription = "Decrease travellers",
                                            tint = VibrantCoral
                                        )
                                    }
                                    Text(
                                        text = uiState.plannerTravellers.toString(),
                                        style = MaterialTheme.typography.titleLarge,
                                        color = OffWhite,
                                        modifier = Modifier.padding(horizontal = 8.dp)
                                    )
                                    IconButton(
                                        onClick = { onChangeTravellers(1) },
                                        modifier = Modifier.testTag("planner_travellers_plus")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.Add,
                                            contentDescription = "Increase travellers",
                                            tint = SoftTeal
                                        )
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            TravelType.entries.forEach { type ->
                                val selected = type == uiState.plannerTravelType
                                FilterChip(
                                    selected = selected,
                                    onClick = { onSelectTravelType(type) },
                                    label = { Text(type.label) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = SoftTeal,
                                        selectedLabelColor = MidnightNavy,
                                        containerColor = ElevatedCardNavy,
                                        labelColor = OffWhite
                                    )
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = "4. BUDGET PER PERSON (INR)",
                            style = MaterialTheme.typography.labelMedium,
                            color = MutedGold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        OutlinedTextField(
                            value = uiState.plannerBudgetInput,
                            onValueChange = onUpdateBudget,
                            prefix = { Text("₹ ", color = VibrantCoral) },
                            placeholder = { Text("e.g. 20000", color = MutedGrey) },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            singleLine = true,
                            shape = RoundedCornerShape(14.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = MidnightNavy,
                                unfocusedContainerColor = ElevatedCardNavy,
                                focusedBorderColor = VibrantCoral,
                                unfocusedBorderColor = GlassBorder,
                                focusedTextColor = OffWhite,
                                unfocusedTextColor = OffWhite
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("planner_budget_input")
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = "5. PREFERRED ACCOMMODATION",
                            style = MaterialTheme.typography.labelMedium,
                            color = MutedGold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            AccommodationTier.entries.forEach { tier ->
                                val selected = tier == uiState.plannerAccommodation
                                Surface(
                                    shape = RoundedCornerShape(14.dp),
                                    color = if (selected) CoralMutedContainer else ElevatedCardNavy,
                                    border = BorderStroke(
                                        1.dp,
                                        if (selected) VibrantCoral else GlassBorder
                                    ),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(14.dp))
                                        .clickable { onSelectAccommodation(tier) }
                                        .testTag("planner_tier_${tier.name.lowercase()}")
                                ) {
                                    Row(
                                        modifier = Modifier.padding(14.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = tier.label,
                                                style = MaterialTheme.typography.titleMedium,
                                                color = if (selected) VibrantCoral else OffWhite
                                            )
                                            Text(
                                                text = tier.sarcasticNote,
                                                style = MaterialTheme.typography.bodyMedium,
                                                color = MutedGrey
                                            )
                                        }
                                        Text(
                                            text = "${tier.multiplier}x",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = MutedGold
                                        )
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(18.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            OutlinedButton(
                                onClick = onResetPlanner,
                                border = BorderStroke(1.dp, GlassBorder),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .height(50.dp)
                                    .testTag("planner_reset_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.RestartAlt,
                                    contentDescription = "Cancel or reset plan",
                                    tint = MutedGrey,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Cancel", color = OffWhite)
                            }

                            Button(
                                onClick = onCalculateBudget,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = VibrantCoral,
                                    contentColor = MidnightNavy
                                ),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(50.dp)
                                    .testTag("calculate_budget_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Calculate,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "Calculate My Budget",
                                    style = MaterialTheme.typography.labelLarge
                                )
                            }
                        }
                    }
                }
            }

            uiState.plannerBreakdown?.let { breakdown ->
                item(key = "planner_breakdown") {
                    BudgetBreakdownCard(
                        breakdown = breakdown,
                        onAddToItinerary = onAddToItinerary
                    )
                }
            }

            item(key = "planner_footer") {
                SarcasticFooter(
                    onNavigateExplore = onNavigateExplore,
                    onNavigatePackages = onNavigatePackages,
                    onNavigatePlanner = {}
                )
            }
        }
    }
}

@Composable
private fun DateFieldCard(
    label: String,
    value: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = ElevatedCardNavy,
        border = BorderStroke(1.dp, GlassBorder),
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Filled.CalendarMonth,
                contentDescription = label,
                tint = SoftTeal,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Column {
                Text(
                    text = label.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = MutedGrey
                )
                Text(
                    text = value,
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                    color = OffWhite
                )
            }
        }
    }
}

@Composable
private fun BudgetBreakdownCard(
    breakdown: BudgetBreakdown,
    onAddToItinerary: () -> Unit
) {
    val (bannerBg, bannerAccent) = when (breakdown.severity) {
        RealityCheckSeverity.ROAST -> CoralMutedContainer to ErrorCrimson
        RealityCheckSeverity.WARNING -> GoldMutedContainer to MutedGold
        RealityCheckSeverity.APPROVED -> TealMutedContainer to SuccessMint
    }

    GlassCard(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("budget_breakdown_card"),
        borderColor = bannerAccent
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(bannerBg)
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Filled.WarningAmber,
                    contentDescription = null,
                    tint = bannerAccent,
                    modifier = Modifier.size(22.dp)
                )
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Text(
                        text = "BUDGET REALITY CHECK",
                        style = MaterialTheme.typography.labelSmall,
                        color = bannerAccent
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = breakdown.realityCheckMessage,
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                        color = OffWhite
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "${breakdown.destinationName} • ${breakdown.days} Days • ${breakdown.travellers} Traveller(s)",
                style = MaterialTheme.typography.titleMedium,
                color = OffWhite
            )

            Spacer(modifier = Modifier.height(10.dp))

            CostRow("Estimated Accommodation", breakdown.accommodationCostInr)
            CostRow("Travel & Transfers", breakdown.travelCostInr)
            CostRow("Activities & Bad Decisions", breakdown.activityCostInr)
            HorizontalDivider(
                color = GlassBorder,
                modifier = Modifier.padding(vertical = 10.dp)
            )
            CostRow("Total Estimated Cost", breakdown.totalEstimatedCostInr, highlight = true)
            CostRow("Cost Per Person", breakdown.costPerPersonInr, accent = SoftTeal)

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onAddToItinerary,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MutedGold,
                    contentColor = MidnightNavy
                ),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .testTag("add_to_itinerary_button")
            ) {
                Icon(
                    imageVector = Icons.Filled.BookmarkAdd,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Add to My Itinerary",
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    }
}

@Composable
private fun CostRow(
    label: String,
    amountInr: Int,
    highlight: Boolean = false,
    accent: androidx.compose.ui.graphics.Color? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = if (highlight) MaterialTheme.typography.titleMedium else MaterialTheme.typography.bodyMedium,
            color = if (highlight) OffWhite else MutedGrey
        )
        Text(
            text = TripTortureCatalog.formatInr(amountInr),
            style = if (highlight) MaterialTheme.typography.titleLarge else MaterialTheme.typography.labelLarge,
            color = accent ?: if (highlight) VibrantCoral else OffWhite
        )
    }
}
