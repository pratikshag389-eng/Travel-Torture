package com.example.data

import androidx.annotation.DrawableRes
import com.example.R
import java.text.NumberFormat
import java.util.Locale
import kotlin.math.roundToInt

object TripTortureCatalog {

    val navTaglines = listOf(
        "Planning to escape? We support bad decisions.",
        "Home is where the Wi-Fi is. But okay, travel.",
        "Your wallet is already nervous.",
        "फिरायला जायचंय की फक्त विचार करायचाय?"
    )

    val heroSubRoasts = listOf(
        "Still scrolling Instagram travel reels? Embarrassing. Book something.",
        "Your boss won't miss you. Probably.",
        "उद्यापासून planning करू म्हणत बसू नकोस."
    )

    val marathiZingers = listOf(
        "काय भारी! Finally, a decision.",
        "इतका विचार? Trip आहे, लग्न नाही!",
        "पैसे कमी आहेत, पण स्वप्नं मोठी आहेत. Respect!",
        "परत घरी बसणार? काय उपयोग मग!",
        "Budget बघितलास का आधी?",
        "चल आता, फिरून ये!",
        "उद्यापासून planning करू म्हणत बसू नकोस.",
        "तुझा budget आणि तुझे dreams... वेगवेगळ्याच गोष्टी आहेत.",
        "बस्स! आता तरी destination ठरव.",
        "फिरायला जायचंय की फक्त विचार करायचाय?"
    )

    val destinations: List<Destination> = listOf(
        Destination(
            id = "goa",
            name = "Goa",
            region = "India • Coastal Chaos",
            shortDescription = "Sunsets, scooters, and a Goa plan that might actually happen this time.",
            fullDescription = "Golden coastlines, Portuguese lanes in Fontainhas, beach shacks, and nightlife that makes your Monday morning stand-up feel like a distant nightmare.",
            sarcasticRoast = "Escaping responsibilities again? Very predictable. Anyway, let's plan your vacation.",
            startingPriceInr = 12999,
            defaultDays = 4,
            rating = 4.7,
            popularityScore = 98,
            categories = listOf(DestinationCategory.BEACHES, DestinationCategory.ADVENTURE),
            imageResId = R.drawable.hero_coastal_twilight_1797597298434,
            attractions = listOf(
                "Chapora Fort Sunset Point",
                "Fontainhas Latin Quarter",
                "Palolem Crescent Beach",
                "Dudhsagar Waterfall Trail"
            ),
            suggestedActivities = listOf(
                "Scooter chase across North Goa",
                "Kayaking at Palolem backwaters",
                "Sunset shack dinner & live acoustic set"
            ),
            realisticDailyStayInr = 2600,
            baseTravelCostInr = 4500,
            dailyActivityCostInr = 1400,
            vibeBadge = "Friends Group Survivor"
        ),
        Destination(
            id = "manali",
            name = "Manali",
            region = "Himachal Pradesh • Mountains",
            shortDescription = "Pine forests, snow passes, and 400 blurry bonfire stories.",
            fullDescription = "Crisp Himalayan air, Solang Valley snow runs, Old Manali cafes with suspiciously fast Wi-Fi, and riverside trails built for dramatic coat photos.",
            sarcasticRoast = "Another mountain? Do you have something against beaches? Fine, pack a hoodie.",
            startingPriceInr = 15499,
            defaultDays = 5,
            rating = 4.8,
            popularityScore = 95,
            categories = listOf(DestinationCategory.MOUNTAINS, DestinationCategory.ADVENTURE),
            imageResId = R.drawable.dest_alpine_peaks_1797597299506,
            attractions = listOf(
                "Solang Valley Snow Ridge",
                "Atal Tunnel & Sissu Lake",
                "Old Manali Cafe Street",
                "Hadimba Cedar Forest"
            ),
            suggestedActivities = listOf(
                "Paragliding over Solang Valley",
                "Snow trek & hot Maggi pitstop",
                "Riverside café hopping"
            ),
            realisticDailyStayInr = 2800,
            baseTravelCostInr = 6000,
            dailyActivityCostInr = 1800,
            vibeBadge = "Main Character Snow"
        ),
        Destination(
            id = "jaipur",
            name = "Jaipur",
            region = "Rajasthan • Royal Heritage",
            shortDescription = "Sandstone palaces, dramatic arches, and acting like royalty on a student budget.",
            fullDescription = "Pink City fortresses, Hawa Mahal breezes, sunlit stepwells, and rooftop thali feasts overlooking Amber Fort at dusk.",
            sarcasticRoast = "This destination costs money. Shocking, we know. Try not to buy a sword at the bazaar.",
            startingPriceInr = 13999,
            defaultDays = 4,
            rating = 4.6,
            popularityScore = 88,
            categories = listOf(DestinationCategory.HERITAGE),
            imageResId = R.drawable.dest_heritage_skyline_1797597301950,
            attractions = listOf(
                "Amber Fort & Sheesh Mahal",
                "Hawa Mahal Facade",
                "Panna Meena Ka Kund",
                "Nahargarh Sunset Ramparts"
            ),
            suggestedActivities = listOf(
                "Sunrise fort heritage walk",
                "Block-printing & pottery workshop",
                "Candlelit rooftop Rajasthani feast"
            ),
            realisticDailyStayInr = 3000,
            baseTravelCostInr = 4800,
            dailyActivityCostInr = 1500,
            vibeBadge = "Royal Aesthetic"
        ),
        Destination(
            id = "kerala",
            name = "Kerala",
            region = "India • Tropical Backwaters",
            shortDescription = "Silent palm lagoons, houseboats, and ignoring Slack notifications in 4K.",
            fullDescription = "Emerald Alleppey canals, misty Munnar tea slopes, spice plantations, and warm lantern-lit houseboats drifting past coconut groves.",
            sarcasticRoast = "Your camera roll is about to become unbearable with coconut tree silhouettes.",
            startingPriceInr = 18999,
            defaultDays = 5,
            rating = 4.9,
            popularityScore = 92,
            categories = listOf(DestinationCategory.BEACHES, DestinationCategory.HERITAGE),
            imageResId = R.drawable.dest_tropical_backwaters_1797597298855,
            attractions = listOf(
                "Alleppey Backwater Canals",
                "Munnar Tea Estates",
                "Fort Kochi Chinese Fishing Nets",
                "Varkala Red Cliffs"
            ),
            suggestedActivities = listOf(
                "Overnight luxury houseboat cruise",
                "Kathakali twilight performance",
                "Dawn spice & tea estate walk"
            ),
            realisticDailyStayInr = 3500,
            baseTravelCostInr = 6500,
            dailyActivityCostInr = 1700,
            vibeBadge = "Burnout Rehab"
        ),
        Destination(
            id = "kashmir",
            name = "Kashmir",
            region = "Jammu & Kashmir • Alpine Heaven",
            shortDescription = "Glacial valleys, shikaras, and pretending you don't have pending emails.",
            fullDescription = "Dal Lake reflections, Gulmarg powder slopes, saffron fields in Pampore, and alpine meadows in Pahalgam that outshine every wallpaper you've ever saved.",
            sarcasticRoast = "Looking for inner peace? Start by putting your phone on airplane mode, hero.",
            startingPriceInr = 24999,
            defaultDays = 6,
            rating = 4.9,
            popularityScore = 94,
            categories = listOf(DestinationCategory.MOUNTAINS),
            imageResId = R.drawable.dest_alpine_peaks_1797597299506,
            attractions = listOf(
                "Dal Lake Shikara Corridor",
                "Gulmarg Gondola Phase II",
                "Betaab Valley Pahalgam",
                "Mughal Shalimar Bagh"
            ),
            suggestedActivities = listOf(
                "Twilight shikara glide with kahwa",
                "Gulmarg alpine gondola ride",
                "Pahalgam riverside pony & pine trek"
            ),
            realisticDailyStayInr = 4200,
            baseTravelCostInr = 9000,
            dailyActivityCostInr = 2200,
            vibeBadge = "Peak Serenity"
        ),
        Destination(
            id = "bali",
            name = "Bali",
            region = "Indonesia • Island Fever",
            shortDescription = "Cliffside pools, jungle swings, and 100% chance of posting 'blessed'.",
            fullDescription = "Uluwatu sea cliffs, emerald Ubud rice terraces, volcanic sunrises on Mount Batur, and coral sunsets over Nusa Penida.",
            sarcasticRoast = "Going to Bali to 'find yourself'? Spoiler: you're still the same person, just tan.",
            startingPriceInr = 58999,
            defaultDays = 6,
            rating = 4.8,
            popularityScore = 96,
            categories = listOf(
                DestinationCategory.INTERNATIONAL,
                DestinationCategory.BEACHES,
                DestinationCategory.ADVENTURE
            ),
            imageResId = R.drawable.hero_coastal_twilight_1797597298434,
            attractions = listOf(
                "Uluwatu Cliff Temple",
                "Tegallalang Rice Terraces",
                "Nusa Penida Kelingking",
                "Mount Batur Sunrise Ridge"
            ),
            suggestedActivities = listOf(
                "Mount Batur dawn jeep expedition",
                "Snorkelling with manta rays",
                "Floating breakfast & Balinese spa"
            ),
            realisticDailyStayInr = 5500,
            baseTravelCostInr = 28000,
            dailyActivityCostInr = 3200,
            vibeBadge = "LinkedIn Sabbatical"
        ),
        Destination(
            id = "dubai",
            name = "Dubai",
            region = "UAE • Ultra Luxury",
            shortDescription = "Glittering towers, desert dunes, and spending like you own oil wells.",
            fullDescription = "Futuristic Downtown skylines, golden Lahbab desert safaris, marina yacht cruises, and architectural marvels built purely to flex.",
            sarcasticRoast = "Budget बघितलास का आधी? Everything here costs extra, including breathing near a mall.",
            startingPriceInr = 64999,
            defaultDays = 5,
            rating = 4.7,
            popularityScore = 91,
            categories = listOf(DestinationCategory.INTERNATIONAL, DestinationCategory.ADVENTURE),
            imageResId = R.drawable.dest_heritage_skyline_1797597301950,
            attractions = listOf(
                "Burj Khalifa Sky Deck",
                "Museum of the Future",
                "Al Fahidi Historic District",
                "Dubai Marina Yacht Pier"
            ),
            suggestedActivities = listOf(
                "Red-dune 4x4 desert bash & BBQ",
                "Twilight Marina yacht cruise",
                "Old Dubai souk & abra boat hop"
            ),
            realisticDailyStayInr = 7200,
            baseTravelCostInr = 24000,
            dailyActivityCostInr = 4500,
            vibeBadge = "Wallet Trauma"
        ),
        Destination(
            id = "paris",
            name = "Paris",
            region = "France • Romantic Delusion",
            shortDescription = "Croissants, twilight boulevards, and pretending euros are Monopoly money.",
            fullDescription = "Left Bank bistros, Seine river twilight cruises, Louvre masterpieces, and cobblestone Montmartre corners glowing after dusk.",
            sarcasticRoast = "Paris? Bold of you to convert INR to Euros without crying first.",
            startingPriceInr = 112999,
            defaultDays = 6,
            rating = 4.9,
            popularityScore = 93,
            categories = listOf(DestinationCategory.INTERNATIONAL, DestinationCategory.HERITAGE),
            imageResId = R.drawable.dest_heritage_skyline_1797597301950,
            attractions = listOf(
                "Eiffel Tower Champ de Mars",
                "Louvre Glass Pyramid",
                "Montmartre Sacré-Cœur",
                "Seine River Twilight Promenade"
            ),
            suggestedActivities = listOf(
                "Midnight Seine river glass-boat cruise",
                "Artisan boulangerie & pastry crawl",
                "Skip-the-line Louvre evening tour"
            ),
            realisticDailyStayInr = 11000,
            baseTravelCostInr = 52000,
            dailyActivityCostInr = 5200,
            vibeBadge = "Euro Panic"
        )
    )

    val packages: List<TravelPackage> = listOf(
        TravelPackage(
            id = "pkg_goa_budget",
            title = "Goa Broke-Bestie Hostel Hop",
            destinationId = "goa",
            destinationName = "Goa",
            category = PackageCategory.BUDGET,
            days = 4,
            hotelCategory = "Social Boutique Hostel & Beach Cabana",
            transportInfo = "AC Sleeper Bus / Economy Rail + 2-Wheeler Rental",
            activities = listOf("North Goa fort sunset trail", "Palolem kayak session", "Beach shack crawl"),
            pricePerPersonInr = 12999,
            sarcasticTagline = "Cheap enough that the group chat can't flake. Probably.",
            imageResId = R.drawable.hero_coastal_twilight_1797597298434
        ),
        TravelPackage(
            id = "pkg_manali_adventure",
            title = "Manali Snow-Burnout Escape",
            destinationId = "manali",
            destinationName = "Manali",
            category = PackageCategory.ADVENTURE,
            days = 5,
            hotelCategory = "3★ Cedar-Wood Mountain Chalet",
            transportInfo = "Overnight Volvo + Local 4x4 Snow SUV",
            activities = listOf("Solang paragliding", "Atal Tunnel snow trek", "Bonfire & acoustic night"),
            pricePerPersonInr = 16999,
            sarcasticTagline = "Freezing your toes off for 12 good Instagram photos.",
            imageResId = R.drawable.dest_alpine_peaks_1797597299506
        ),
        TravelPackage(
            id = "pkg_jaipur_premium",
            title = "Jaipur Royal Bankruptcy Tour",
            destinationId = "jaipur",
            destinationName = "Jaipur",
            category = PackageCategory.PREMIUM,
            days = 4,
            hotelCategory = "4★ Restored Heritage Haveli",
            transportInfo = "Flight / Express Rail + Private Chauffeur Sedan",
            activities = listOf("Amber Fort sunrise entry", "Private rooftop thali", "Stepwell photo walk"),
            pricePerPersonInr = 22499,
            sarcasticTagline = "Live like a Maharaja for 96 hours before Monday arrives.",
            imageResId = R.drawable.dest_heritage_skyline_1797597301950
        ),
        TravelPackage(
            id = "pkg_kerala_family",
            title = "Kerala Backwater Detox (No Boss)",
            destinationId = "kerala",
            destinationName = "Kerala",
            category = PackageCategory.FAMILY,
            days = 5,
            hotelCategory = "Private Luxury Houseboat + 4★ Tea Resort",
            transportInfo = "Domestic Flight + Private AC Innova",
            activities = listOf("Alleppey canal overnight", "Munnar tea tasting", "Fort Kochi sunset walk"),
            pricePerPersonInr = 24999,
            sarcasticTagline = "Even your relatives won't argue here. Mostly because they're napping.",
            imageResId = R.drawable.dest_tropical_backwaters_1797597298855
        ),
        TravelPackage(
            id = "pkg_bali_romantic",
            title = "Bali 'I Quit My Job' Retreat",
            destinationId = "bali",
            destinationName = "Bali",
            category = PackageCategory.ROMANTIC,
            days = 6,
            hotelCategory = "4★ Cliffside Infinity Villa",
            transportInfo = "Return Economy Flights + Private Island Transfers",
            activities = listOf("Uluwatu fire dance sunset", "Nusa Penida boat charter", "Couples jungle spa"),
            pricePerPersonInr = 62999,
            sarcasticTagline = "Warning: may cause permanent refusal to return to your cubicle.",
            imageResId = R.drawable.hero_coastal_twilight_1797597298434
        ),
        TravelPackage(
            id = "pkg_dubai_premium",
            title = "Dubai Gold-Plated Impulse Trip",
            destinationId = "dubai",
            destinationName = "Dubai",
            category = PackageCategory.PREMIUM,
            days = 5,
            hotelCategory = "5★ Marina Skyline Hotel",
            transportInfo = "Direct Return Flights + Airport Limo",
            activities = listOf("Burj Khalifa 148th floor", "Desert dune bash & dinner", "Marina sunset yacht"),
            pricePerPersonInr = 74999,
            sarcasticTagline = "पैसे कमी आहेत, पण स्वप्नं मोठी आहेत. Respect!",
            imageResId = R.drawable.dest_heritage_skyline_1797597301950
        ),
        TravelPackage(
            id = "pkg_paris_romantic",
            title = "Paris Croissant & Credit Card Debt",
            destinationId = "paris",
            destinationName = "Paris",
            category = PackageCategory.ROMANTIC,
            days = 6,
            hotelCategory = "4★ Boutique Left Bank Suite",
            transportInfo = "Return International Flights + Paris Metro Pass",
            activities = listOf("Midnight Seine cruise", "Louvre evening access", "Montmartre pastry walk"),
            pricePerPersonInr = 124999,
            sarcasticTagline = "Your bank called. They said 'bon voyage' in a passive-aggressive tone.",
            imageResId = R.drawable.dest_heritage_skyline_1797597301950
        )
    )

    fun destinationById(id: String): Destination =
        destinations.firstOrNull { it.id == id } ?: destinations.first()

    fun imageResNameForId(@DrawableRes resId: Int): String = when (resId) {
        R.drawable.hero_coastal_twilight_1797597298434 -> "hero_coastal_twilight_1797597298434"
        R.drawable.dest_alpine_peaks_1797597299506 -> "dest_alpine_peaks_1797597299506"
        R.drawable.dest_tropical_backwaters_1797597298855 -> "dest_tropical_backwaters_1797597298855"
        else -> "dest_heritage_skyline_1797597301950"
    }

    @DrawableRes
    fun drawableForName(name: String): Int = when (name) {
        "hero_coastal_twilight_1797597298434" -> R.drawable.hero_coastal_twilight_1797597298434
        "dest_alpine_peaks_1797597299506" -> R.drawable.dest_alpine_peaks_1797597299506
        "dest_tropical_backwaters_1797597298855" -> R.drawable.dest_tropical_backwaters_1797597298855
        else -> R.drawable.dest_heritage_skyline_1797597301950
    }

    fun formatInr(amount: Int): String {
        val formatter = NumberFormat.getNumberInstance(Locale("en", "IN"))
        return "₹${formatter.format(amount)}"
    }

    fun calculateBudget(
        destination: Destination,
        days: Int,
        travellers: Int,
        accommodationTier: AccommodationTier,
        travelType: TravelType,
        enteredBudgetPerPersonInr: Int
    ): BudgetBreakdown {
        val safeDays = days.coerceAtLeast(1)
        val safeTravellers = travellers.coerceAtLeast(1)
        val roomsNeeded = ((safeTravellers + 1) / 2).coerceAtLeast(1)

        val accommodationCost =
            (destination.realisticDailyStayInr * accommodationTier.multiplier * safeDays * roomsNeeded)
                .roundToInt()

        val typeMultiplier = when (travelType) {
            TravelType.SOLO -> 1.05
            TravelType.COUPLE -> 1.0
            TravelType.FRIENDS -> 0.92
            TravelType.FAMILY -> 0.95
            TravelType.CORPORATE_ESCAPE -> 1.15
        }
        val travelCost = (destination.baseTravelCostInr * safeTravellers * typeMultiplier).roundToInt()
        val activityCost = destination.dailyActivityCostInr * safeDays * safeTravellers

        val totalEstimatedCost = accommodationCost + travelCost + activityCost
        val costPerPerson = (totalEstimatedCost.toDouble() / safeTravellers).roundToInt()

        val ratio = if (costPerPerson > 0) {
            enteredBudgetPerPersonInr.toDouble() / costPerPerson.toDouble()
        } else 1.0

        val (message, severity) = when {
            ratio < 0.60 -> {
                val msg = if (destination.categories.contains(DestinationCategory.INTERNATIONAL)) {
                    "Your dreams are international. Your budget is local. तुझा budget आणि तुझे dreams... वेगवेगळ्याच गोष्टी आहेत."
                } else {
                    "${destination.name} on ${formatInr(enteredBudgetPerPersonInr)}? Confidence is impressive. पैसे कमी आहेत, पण स्वप्नं मोठी आहेत. Respect!"
                }
                msg to RealityCheckSeverity.ROAST
            }
            ratio < 0.95 -> {
                "Budget बघितलास का आधी? Tight fit—you might have to skip overpriced airport coffee." to RealityCheckSeverity.WARNING
            }
            else -> {
                "Budget accepted. Reality not included. काय भारी! Finally, a decision." to RealityCheckSeverity.APPROVED
            }
        }

        return BudgetBreakdown(
            destinationName = destination.name,
            days = safeDays,
            travellers = safeTravellers,
            accommodationCostInr = accommodationCost,
            travelCostInr = travelCost,
            activityCostInr = activityCost,
            totalEstimatedCostInr = totalEstimatedCost,
            costPerPersonInr = costPerPerson,
            enteredBudgetPerPersonInr = enteredBudgetPerPersonInr,
            realityCheckMessage = message,
            severity = severity
        )
    }
}
