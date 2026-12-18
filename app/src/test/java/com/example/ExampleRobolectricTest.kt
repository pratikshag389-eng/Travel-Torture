package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.BookingRecord
import com.example.data.PersistedStore
import com.example.data.TripTortureRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @Test
    fun `read string from context`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("Trip Torture", appName)
    }

    @Test
    fun `repository persists wishlist and bookings locally`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val repo = TripTortureRepository(context)
        val booking = BookingRecord(
            referenceCode = "TT-2026-1234",
            fullName = "Aarav Kulkarni",
            email = "aarav@example.com",
            phone = "9876543210",
            destinationSummary = "Goa",
            travelDatesSummary = "10 Jan - 14 Jan",
            travellers = 2,
            subtotalInr = 25998,
            discountInr = 1300,
            totalAmountInr = 24698,
            status = "Confirmed (Simulated)",
            createdAtDisplay = "Today",
            sarcasticNote = "Test"
        )
        repo.saveStore(
            PersistedStore(
                wishlistIds = listOf("goa", "paris"),
                bookings = listOf(booking)
            )
        )
        val reloaded = repo.loadStore()
        assertTrue(reloaded.wishlistIds.containsAll(listOf("goa", "paris")))
        assertEquals(1, reloaded.bookings.size)
        assertEquals("TT-2026-1234", reloaded.bookings.first().referenceCode)
    }
}
