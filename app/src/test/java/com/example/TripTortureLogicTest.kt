package com.example

import com.example.data.AccommodationTier
import com.example.data.RealityCheckSeverity
import com.example.data.TravelType
import com.example.data.TripTortureCatalog
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TripTortureLogicTest {

    @Test
    fun catalogHasAllRequiredDestinationsAndPackages() {
        val names = TripTortureCatalog.destinations.map { it.name }
        assertTrue(names.containsAll(listOf("Goa", "Manali", "Jaipur", "Kerala", "Kashmir", "Bali", "Dubai", "Paris")))
        assertTrue(TripTortureCatalog.packages.size >= 6)
    }

    @Test
    fun budgetRealityCheckRoastsUnrealisticInternationalBudget() {
        val paris = TripTortureCatalog.destinationById("paris")
        val breakdown = TripTortureCatalog.calculateBudget(
            destination = paris,
            days = 6,
            travellers = 2,
            accommodationTier = AccommodationTier.BOUTIQUE_4_STAR,
            travelType = TravelType.COUPLE,
            enteredBudgetPerPersonInr = 10000
        )
        assertEquals(RealityCheckSeverity.ROAST, breakdown.severity)
        assertTrue(breakdown.totalEstimatedCostInr > 100000)
        assertTrue(breakdown.realityCheckMessage.contains("international", ignoreCase = true))
    }

    @Test
    fun budgetRealityCheckApprovesGenerousBudget() {
        val goa = TripTortureCatalog.destinationById("goa")
        val breakdown = TripTortureCatalog.calculateBudget(
            destination = goa,
            days = 4,
            travellers = 2,
            accommodationTier = AccommodationTier.HOSTEL,
            travelType = TravelType.FRIENDS,
            enteredBudgetPerPersonInr = 50000
        )
        assertEquals(RealityCheckSeverity.APPROVED, breakdown.severity)
        assertTrue(breakdown.totalEstimatedCostInr == breakdown.accommodationCostInr + breakdown.travelCostInr + breakdown.activityCostInr)
    }
}
