package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Backpack
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.CardTravel
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.AppTab
import com.example.data.TripTortureCatalog
import com.example.data.TripsSubTab
import com.example.ui.TripTortureViewModel
import com.example.ui.components.BookingConfirmationModal
import com.example.ui.components.BookingDetailsDialog
import com.example.ui.components.CancelBookingConfirmDialog
import com.example.ui.components.DestinationDetailsModal
import com.example.ui.components.DramaticLoadingOverlay
import com.example.ui.components.EditItineraryDialog
import com.example.ui.components.ExitIntentionDialog
import com.example.ui.components.PackageDetailsModal
import com.example.ui.components.SarcasticToastBanner
import com.example.ui.components.SurpriseDestinationModal
import com.example.ui.components.TripTortureTopBar
import com.example.ui.screens.ExploreScreen
import com.example.ui.screens.ItineraryScreen
import com.example.ui.screens.PackagesScreen
import com.example.ui.screens.PlannerScreen
import com.example.ui.screens.TripsHubScreen
import com.example.ui.theme.CoralMutedContainer
import com.example.ui.theme.DeepBlueGrey
import com.example.ui.theme.MidnightNavy
import com.example.ui.theme.MutedGrey
import com.example.ui.theme.OffWhite
import com.example.ui.theme.TripTortureTheme
import com.example.ui.theme.VibrantCoral

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TripTortureTheme {
                TripTortureApp()
            }
        }
    }
}

@Composable
fun TripTortureApp(
    viewModel: TripTortureViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val currentTagline = TripTortureCatalog.navTaglines[uiState.navTaglineIndex]

    BackHandler(enabled = uiState.activeTab != AppTab.EXPLORE) {
        viewModel.navigateTo(AppTab.EXPLORE)
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(MidnightNavy, DeepBlueGrey.copy(alpha = 0.6f), MidnightNavy)
                )
            )
    ) {
        val useNavigationRail = maxWidth >= 840.dp

        Scaffold(
            containerColor = MidnightNavy.copy(alpha = 0f),
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            topBar = {
                TripTortureTopBar(
                    tagline = currentTagline,
                    wishlistCount = uiState.wishlistIds.size,
                    cartCount = uiState.cartItems.size,
                    bookingsCount = uiState.bookings.size,
                    onLogoClick = { viewModel.navigateTo(AppTab.EXPLORE) },
                    onWishlistClick = { viewModel.openTripsSubTab(TripsSubTab.WISHLIST) },
                    onCartClick = { viewModel.openTripsSubTab(TripsSubTab.CART) },
                    onBookingsClick = { viewModel.openTripsSubTab(TripsSubTab.BOOKINGS) }
                )
            },
            bottomBar = {
                if (!useNavigationRail) {
                    NavigationBar(
                        containerColor = DeepBlueGrey.copy(alpha = 0.96f),
                        windowInsets = WindowInsets.navigationBars
                    ) {
                        AppTab.entries.forEach { tab ->
                            val badgeCount = badgeForTab(tab, uiState.cartItems.size, uiState.itineraryItems.size)
                            NavigationBarItem(
                                selected = tab == uiState.activeTab,
                                onClick = { viewModel.navigateTo(tab) },
                                icon = {
                                    TabIconWithBadge(tab = tab, badgeCount = badgeCount)
                                },
                                label = { Text(tab.label) },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = VibrantCoral,
                                    selectedTextColor = VibrantCoral,
                                    indicatorColor = CoralMutedContainer,
                                    unselectedIconColor = MutedGrey,
                                    unselectedTextColor = MutedGrey
                                ),
                                modifier = Modifier.testTag("bottom_nav_${tab.name.lowercase()}")
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useNavigationRail) {
                    NavigationRail(
                        containerColor = DeepBlueGrey.copy(alpha = 0.92f),
                        modifier = Modifier.fillMaxHeight()
                    ) {
                        AppTab.entries.forEach { tab ->
                            val badgeCount = badgeForTab(tab, uiState.cartItems.size, uiState.itineraryItems.size)
                            NavigationRailItem(
                                selected = tab == uiState.activeTab,
                                onClick = { viewModel.navigateTo(tab) },
                                icon = { TabIconWithBadge(tab = tab, badgeCount = badgeCount) },
                                label = { Text(tab.label) },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = VibrantCoral,
                                    selectedTextColor = VibrantCoral,
                                    indicatorColor = CoralMutedContainer,
                                    unselectedIconColor = MutedGrey,
                                    unselectedTextColor = MutedGrey
                                )
                            )
                        }
                    }
                }

                Box(modifier = Modifier.weight(1f).fillMaxSize()) {
                    when (uiState.activeTab) {
                        AppTab.EXPLORE -> ExploreScreen(
                            uiState = uiState,
                            onSearchChange = viewModel::updateHeroSearch,
                            onExploreNow = viewModel::triggerExploreNow,
                            onSurpriseMe = viewModel::triggerSurpriseMe,
                            onSelectCategory = viewModel::selectCategory,
                            onSelectSort = viewModel::selectSort,
                            onOpenDestination = viewModel::openDestinationDetails,
                            onToggleWishlist = viewModel::toggleWishlist,
                            onNavigatePackages = { viewModel.navigateTo(AppTab.PACKAGES) },
                            onNavigatePlanner = { viewModel.navigateTo(AppTab.PLANNER) }
                        )

                        AppTab.PACKAGES -> PackagesScreen(
                            uiState = uiState,
                            onSelectCategory = viewModel::selectPackageCategory,
                            onViewDetails = viewModel::openPackageDetails,
                            onBookNow = { pkg ->
                                viewModel.addPackageToCart(pkg)
                                viewModel.openTripsSubTab(TripsSubTab.CART)
                            },
                            onNavigateExplore = { viewModel.navigateTo(AppTab.EXPLORE) },
                            onNavigatePlanner = { viewModel.navigateTo(AppTab.PLANNER) }
                        )

                        AppTab.PLANNER -> PlannerScreen(
                            uiState = uiState,
                            formatDate = viewModel::formatDate,
                            onSelectDestination = viewModel::updatePlannerDestination,
                            onSelectDeparture = viewModel::updatePlannerDeparture,
                            onSelectReturn = viewModel::updatePlannerReturn,
                            onChangeTravellers = viewModel::changePlannerTravellers,
                            onSelectTravelType = viewModel::updatePlannerTravelType,
                            onUpdateBudget = viewModel::updatePlannerBudget,
                            onSelectAccommodation = viewModel::updatePlannerAccommodation,
                            onCalculateBudget = viewModel::calculatePlannerBudget,
                            onAddToItinerary = viewModel::addPlannerToItinerary,
                            onResetPlanner = viewModel::requestResetPlanner,
                            onNavigateExplore = { viewModel.navigateTo(AppTab.EXPLORE) },
                            onNavigatePackages = { viewModel.navigateTo(AppTab.PACKAGES) }
                        )

                        AppTab.ITINERARY -> ItineraryScreen(
                            uiState = uiState,
                            onAddNewTrip = { viewModel.navigateTo(AppTab.PLANNER) },
                            onEditItem = viewModel::openEditItinerary,
                            onRemoveItem = viewModel::removeItineraryItem,
                            onSendToCart = viewModel::addItineraryItemToCart,
                            onNavigateExplore = { viewModel.navigateTo(AppTab.EXPLORE) },
                            onNavigatePackages = { viewModel.navigateTo(AppTab.PACKAGES) }
                        )

                        AppTab.TRIPS -> TripsHubScreen(
                            uiState = uiState,
                            onSelectSubTab = viewModel::openTripsSubTab,
                            onUpdateCartTravellers = viewModel::updateCartTravellers,
                            onRemoveFromCart = viewModel::removeFromCart,
                            onCheckoutNameChange = viewModel::updateCheckoutName,
                            onCheckoutEmailChange = viewModel::updateCheckoutEmail,
                            onCheckoutPhoneChange = viewModel::updateCheckoutPhone,
                            onCheckoutDatesChange = viewModel::updateCheckoutDates,
                            onConfirmSimulatedBooking = viewModel::confirmSimulatedBooking,
                            onOpenDestination = viewModel::openDestinationDetails,
                            onToggleWishlist = viewModel::toggleWishlist,
                            onOpenBookingDetails = viewModel::openBookingDetails,
                            onRequestCancelBooking = viewModel::requestCancelBooking,
                            onNavigateExplore = { viewModel.navigateTo(AppTab.EXPLORE) },
                            onNavigatePackages = { viewModel.navigateTo(AppTab.PACKAGES) },
                            onNavigatePlanner = { viewModel.navigateTo(AppTab.PLANNER) }
                        )
                    }

                    SarcasticToastBanner(
                        toast = uiState.activeToast,
                        onDismiss = viewModel::dismissToast,
                        modifier = Modifier
                            .align(Alignment.TopCenter)
                            .padding(top = 10.dp)
                    )
                }
            }
        }

        // Modals & Overlays
        uiState.detailDestination?.let { dest ->
            DestinationDetailsModal(
                destination = dest,
                isWishlisted = uiState.wishlistIds.contains(dest.id),
                onDismiss = viewModel::closeDestinationDetails,
                onToggleWishlist = { viewModel.toggleWishlist(dest.id) },
                onPlanCustomTrip = { viewModel.jumpToPlannerWithDestination(dest.id) },
                onBookPackage = { viewModel.addDestinationPackageToCart(dest.id) }
            )
        }

        uiState.detailPackage?.let { pkg ->
            PackageDetailsModal(
                pkg = pkg,
                onDismiss = viewModel::closePackageDetails,
                onBookNow = {
                    viewModel.addPackageToCart(pkg)
                    viewModel.openTripsSubTab(TripsSubTab.CART)
                }
            )
        }

        uiState.surpriseDestination?.let { dest ->
            SurpriseDestinationModal(
                destination = dest,
                message = uiState.surpriseMessage,
                isWishlisted = uiState.wishlistIds.contains(dest.id),
                onDismiss = viewModel::dismissSurpriseModal,
                onExplore = { viewModel.openDestinationDetails(dest) },
                onToggleWishlist = { viewModel.toggleWishlist(dest.id) },
                onSpinAgain = viewModel::triggerSurpriseMe
            )
        }

        uiState.editingItineraryItem?.let { item ->
            EditItineraryDialog(
                item = item,
                onDismiss = viewModel::closeEditItinerary,
                onSave = { dep, ret, trav, notes ->
                    viewModel.saveEditedItinerary(item.id, dep, ret, trav, notes)
                }
            )
        }

        if (uiState.showExitPlannerDialog) {
            ExitIntentionDialog(
                onContinuePlanning = viewModel::dismissExitPlanner,
                onLeaveAnyway = {
                    if (uiState.pendingTabAfterExit != null) {
                        viewModel.confirmExitPlanner()
                    } else {
                        viewModel.resetPlannerFields()
                    }
                }
            )
        }

        uiState.confirmedBooking?.let { record ->
            BookingConfirmationModal(
                booking = record,
                onDismiss = viewModel::dismissConfirmedBooking
            )
        }

        uiState.detailBooking?.let { record ->
            BookingDetailsDialog(
                booking = record,
                onDismiss = viewModel::closeBookingDetails,
                onCancelBooking = { viewModel.requestCancelBooking(record) }
            )
        }

        uiState.pendingCancelBooking?.let { record ->
            CancelBookingConfirmDialog(
                booking = record,
                onDismiss = viewModel::dismissCancelBooking,
                onConfirmCancel = viewModel::confirmCancelBooking
            )
        }

        DramaticLoadingOverlay(message = uiState.dramaticLoadingMessage)
    }
}

private fun badgeForTab(tab: AppTab, cartCount: Int, itineraryCount: Int): Int = when (tab) {
    AppTab.ITINERARY -> itineraryCount
    AppTab.TRIPS -> cartCount
    else -> 0
}

@Composable
private fun TabIconWithBadge(tab: AppTab, badgeCount: Int) {
    val icon = when (tab) {
        AppTab.EXPLORE -> Icons.Filled.Explore
        AppTab.PACKAGES -> Icons.Filled.CardTravel
        AppTab.PLANNER -> Icons.Filled.Calculate
        AppTab.ITINERARY -> Icons.Filled.Backpack
        AppTab.TRIPS -> Icons.Filled.ShoppingBag
    }
    if (badgeCount > 0) {
        BadgedBox(
            badge = {
                Badge(containerColor = VibrantCoral, contentColor = MidnightNavy) {
                    Text(if (badgeCount > 9) "9+" else badgeCount.toString())
                }
            }
        ) {
            Icon(icon, contentDescription = tab.label)
        }
    } else {
        Icon(icon, contentDescription = tab.label)
    }
}
