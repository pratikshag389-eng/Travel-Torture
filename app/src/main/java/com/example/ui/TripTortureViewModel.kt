package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AccommodationTier
import com.example.data.AppTab
import com.example.data.BookingRecord
import com.example.data.BudgetBreakdown
import com.example.data.CartItem
import com.example.data.Destination
import com.example.data.DestinationCategory
import com.example.data.DestinationSort
import com.example.data.ItineraryItem
import com.example.data.PackageCategory
import com.example.data.PersistedStore
import com.example.data.SarcasticToast
import com.example.data.ToastTone
import com.example.data.TravelPackage
import com.example.data.TravelType
import com.example.data.TripTortureCatalog
import com.example.data.TripTortureRepository
import com.example.data.TripsSubTab
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.UUID
import java.util.concurrent.TimeUnit
import kotlin.math.roundToInt
import kotlin.random.Random
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class TripTortureUiState(
    val activeTab: AppTab = AppTab.EXPLORE,
    val tripsSubTab: TripsSubTab = TripsSubTab.CART,
    val navTaglineIndex: Int = 0,
    val heroSearchQuery: String = "",
    val selectedCategory: DestinationCategory = DestinationCategory.ALL,
    val selectedSort: DestinationSort = DestinationSort.POPULARITY,
    val selectedPackageCategory: PackageCategory = PackageCategory.ALL,
    val wishlistIds: Set<String> = emptySet(),
    val itineraryItems: List<ItineraryItem> = emptyList(),
    val cartItems: List<CartItem> = emptyList(),
    val bookings: List<BookingRecord> = emptyList(),
    // Planner state
    val plannerDestinationId: String = "goa",
    val plannerDepartureMillis: Long = defaultDepartureMillis(),
    val plannerReturnMillis: Long = defaultReturnMillis(),
    val plannerTravellers: Int = 2,
    val plannerTravelType: TravelType = TravelType.FRIENDS,
    val plannerBudgetInput: String = "18000",
    val plannerAccommodation: AccommodationTier = AccommodationTier.COMFORT_3_STAR,
    val plannerBreakdown: BudgetBreakdown? = null,
    val plannerHasUnsavedEdits: Boolean = false,
    // Checkout form
    val checkoutName: String = "",
    val checkoutEmail: String = "",
    val checkoutPhone: String = "",
    val checkoutDatesNote: String = "Flexible next month",
    // Modals & Overlays
    val detailDestination: Destination? = null,
    val detailPackage: TravelPackage? = null,
    val surpriseDestination: Destination? = null,
    val surpriseMessage: String = "",
    val editingItineraryItem: ItineraryItem? = null,
    val detailBooking: BookingRecord? = null,
    val confirmedBooking: BookingRecord? = null,
    val pendingCancelBooking: BookingRecord? = null,
    val showExitPlannerDialog: Boolean = false,
    val pendingTabAfterExit: AppTab? = null,
    val dramaticLoadingMessage: String? = null,
    val activeToast: SarcasticToast? = null
) {
    val filteredDestinations: List<Destination>
        get() {
            val query = heroSearchQuery.trim().lowercase()
            val filtered = TripTortureCatalog.destinations.filter { dest ->
                val matchesCat = selectedCategory == DestinationCategory.ALL ||
                    dest.categories.contains(selectedCategory)
                val matchesQuery = query.isEmpty() ||
                    dest.name.lowercase().contains(query) ||
                    dest.region.lowercase().contains(query) ||
                    dest.shortDescription.lowercase().contains(query)
                matchesCat && matchesQuery
            }
            return when (selectedSort) {
                DestinationSort.POPULARITY -> filtered.sortedByDescending { it.popularityScore }
                DestinationSort.PRICE_LOW_HIGH -> filtered.sortedBy { it.startingPriceInr }
                DestinationSort.PRICE_HIGH_LOW -> filtered.sortedByDescending { it.startingPriceInr }
                DestinationSort.RATING -> filtered.sortedByDescending { it.rating }
            }
        }

    val filteredPackages: List<TravelPackage>
        get() = TripTortureCatalog.packages.filter { pkg ->
            selectedPackageCategory == PackageCategory.ALL || pkg.category == selectedPackageCategory
        }

    val totalCartTravellers: Int get() = cartItems.sumOf { it.travellers }
    val cartSubtotalInr: Int get() = cartItems.sumOf { it.pricePerPersonInr * it.travellers }
    val cartDiscountInr: Int
        get() = when {
            cartItems.isEmpty() -> 0
            totalCartTravellers >= 4 -> (cartSubtotalInr * 0.10).roundToInt()
            else -> (cartSubtotalInr * 0.05).roundToInt()
        }
    val cartDiscountLabel: String
        get() = if (totalCartTravellers >= 4) {
            "Group Chaos Discount (10%)"
        } else {
            "Emotional Support Discount (5%)"
        }
    val cartFinalTotalInr: Int get() = (cartSubtotalInr - cartDiscountInr).coerceAtLeast(0)
    val itineraryTotalInr: Int get() = itineraryItems.sumOf { it.estimatedTotalInr }
}

private fun defaultDepartureMillis(): Long {
    val cal = Calendar.getInstance()
    cal.add(Calendar.DAY_OF_YEAR, 14)
    return cal.timeInMillis
}

private fun defaultReturnMillis(): Long {
    val cal = Calendar.getInstance()
    cal.add(Calendar.DAY_OF_YEAR, 18)
    return cal.timeInMillis
}

class TripTortureViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = TripTortureRepository(application)
    private val _uiState = MutableStateFlow(TripTortureUiState())
    val uiState: StateFlow<TripTortureUiState> = _uiState.asStateFlow()

    private var toastJob: Job? = null
    private val dateFormatter = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())

    init {
        val loaded = repository.loadStore()
        _uiState.update {
            it.copy(
                wishlistIds = loaded.wishlistIds.toSet(),
                itineraryItems = loaded.itineraryItems,
                cartItems = loaded.cartItems,
                bookings = loaded.bookings
            )
        }
    }

    private fun persistCurrentState() {
        val state = _uiState.value
        repository.saveStore(
            PersistedStore(
                wishlistIds = state.wishlistIds.toList(),
                itineraryItems = state.itineraryItems,
                cartItems = state.cartItems,
                bookings = state.bookings
            )
        )
    }

    fun showToast(message: String, tone: ToastTone = ToastTone.ROAST) {
        toastJob?.cancel()
        val toast = SarcasticToast(id = System.nanoTime(), message = message, tone = tone)
        _uiState.update { it.copy(activeToast = toast) }
        toastJob = viewModelScope.launch {
            delay(3600)
            _uiState.update { state ->
                if (state.activeToast?.id == toast.id) state.copy(activeToast = null) else state
            }
        }
    }

    fun dismissToast() {
        toastJob?.cancel()
        _uiState.update { it.copy(activeToast = null) }
    }

    fun formatDate(millis: Long): String = dateFormatter.format(Date(millis))

    fun navigateTo(tab: AppTab, tripsSubTab: TripsSubTab? = null) {
        val current = _uiState.value
        if (current.activeTab == AppTab.PLANNER &&
            tab != AppTab.PLANNER &&
            current.plannerHasUnsavedEdits
        ) {
            _uiState.update {
                it.copy(
                    showExitPlannerDialog = true,
                    pendingTabAfterExit = tab
                )
            }
            return
        }
        _uiState.update {
            it.copy(
                activeTab = tab,
                tripsSubTab = tripsSubTab ?: it.tripsSubTab,
                navTaglineIndex = (it.navTaglineIndex + 1) % TripTortureCatalog.navTaglines.size
            )
        }
    }

    fun openTripsSubTab(subTab: TripsSubTab) {
        navigateTo(AppTab.TRIPS, subTab)
    }

    fun confirmExitPlanner() {
        val pending = _uiState.value.pendingTabAfterExit
        _uiState.update {
            it.copy(
                showExitPlannerDialog = false,
                pendingTabAfterExit = null,
                plannerHasUnsavedEdits = false,
                activeTab = pending ?: it.activeTab
            )
        }
        showToast("Leaving already? Your vacation hasn't even started.", ToastTone.INFO)
    }

    fun dismissExitPlanner() {
        _uiState.update {
            it.copy(showExitPlannerDialog = false, pendingTabAfterExit = null)
        }
    }

    fun updateHeroSearch(query: String) {
        _uiState.update { it.copy(heroSearchQuery = query) }
    }

    fun triggerExploreNow() {
        val query = _uiState.value.heroSearchQuery.trim()
        val count = _uiState.value.filteredDestinations.size
        val msg = when {
            query.isEmpty() -> "Finally, some productive scrolling."
            count == 0 -> "Zero matches for '$query'. Even Google Maps gave up."
            else -> "Found $count place(s) to drain your savings for '$query'."
        }
        showToast(msg, if (count == 0) ToastTone.ERROR else ToastTone.ROAST)
    }

    fun selectCategory(category: DestinationCategory) {
        _uiState.update { it.copy(selectedCategory = category) }
        val roast = when (category) {
            DestinationCategory.MOUNTAINS -> "Another mountain? Do you have something against beaches?"
            DestinationCategory.BEACHES -> "Sunburn & sand in your shoes. Bold choice."
            DestinationCategory.INTERNATIONAL -> "Look at Mr. Worldwide checking international trips."
            DestinationCategory.HERITAGE -> "Forts and palaces? Very cultured of you."
            DestinationCategory.ADVENTURE -> "Adventure mode. Please sign the imaginary waiver."
            DestinationCategory.ALL -> "Showing all 8 ways to empty your bank account."
        }
        showToast(roast, ToastTone.INFO)
    }

    fun selectSort(sort: DestinationSort) {
        _uiState.update { it.copy(selectedSort = sort) }
        val msg = when (sort) {
            DestinationSort.PRICE_LOW_HIGH -> "Sorting cheap-to-expensive. Relatable."
            DestinationSort.PRICE_HIGH_LOW -> "Sorting high-to-low? Somebody just got a bonus."
            DestinationSort.RATING -> "Only 4.6★+ destinations. High standards, huh?"
            DestinationSort.POPULARITY -> "Following the crowd. Very original."
        }
        showToast(msg, ToastTone.INFO)
    }

    fun selectPackageCategory(category: PackageCategory) {
        _uiState.update { it.copy(selectedPackageCategory = category) }
    }

    fun triggerSurpriseMe() {
        viewModelScope.launch {
            _uiState.update { it.copy(dramaticLoadingMessage = "Asking your future self for permission...") }
            delay(800)
            val chosen = TripTortureCatalog.destinations.random()
            val messages = listOf(
                "Fate picked ${chosen.name}. Don't argue with destiny.",
                "Surprise! You're emotionally obligated to visit ${chosen.name} now.",
                "काय भारी! The universe spun the wheel and chose ${chosen.name}."
            )
            _uiState.update {
                it.copy(
                    dramaticLoadingMessage = null,
                    surpriseDestination = chosen,
                    surpriseMessage = messages.random()
                )
            }
        }
    }

    fun dismissSurpriseModal() {
        _uiState.update { it.copy(surpriseDestination = null) }
    }

    fun openDestinationDetails(destination: Destination) {
        _uiState.update { it.copy(detailDestination = destination, surpriseDestination = null) }
    }

    fun closeDestinationDetails() {
        _uiState.update { it.copy(detailDestination = null) }
    }

    fun openPackageDetails(pkg: TravelPackage) {
        _uiState.update { it.copy(detailPackage = pkg) }
    }

    fun closePackageDetails() {
        _uiState.update { it.copy(detailPackage = null) }
    }

    fun toggleWishlist(destinationId: String) {
        val current = _uiState.value.wishlistIds
        val destName = TripTortureCatalog.destinationById(destinationId).name
        val updated = if (current.contains(destinationId)) {
            showToast("Giving up on $destName already? Interesting.", ToastTone.ROAST)
            current - destinationId
        } else {
            showToast("Another dream ($destName) added to the collection.", ToastTone.SUCCESS)
            current + destinationId
        }
        _uiState.update { it.copy(wishlistIds = updated) }
        persistCurrentState()
    }

    fun jumpToPlannerWithDestination(destinationId: String) {
        val dest = TripTortureCatalog.destinationById(destinationId)
        val calDep = Calendar.getInstance().apply { add(Calendar.DAY_OF_YEAR, 14) }
        val calRet = Calendar.getInstance().apply { add(Calendar.DAY_OF_YEAR, 14 + dest.defaultDays) }
        _uiState.update {
            it.copy(
                activeTab = AppTab.PLANNER,
                detailDestination = null,
                surpriseDestination = null,
                plannerDestinationId = dest.id,
                plannerDepartureMillis = calDep.timeInMillis,
                plannerReturnMillis = calRet.timeInMillis,
                plannerBudgetInput = dest.startingPriceInr.toString(),
                plannerBreakdown = null,
                plannerHasUnsavedEdits = true
            )
        }
        showToast("इतका विचार? आधी destination ठरव! ${dest.name} loaded.", ToastTone.INFO)
    }

    // Planner actions
    fun updatePlannerDestination(destinationId: String) {
        _uiState.update {
            it.copy(
                plannerDestinationId = destinationId,
                plannerBreakdown = null,
                plannerHasUnsavedEdits = true
            )
        }
    }

    fun updatePlannerDeparture(millis: Long) {
        _uiState.update {
            it.copy(
                plannerDepartureMillis = millis,
                plannerBreakdown = null,
                plannerHasUnsavedEdits = true
            )
        }
        showToast("Choose your dates. Your attendance shortage is your problem.", ToastTone.ROAST)
    }

    fun updatePlannerReturn(millis: Long) {
        _uiState.update {
            it.copy(
                plannerReturnMillis = millis,
                plannerBreakdown = null,
                plannerHasUnsavedEdits = true
            )
        }
    }

    fun changePlannerTravellers(delta: Int) {
        val next = (_uiState.value.plannerTravellers + delta).coerceAtLeast(1).coerceAtMost(20)
        _uiState.update {
            it.copy(
                plannerTravellers = next,
                plannerBreakdown = null,
                plannerHasUnsavedEdits = true
            )
        }
        if (next == 1) {
            showToast("Travelling alone? Character development arc unlocked.", ToastTone.ROAST)
        }
    }

    fun updatePlannerTravelType(type: TravelType) {
        _uiState.update {
            it.copy(
                plannerTravelType = type,
                plannerBreakdown = null,
                plannerHasUnsavedEdits = true
            )
        }
    }

    fun updatePlannerBudget(value: String) {
        val sanitized = value.filter { it.isDigit() }
        _uiState.update {
            it.copy(
                plannerBudgetInput = sanitized,
                plannerBreakdown = null,
                plannerHasUnsavedEdits = true
            )
        }
    }

    fun updatePlannerAccommodation(tier: AccommodationTier) {
        _uiState.update {
            it.copy(
                plannerAccommodation = tier,
                plannerBreakdown = null,
                plannerHasUnsavedEdits = true
            )
        }
    }

    fun requestResetPlanner() {
        if (_uiState.value.plannerHasUnsavedEdits) {
            _uiState.update { it.copy(showExitPlannerDialog = true, pendingTabAfterExit = null) }
        } else {
            resetPlannerFields()
        }
    }

    fun resetPlannerFields() {
        _uiState.update {
            it.copy(
                plannerDestinationId = "goa",
                plannerDepartureMillis = defaultDepartureMillis(),
                plannerReturnMillis = defaultReturnMillis(),
                plannerTravellers = 2,
                plannerTravelType = TravelType.FRIENDS,
                plannerBudgetInput = "18000",
                plannerAccommodation = AccommodationTier.COMFORT_3_STAR,
                plannerBreakdown = null,
                plannerHasUnsavedEdits = false,
                showExitPlannerDialog = false
            )
        }
    }

    fun calculatePlannerBudget() {
        val state = _uiState.value
        if (state.plannerReturnMillis <= state.plannerDepartureMillis) {
            showToast("Return date must be after departure. Time travel isn't included.", ToastTone.ERROR)
            return
        }
        val budget = state.plannerBudgetInput.toIntOrNull()
        if (budget == null || budget <= 0) {
            showToast("Enter a positive budget. 'Vibes' is not a valid currency.", ToastTone.ERROR)
            return
        }
        if (state.plannerTravellers < 1) {
            showToast("At least 1 traveller required. Ghosts don't pay fares.", ToastTone.ERROR)
            return
        }

        val days = TimeUnit.MILLISECONDS
            .toDays(state.plannerReturnMillis - state.plannerDepartureMillis)
            .toInt()
            .coerceAtLeast(1)

        val dest = TripTortureCatalog.destinationById(state.plannerDestinationId)

        viewModelScope.launch {
            val loadingCopy = listOf(
                "Calculating how much money you're about to lose...",
                "Consulting your bank balance..."
            ).random()
            _uiState.update { it.copy(dramaticLoadingMessage = loadingCopy) }
            delay(750)
            val breakdown = TripTortureCatalog.calculateBudget(
                destination = dest,
                days = days,
                travellers = state.plannerTravellers,
                accommodationTier = state.plannerAccommodation,
                travelType = state.plannerTravelType,
                enteredBudgetPerPersonInr = budget
            )
            _uiState.update {
                it.copy(
                    dramaticLoadingMessage = null,
                    plannerBreakdown = breakdown
                )
            }
            showToast("Let's see how financially responsible you are.", ToastTone.INFO)
        }
    }

    fun addPlannerToItinerary() {
        val state = _uiState.value
        if (state.plannerReturnMillis <= state.plannerDepartureMillis) {
            showToast("Fix your return date first. Chronology matters.", ToastTone.ERROR)
            return
        }
        val budget = state.plannerBudgetInput.toIntOrNull()
        if (budget == null || budget <= 0) {
            showToast("Enter a valid positive budget before saving.", ToastTone.ERROR)
            return
        }
        val dest = TripTortureCatalog.destinationById(state.plannerDestinationId)
        val days = TimeUnit.MILLISECONDS
            .toDays(state.plannerReturnMillis - state.plannerDepartureMillis)
            .toInt()
            .coerceAtLeast(1)
        val breakdown = state.plannerBreakdown ?: TripTortureCatalog.calculateBudget(
            destination = dest,
            days = days,
            travellers = state.plannerTravellers,
            accommodationTier = state.plannerAccommodation,
            travelType = state.plannerTravelType,
            enteredBudgetPerPersonInr = budget
        )
        val matchingPkg = TripTortureCatalog.packages.firstOrNull { it.destinationId == dest.id }?.title

        val newItem = ItineraryItem(
            id = UUID.randomUUID().toString(),
            destinationId = dest.id,
            destinationName = dest.name,
            departureDate = formatDate(state.plannerDepartureMillis),
            returnDate = formatDate(state.plannerReturnMillis),
            travellers = state.plannerTravellers,
            travelType = state.plannerTravelType.label,
            accommodationTier = state.plannerAccommodation.label,
            linkedPackageTitle = matchingPkg,
            estimatedTotalInr = breakdown.totalEstimatedCostInr,
            notes = state.plannerAccommodation.sarcasticNote
        )

        _uiState.update {
            it.copy(
                itineraryItems = listOf(newItem) + it.itineraryItems,
                plannerBreakdown = breakdown,
                plannerHasUnsavedEdits = false
            )
        }
        persistCurrentState()
        showToast("काय भारी! ${dest.name} added to My Itinerary.", ToastTone.SUCCESS)
    }

    // Itinerary management
    fun openEditItinerary(item: ItineraryItem) {
        _uiState.update { it.copy(editingItineraryItem = item) }
    }

    fun closeEditItinerary() {
        _uiState.update { it.copy(editingItineraryItem = null) }
    }

    fun saveEditedItinerary(
        id: String,
        departureDate: String,
        returnDate: String,
        travellers: Int,
        notes: String
    ) {
        val safeTravellers = travellers.coerceAtLeast(1)
        _uiState.update { state ->
            val updated = state.itineraryItems.map { item ->
                if (item.id == id) {
                    val perPerson = item.estimatedTotalInr.toDouble() / item.travellers.coerceAtLeast(1)
                    item.copy(
                        departureDate = departureDate.ifBlank { item.departureDate },
                        returnDate = returnDate.ifBlank { item.returnDate },
                        travellers = safeTravellers,
                        estimatedTotalInr = (perPerson * safeTravellers).roundToInt(),
                        notes = notes
                    )
                } else item
            }
            state.copy(itineraryItems = updated, editingItineraryItem = null)
        }
        persistCurrentState()
        showToast("Itinerary updated. Still cheaper than therapy.", ToastTone.SUCCESS)
    }

    fun removeItineraryItem(id: String) {
        _uiState.update { state ->
            state.copy(itineraryItems = state.itineraryItems.filterNot { it.id == id })
        }
        persistCurrentState()
        showToast("Removed from itinerary. Commitment issues confirmed.", ToastTone.ROAST)
    }

    fun addDestinationPackageToCart(destinationId: String) {
        val pkg = TripTortureCatalog.packages.firstOrNull { it.destinationId == destinationId }
        if (pkg != null) {
            addPackageToCart(pkg)
        } else {
            showToast("No pre-built package for this one—try Trip Planner!", ToastTone.INFO)
        }
    }

    fun addPackageToCart(pkg: TravelPackage, travellersCount: Int = 2, datesSummary: String = "Next Month • ${pkg.days} Days") {
        _uiState.update { state ->
            val existing = state.cartItems.firstOrNull { it.packageId == pkg.id }
            val updated = if (existing != null) {
                state.cartItems.map {
                    if (it.packageId == pkg.id) it.copy(travellers = it.travellers + 1) else it
                }
            } else {
                state.cartItems + CartItem(
                    packageId = pkg.id,
                    title = pkg.title,
                    destinationId = pkg.destinationId,
                    destinationName = pkg.destinationName,
                    days = pkg.days,
                    pricePerPersonInr = pkg.pricePerPersonInr,
                    travellers = travellersCount.coerceAtLeast(1),
                    travelDatesSummary = datesSummary,
                    imageResName = TripTortureCatalog.imageResNameForId(pkg.imageResId)
                )
            }
            state.copy(cartItems = updated, detailPackage = null, detailDestination = null)
        }
        persistCurrentState()
        showToast("Commitment issues detected. ${pkg.title} added anyway.", ToastTone.SUCCESS)
    }

    fun addItineraryItemToCart(item: ItineraryItem) {
        val pkg = TripTortureCatalog.packages.firstOrNull { it.destinationId == item.destinationId }
        if (pkg != null) {
            addPackageToCart(
                pkg = pkg,
                travellersCount = item.travellers,
                datesSummary = "${item.departureDate} - ${item.returnDate}"
            )
            navigateTo(AppTab.TRIPS, TripsSubTab.CART)
        } else {
            showToast("No matching package found for ${item.destinationName}.", ToastTone.ERROR)
        }
    }

    fun updateCartTravellers(packageId: String, delta: Int) {
        _uiState.update { state ->
            val updated = state.cartItems.map { item ->
                if (item.packageId == packageId) {
                    val next = (item.travellers + delta).coerceAtLeast(1).coerceAtMost(20)
                    item.copy(travellers = next)
                } else item
            }
            state.copy(cartItems = updated)
        }
        persistCurrentState()
    }

    fun removeFromCart(packageId: String) {
        _uiState.update { state ->
            state.copy(cartItems = state.cartItems.filterNot { it.packageId == packageId })
        }
        persistCurrentState()
        showToast("Removed from cart. Your wallet just exhaled.", ToastTone.ROAST)
    }

    // Checkout form updates
    fun updateCheckoutName(value: String) = _uiState.update { it.copy(checkoutName = value) }
    fun updateCheckoutEmail(value: String) = _uiState.update { it.copy(checkoutEmail = value) }
    fun updateCheckoutPhone(value: String) = _uiState.update { it.copy(checkoutPhone = value) }
    fun updateCheckoutDates(value: String) = _uiState.update { it.copy(checkoutDatesNote = value) }

    fun confirmSimulatedBooking() {
        val state = _uiState.value
        if (state.cartItems.isEmpty()) {
            showToast("Your cart is empty. Trying to book thin air?", ToastTone.ERROR)
            return
        }
        val name = state.checkoutName.trim()
        val email = state.checkoutEmail.trim()
        val phone = state.checkoutPhone.trim()
        val dates = state.checkoutDatesNote.trim()

        if (name.length < 2) {
            showToast("Enter your full name. 'Anonymous Escapee' isn't valid.", ToastTone.ERROR)
            return
        }
        if (!email.contains("@") || !email.contains(".")) {
            showToast("Enter a real email so we can spam your fake ticket.", ToastTone.ERROR)
            return
        }
        val digitsOnly = phone.filter { it.isDigit() }
        if (digitsOnly.length < 10) {
            showToast("Phone number needs at least 10 digits. Nice try.", ToastTone.ERROR)
            return
        }
        if (dates.isEmpty()) {
            showToast("Pick travel dates unless you're teleporting.", ToastTone.ERROR)
            return
        }

        val subtotal = state.cartSubtotalInr
        val discount = state.cartDiscountInr
        val total = state.cartFinalTotalInr
        val travellers = state.totalCartTravellers
        val destinationsSummary = state.cartItems.joinToString(" + ") { it.destinationName }

        viewModelScope.launch {
            _uiState.update {
                it.copy(dramaticLoadingMessage = "About to spend your savings? Respect. Simulating checkout...")
            }
            delay(950)
            val ref = "TT-2026-${Random.nextInt(1000, 9999)}"
            val nowText = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault()).format(Date())
            val record = BookingRecord(
                referenceCode = ref,
                fullName = name,
                email = email,
                phone = phone,
                destinationSummary = destinationsSummary,
                travelDatesSummary = dates,
                travellers = travellers,
                subtotalInr = subtotal,
                discountInr = discount,
                totalAmountInr = total,
                status = "Confirmed (Simulated)",
                createdAtDisplay = nowText,
                sarcasticNote = "Payment simulation successful. Your wallet may need emotional support."
            )
            _uiState.update {
                it.copy(
                    dramaticLoadingMessage = null,
                    bookings = listOf(record) + it.bookings,
                    cartItems = emptyList(),
                    confirmedBooking = record,
                    tripsSubTab = TripsSubTab.BOOKINGS
                )
            }
            persistCurrentState()
            showToast("Booking confirmed! आता फिरायला जा, काम नंतर कर.", ToastTone.SUCCESS)
        }
    }

    fun dismissConfirmedBooking() {
        _uiState.update { it.copy(confirmedBooking = null) }
    }

    fun openBookingDetails(record: BookingRecord) {
        _uiState.update { it.copy(detailBooking = record) }
    }

    fun closeBookingDetails() {
        _uiState.update { it.copy(detailBooking = null) }
    }

    fun requestCancelBooking(record: BookingRecord) {
        _uiState.update { it.copy(pendingCancelBooking = record) }
    }

    fun dismissCancelBooking() {
        _uiState.update { it.copy(pendingCancelBooking = null) }
    }

    fun confirmCancelBooking() {
        val target = _uiState.value.pendingCancelBooking ?: return
        _uiState.update { state ->
            val updated = state.bookings.map { booking ->
                if (booking.referenceCode == target.referenceCode) {
                    booking.copy(
                        status = "Cancelled (Cold Feet)",
                        sarcasticNote = "Cancelled. परत घरी बसणार? काय उपयोग मग!"
                    )
                } else booking
            }
            state.copy(
                bookings = updated,
                pendingCancelBooking = null,
                detailBooking = null
            )
        }
        persistCurrentState()
        showToast("Booking ${target.referenceCode} cancelled. Back to scrolling reels?", ToastTone.ROAST)
    }
}
