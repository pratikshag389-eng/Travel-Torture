import { useMemo, useState } from 'react';
import {
  BookingRecord,
  CartItem,
  Destination,
  DestinationCategory,
  DestinationSort,
  ItineraryItem,
  PackageCategory,
  ToastItem,
  ToastTone,
  TravelPackage,
} from './types/travel';
import {
  DESTINATIONS,
  NAV_TAGLINES,
  TRAVEL_PACKAGES,
} from './data/travelData';
import { useLocalStorage } from './hooks/useLocalStorage';
import { Navbar } from './components/Navbar';
import { HeroSection } from './components/HeroSection';
import { DestinationExplorer } from './components/DestinationExplorer';
import { PackagesSection } from './components/PackagesSection';
import { TripPlanner } from './components/TripPlanner';
import { ItinerarySection } from './components/ItinerarySection';
import { WishlistSection } from './components/WishlistSection';
import { BookingsSection } from './components/BookingsSection';
import { CartDrawer } from './components/CartDrawer';
import {
  BookingConfirmationModal,
  DestinationModal,
  DramaticLoader,
  Footer,
  PackageModal,
  SurpriseModal,
  ToastContainer,
} from './components/ModalsAndOverlays';

export default function App() {
  const [wishlistIds, setWishlistIds] = useLocalStorage<string[]>(
    'tt_wishlist_v1',
    []
  );
  const [itineraryItems, setItineraryItems] = useLocalStorage<ItineraryItem[]>(
    'tt_itinerary_v1',
    []
  );
  const [cartItems, setCartItems] = useLocalStorage<CartItem[]>(
    'tt_cart_v1',
    []
  );
  const [bookings, setBookings] = useLocalStorage<BookingRecord[]>(
    'tt_bookings_v1',
    []
  );

  const [taglineIndex, setTaglineIndex] = useState(0);
  const [searchQuery, setSearchQuery] = useState('');
  const [selectedCategory, setSelectedCategory] =
    useState<DestinationCategory>('All');
  const [selectedSort, setSelectedSort] =
    useState<DestinationSort>('popularity');
  const [selectedPkgCategory, setSelectedPkgCategory] =
    useState<PackageCategory>('All');
  const [plannerDestId, setPlannerDestId] = useState('goa');

  const [detailDest, setDetailDest] = useState<Destination | null>(null);
  const [detailPkg, setDetailPkg] = useState<TravelPackage | null>(null);
  const [surpriseState, setSurpriseState] = useState<{
    dest: Destination;
    msg: string;
  } | null>(null);
  const [confirmedBooking, setConfirmedBooking] =
    useState<BookingRecord | null>(null);
  const [cartOpen, setCartOpen] = useState(false);
  const [loadingMsg, setLoadingMsg] = useState<string | null>(null);
  const [toasts, setToasts] = useState<ToastItem[]>([]);

  const showToast = (message: string, tone: ToastTone = 'roast') => {
    const id = Date.now() + Math.random();
    setToasts((prev) => [...prev.slice(-2), { id, message, tone }]);
    window.setTimeout(() => {
      setToasts((prev) => prev.filter((t) => t.id !== id));
    }, 3800);
  };

  const dismissToast = (id: number) => {
    setToasts((prev) => prev.filter((t) => t.id !== id));
  };

  const triggerLoading = (message: string, callback: () => void) => {
    setLoadingMsg(message);
    window.setTimeout(() => {
      setLoadingMsg(null);
      callback();
    }, 700);
  };

  const scrollToSection = (sectionId: string) => {
    setTaglineIndex((i) => (i + 1) % NAV_TAGLINES.length);
    const el = document.getElementById(sectionId);
    if (el) {
      el.scrollIntoView({ behavior: 'smooth', block: 'start' });
    }
  };

  const filteredDestinations = useMemo(() => {
    const q = searchQuery.trim().toLowerCase();
    const list = DESTINATIONS.filter((d) => {
      const catOk =
        selectedCategory === 'All' || d.categories.includes(selectedCategory);
      const qOk =
        !q ||
        d.name.toLowerCase().includes(q) ||
        d.region.toLowerCase().includes(q) ||
        d.shortDescription.toLowerCase().includes(q);
      return catOk && qOk;
    });

    return [...list].sort((a, b) => {
      switch (selectedSort) {
        case 'price_asc':
          return a.startingPrice - b.startingPrice;
        case 'price_desc':
          return b.startingPrice - a.startingPrice;
        case 'rating':
          return b.rating - a.rating;
        case 'popularity':
        default:
          return b.popularity - a.popularity;
      }
    });
  }, [searchQuery, selectedCategory, selectedSort]);

  const filteredPackages = useMemo(() => {
    return TRAVEL_PACKAGES.filter(
      (p) =>
        selectedPkgCategory === 'All' || p.category === selectedPkgCategory
    );
  }, [selectedPkgCategory]);

  const savedDestinations = useMemo(() => {
    return DESTINATIONS.filter((d) => wishlistIds.includes(d.id));
  }, [wishlistIds]);

  const handleToggleWishlist = (destId: string) => {
    const dest = DESTINATIONS.find((d) => d.id === destId);
    const name = dest?.name ?? 'destination';
    if (wishlistIds.includes(destId)) {
      setWishlistIds((prev) => prev.filter((id) => id !== destId));
      showToast(`Giving up on ${name} already? Interesting.`, 'roast');
    } else {
      setWishlistIds((prev) => [...prev, destId]);
      showToast(
        `Another dream (${name}) added to the collection.`,
        'success'
      );
    }
  };

  const handleSurpriseMe = () => {
    triggerLoading('Asking your future self for permission...', () => {
      const chosen =
        DESTINATIONS[Math.floor(Math.random() * DESTINATIONS.length)];
      const messages = [
        `Fate chose ${chosen.name}. Don't argue with destiny.`,
        `Surprise! You are emotionally obligated to visit ${chosen.name} now.`,
        `काय भारी! The universe spun the wheel and landed on ${chosen.name}.`,
      ];
      const msg = messages[Math.floor(Math.random() * messages.length)];
      setSurpriseState({ dest: chosen, msg });
    });
  };

  const handleSelectCategory = (cat: DestinationCategory) => {
    setSelectedCategory(cat);
    const roasts: Record<DestinationCategory, string> = {
      All: 'Showing all 8 ways to drain your savings.',
      Mountains: 'Another mountain? Do you have something against beaches?',
      Beaches: 'Sunburn and sand in your shoes. Bold choice.',
      Adventure: 'Adventure mode. Please sign our imaginary waiver.',
      International: 'Look at Mr. Worldwide browsing international trips.',
      Heritage: 'Forts and palaces? Very cultured of you.',
    };
    showToast(roasts[cat], 'info');
  };

  const handleAddPackageToCart = (
    pkg: TravelPackage,
    travellersCount = 2,
    travelDates = `Next Month • ${pkg.days} Days`
  ) => {
    setCartItems((prev) => {
      const existing = prev.find((i) => i.packageId === pkg.id);
      if (existing) {
        return prev.map((i) =>
          i.packageId === pkg.id
            ? { ...i, travellers: i.travellers + 1 }
            : i
        );
      }
      return [
        ...prev,
        {
          packageId: pkg.id,
          title: pkg.title,
          destinationId: pkg.destinationId,
          destinationName: pkg.destinationName,
          days: pkg.days,
          pricePerPerson: pkg.pricePerPerson,
          travellers: travellersCount,
          travelDates,
          image: pkg.image,
        },
      ];
    });
    setDetailPkg(null);
    setDetailDest(null);
    setCartOpen(true);
    showToast(
      `Commitment issues detected. ${pkg.title} added anyway.`,
      'success'
    );
  };

  const handleBookDestinationPackage = (destId: string) => {
    const pkg = TRAVEL_PACKAGES.find((p) => p.destinationId === destId);
    if (pkg) {
      handleAddPackageToCart(pkg);
    } else {
      setDetailDest(null);
      setPlannerDestId(destId);
      scrollToSection('planner');
      showToast(
        'No pre-built package for this one—build it in Trip Planner!',
        'info'
      );
    }
  };

  return (
    <div className="min-h-screen bg-[#101116] text-[#F3EFE5]">
      <Navbar
        tagline={NAV_TAGLINES[taglineIndex]}
        wishlistCount={wishlistIds.length}
        cartCount={cartItems.length}
        bookingsCount={bookings.length}
        itineraryCount={itineraryItems.length}
        onNavigateSection={scrollToSection}
        onOpenCart={() => setCartOpen(true)}
      />

      <main>
        <HeroSection
          searchQuery={searchQuery}
          onSearchChange={setSearchQuery}
          onExploreNow={() => {
            scrollToSection('destinations');
            if (!searchQuery.trim()) {
              showToast('Finally, some productive scrolling.', 'roast');
            } else if (filteredDestinations.length === 0) {
              showToast(
                `No results for "${searchQuery}". Even Google Maps gave up.`,
                'error'
              );
            } else {
              showToast(
                `Found ${filteredDestinations.length} match(es) for "${searchQuery}".`,
                'info'
              );
            }
          }}
          onSurpriseMe={handleSurpriseMe}
        />

        <DestinationExplorer
          destinations={filteredDestinations}
          searchQuery={searchQuery}
          selectedCategory={selectedCategory}
          selectedSort={selectedSort}
          wishlistIds={wishlistIds}
          onSelectCategory={handleSelectCategory}
          onSelectSort={(sort) => {
            setSelectedSort(sort);
            showToast('Reshuffling your priorities...', 'info');
          }}
          onResetFilters={() => {
            setSearchQuery('');
            setSelectedCategory('All');
          }}
          onOpenDetails={(d) => setDetailDest(d)}
          onToggleWishlist={handleToggleWishlist}
        />

        <PackagesSection
          packages={filteredPackages}
          selectedCategory={selectedPkgCategory}
          onSelectCategory={setSelectedPkgCategory}
          onViewDetails={(p) => setDetailPkg(p)}
          onBookNow={(p) => handleAddPackageToCart(p)}
        />

        <TripPlanner
          selectedDestinationId={plannerDestId}
          onSelectDestinationId={setPlannerDestId}
          onShowToast={showToast}
          onTriggerLoading={triggerLoading}
          onAddToItinerary={(newItem) => {
            const matchedPkg = TRAVEL_PACKAGES.find(
              (p) => p.destinationId === newItem.destinationId
            )?.title;
            const record: ItineraryItem = {
              id: `${Date.now()}-${Math.random().toString(36).slice(2, 7)}`,
              ...newItem,
              linkedPackageTitle: matchedPkg,
            };
            setItineraryItems((prev) => [record, ...prev]);
            showToast(
              `काय भारी! ${newItem.destinationName} added to My Itinerary.`,
              'success'
            );
            scrollToSection('itinerary');
          }}
        />

        <ItinerarySection
          items={itineraryItems}
          onEditItem={(id, updates) => {
            setItineraryItems((prev) =>
              prev.map((item) => {
                if (item.id !== id) return item;
                const perPerson =
                  item.estimatedTotal / Math.max(1, item.travellers);
                return {
                  ...item,
                  ...updates,
                  estimatedTotal: Math.round(perPerson * updates.travellers),
                };
              })
            );
            showToast(
              'Itinerary updated. Still cheaper than therapy.',
              'success'
            );
          }}
          onRemoveItem={(id) => {
            setItineraryItems((prev) => prev.filter((item) => item.id !== id));
            showToast(
              'Removed from itinerary. Commitment issues confirmed.',
              'roast'
            );
          }}
          onBookMatchingPackage={(item) => {
            const pkg = TRAVEL_PACKAGES.find(
              (p) => p.destinationId === item.destinationId
            );
            if (pkg) {
              handleAddPackageToCart(
                pkg,
                item.travellers,
                `${item.departureDate} → ${item.returnDate}`
              );
            } else {
              showToast(
                `No matching package for ${item.destinationName}.`,
                'error'
              );
            }
          }}
          onJumpToPlanner={() => scrollToSection('planner')}
        />

        <WishlistSection
          savedDestinations={savedDestinations}
          onOpenDetails={(d) => setDetailDest(d)}
          onRemoveWishlist={handleToggleWishlist}
          onJumpToExplore={() => scrollToSection('destinations')}
        />

        <BookingsSection
          bookings={bookings}
          onCancelBooking={(refCode) => {
            setBookings((prev) =>
              prev.map((b) =>
                b.referenceCode === refCode
                  ? {
                      ...b,
                      status: 'Cancelled (Cold Feet)',
                      sarcasticNote:
                        'Cancelled. परत घरी बसणार? काय उपयोग मग!',
                    }
                  : b
              )
            );
            showToast(
              `Booking ${refCode} cancelled. Back to scrolling reels?`,
              'roast'
            );
          }}
          onJumpToPackages={() => scrollToSection('packages')}
        />
      </main>

      <Footer onNavigateSection={scrollToSection} />

      <DestinationModal
        destination={detailDest}
        isWishlisted={
          detailDest ? wishlistIds.includes(detailDest.id) : false
        }
        onClose={() => setDetailDest(null)}
        onToggleWishlist={handleToggleWishlist}
        onPlanTrip={(destId) => {
          setDetailDest(null);
          setPlannerDestId(destId);
          scrollToSection('planner');
          showToast(
            'इतका विचार? आधी destination ठरव! Loaded into Planner.',
            'info'
          );
        }}
        onBookPackage={handleBookDestinationPackage}
      />

      <PackageModal
        pkg={detailPkg}
        onClose={() => setDetailPkg(null)}
        onBookNow={(p) => handleAddPackageToCart(p)}
      />

      <SurpriseModal
        destination={surpriseState?.dest ?? null}
        message={surpriseState?.msg ?? ''}
        isWishlisted={
          surpriseState ? wishlistIds.includes(surpriseState.dest.id) : false
        }
        onClose={() => setSurpriseState(null)}
        onExplore={(d) => {
          setSurpriseState(null);
          setDetailDest(d);
        }}
        onToggleWishlist={handleToggleWishlist}
        onSpinAgain={handleSurpriseMe}
      />

      <CartDrawer
        isOpen={cartOpen}
        items={cartItems}
        onClose={() => setCartOpen(false)}
        onUpdateTravellers={(pkgId, delta) => {
          setCartItems((prev) =>
            prev.map((item) =>
              item.packageId === pkgId
                ? {
                    ...item,
                    travellers: Math.min(20, Math.max(1, item.travellers + delta)),
                  }
                : item
            )
          );
        }}
        onRemoveItem={(pkgId) => {
          setCartItems((prev) => prev.filter((i) => i.packageId !== pkgId));
          showToast('Removed from cart. Your wallet just exhaled.', 'roast');
        }}
        onShowToast={showToast}
        onTriggerLoading={triggerLoading}
        onConfirmBooking={(record) => {
          setBookings((prev) => [record, ...prev]);
          setCartItems([]);
          setCartOpen(false);
          setConfirmedBooking(record);
          showToast(
            'Booking confirmed! आता फिरायला जा, काम नंतर कर.',
            'success'
          );
        }}
      />

      <BookingConfirmationModal
        booking={confirmedBooking}
        onClose={() => {
          setConfirmedBooking(null);
          scrollToSection('bookings');
        }}
      />

      <DramaticLoader message={loadingMsg} />
      <ToastContainer toasts={toasts} onDismiss={dismissToast} />
    </div>
  );
}
