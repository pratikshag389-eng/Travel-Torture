package com.example.data

import androidx.annotation.DrawableRes
import com.squareup.moshi.JsonClass

enum class AppTab(val label: String) {
    EXPLORE("Explore"),
    PACKAGES("Packages"),
    PLANNER("Planner"),
    ITINERARY("Itinerary"),
    TRIPS("Trips")
}

enum class TripsSubTab(val label: String) {
    CART("Cart"),
    WISHLIST("Wishlist"),
    BOOKINGS("Bookings")
}

enum class DestinationCategory(val label: String) {
    ALL("All"),
    MOUNTAINS("Mountains"),
    BEACHES("Beaches"),
    ADVENTURE("Adventure"),
    INTERNATIONAL("International"),
    HERITAGE("Heritage")
}

enum class DestinationSort(val label: String) {
    POPULARITY("Popularity"),
    PRICE_LOW_HIGH("Price: Low to High"),
    PRICE_HIGH_LOW("Price: High to Low"),
    RATING("Rating")
}

enum class PackageCategory(val label: String) {
    ALL("All"),
    BUDGET("Budget"),
    PREMIUM("Premium"),
    ADVENTURE("Adventure"),
    ROMANTIC("Romantic"),
    FAMILY("Family")
}

enum class AccommodationTier(
    val label: String,
    val multiplier: Double,
    val sarcasticNote: String
) {
    HOSTEL("Hostel / Backpacker", 1.0, "Sharing Wi-Fi and snoring strangers. Character building."),
    COMFORT_3_STAR("3★ Comfort", 1.45, "Free breakfast that's mostly toast. Respectable."),
    BOUTIQUE_4_STAR("4★ Boutique", 2.1, "Aesthetic bathrobes you're not allowed to steal."),
    LUXURY_5_STAR("5★ Luxury", 3.3, "Your credit card is currently hyperventilating.")
}

enum class TravelType(val label: String) {
    SOLO("Solo"),
    COUPLE("Couple"),
    FRIENDS("Friends"),
    FAMILY("Family"),
    CORPORATE_ESCAPE("Corporate Escape")
}

data class Destination(
    val id: String,
    val name: String,
    val region: String,
    val shortDescription: String,
    val fullDescription: String,
    val sarcasticRoast: String,
    val startingPriceInr: Int,
    val defaultDays: Int,
    val rating: Double,
    val popularityScore: Int,
    val categories: List<DestinationCategory>,
    @DrawableRes val imageResId: Int,
    val attractions: List<String>,
    val suggestedActivities: List<String>,
    val realisticDailyStayInr: Int,
    val baseTravelCostInr: Int,
    val dailyActivityCostInr: Int,
    val vibeBadge: String
)

data class TravelPackage(
    val id: String,
    val title: String,
    val destinationId: String,
    val destinationName: String,
    val category: PackageCategory,
    val days: Int,
    val hotelCategory: String,
    val transportInfo: String,
    val activities: List<String>,
    val pricePerPersonInr: Int,
    val sarcasticTagline: String,
    @DrawableRes val imageResId: Int
)

enum class RealityCheckSeverity {
    ROAST,
    WARNING,
    APPROVED
}

data class BudgetBreakdown(
    val destinationName: String,
    val days: Int,
    val travellers: Int,
    val accommodationCostInr: Int,
    val travelCostInr: Int,
    val activityCostInr: Int,
    val totalEstimatedCostInr: Int,
    val costPerPersonInr: Int,
    val enteredBudgetPerPersonInr: Int,
    val realityCheckMessage: String,
    val severity: RealityCheckSeverity
)

@JsonClass(generateAdapter = true)
data class ItineraryItem(
    val id: String,
    val destinationId: String,
    val destinationName: String,
    val departureDate: String,
    val returnDate: String,
    val travellers: Int,
    val travelType: String,
    val accommodationTier: String,
    val linkedPackageTitle: String? = null,
    val estimatedTotalInr: Int,
    val notes: String = ""
)

@JsonClass(generateAdapter = true)
data class CartItem(
    val packageId: String,
    val title: String,
    val destinationId: String,
    val destinationName: String,
    val days: Int,
    val pricePerPersonInr: Int,
    val travellers: Int,
    val travelDatesSummary: String,
    val imageResName: String
)

@JsonClass(generateAdapter = true)
data class BookingRecord(
    val referenceCode: String,
    val fullName: String,
    val email: String,
    val phone: String,
    val destinationSummary: String,
    val travelDatesSummary: String,
    val travellers: Int,
    val subtotalInr: Int,
    val discountInr: Int,
    val totalAmountInr: Int,
    val status: String,
    val createdAtDisplay: String,
    val sarcasticNote: String
)

@JsonClass(generateAdapter = true)
data class PersistedStore(
    val wishlistIds: List<String> = emptyList(),
    val itineraryItems: List<ItineraryItem> = emptyList(),
    val cartItems: List<CartItem> = emptyList(),
    val bookings: List<BookingRecord> = emptyList()
)

enum class ToastTone {
    INFO,
    SUCCESS,
    ERROR,
    ROAST
}

data class SarcasticToast(
    val id: Long,
    val message: String,
    val tone: ToastTone
)
