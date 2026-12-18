import {
  AccommodationTier,
  BudgetBreakdown,
  Destination,
  DestinationCategory,
  PackageCategory,
  RealityCheckSeverity,
  TravelPackage,
  TravelType,
} from '../types/travel';

export const NAV_TAGLINES = [
  'BIG DREAMS. QUESTIONABLE FINANCES.',
  'Your vacation is calling. Your wallet is crying.',
  'फिरायला जायचंय की फक्त Pinterest वर फोटो बघायचे?',
  'Budget: Limited. Attitude: Unlimited.',
];

export const HERO_ROASTS = [
  'Still scrolling Instagram travel reels? Embarrassing. Book something.',
  'ADULTHOOD CAN WAIT. MAYBE.',
  'उद्यापासून planning करू म्हणत बसू नकोस.',
];

export const DESTINATION_CATEGORIES: DestinationCategory[] = [
  'All',
  'Mountains',
  'Beaches',
  'Adventure',
  'International',
  'Heritage',
];

export const PACKAGE_CATEGORIES: PackageCategory[] = [
  'All',
  'Budget',
  'Premium',
  'Adventure',
  'Romantic',
  'Family',
];

export const ACCOMMODATION_TIERS: AccommodationTier[] = [
  {
    id: 'hostel',
    label: 'Hostel / Backpacker',
    multiplier: 1.0,
    sarcasticNote: 'Sharing Wi-Fi and snoring strangers. Character building.',
  },
  {
    id: 'comfort_3',
    label: '3★ Comfort',
    multiplier: 1.45,
    sarcasticNote: "Complimentary breakfast that's 80% toast. Respectable.",
  },
  {
    id: 'boutique_4',
    label: '4★ Boutique',
    multiplier: 2.1,
    sarcasticNote: "Aesthetic bathrobes you're legally not allowed to pack.",
  },
  {
    id: 'luxury_5',
    label: '5★ Luxury',
    multiplier: 3.3,
    sarcasticNote: 'Your credit card is currently hyperventilating.',
  },
];

export const DESTINATIONS: Destination[] = [
  {
    id: 'goa',
    name: 'Goa',
    region: 'India • Coastal Chaos',
    shortDescription:
      'Sunsets, rented scooters, and a Goa plan that might finally escape the group chat.',
    fullDescription:
      'Golden coastlines, Portuguese lanes in Fontainhas, beach shacks, and sunsets that make your Monday morning stand-up feel like a distant nightmare.',
    sarcasticRoast:
      "Escaping responsibilities again? Very predictable. Anyway, let's plan your vacation.",
    startingPrice: 12999,
    durationDays: 4,
    rating: 4.7,
    popularity: 98,
    categories: ['Beaches', 'Adventure'],
    image: '/images/hero-coastal.jpg',
    attractions: [
      'Chapora Fort Sunset Point',
      'Fontainhas Latin Quarter',
      'Palolem Crescent Beach',
      'Dudhsagar Waterfall Trail',
    ],
    suggestedActivities: [
      'Scooter chase across North Goa',
      'Kayaking at Palolem backwaters',
      'Sunset shack dinner & live acoustic set',
    ],
    dailyStayInr: 2600,
    baseTravelInr: 4500,
    dailyActivityInr: 1400,
    vibeBadge: 'Group Chat Survivor',
  },
  {
    id: 'manali',
    name: 'Manali',
    region: 'Himachal Pradesh • Mountains',
    shortDescription:
      'Pine forests, snow passes, and 400 blurry bonfire stories.',
    fullDescription:
      'Crisp Himalayan air, Solang Valley snow runs, Old Manali cafes with suspiciously good Wi-Fi, and riverside trails built for dramatic coat photos.',
    sarcasticRoast:
      'Another mountain? Do you have something against beaches? Fine, pack a hoodie.',
    startingPrice: 15499,
    durationDays: 5,
    rating: 4.8,
    popularity: 95,
    categories: ['Mountains', 'Adventure'],
    image: '/images/alpine-peaks.jpg',
    attractions: [
      'Solang Valley Snow Ridge',
      'Atal Tunnel & Sissu Lake',
      'Old Manali Cafe Street',
      'Hadimba Cedar Forest',
    ],
    suggestedActivities: [
      'Paragliding over Solang Valley',
      'Snow trek & hot Maggi pitstop',
      'Riverside café hopping',
    ],
    dailyStayInr: 2800,
    baseTravelInr: 6000,
    dailyActivityInr: 1800,
    vibeBadge: 'Main Character Snow',
  },
  {
    id: 'jaipur',
    name: 'Jaipur',
    region: 'Rajasthan • Royal Heritage',
    shortDescription:
      'Sandstone palaces, dramatic arches, and acting like royalty on a student budget.',
    fullDescription:
      'Pink City fortresses, Hawa Mahal breezes, sunlit stepwells, and rooftop thali feasts overlooking Amber Fort at dusk.',
    sarcasticRoast:
      'This destination costs money. Shocking, we know. Try not to buy a sword at the bazaar.',
    startingPrice: 13999,
    durationDays: 4,
    rating: 4.6,
    popularity: 88,
    categories: ['Heritage'],
    image: '/images/heritage-skyline.jpg',
    attractions: [
      'Amber Fort & Sheesh Mahal',
      'Hawa Mahal Facade',
      'Panna Meena Ka Kund',
      'Nahargarh Sunset Ramparts',
    ],
    suggestedActivities: [
      'Sunrise fort heritage walk',
      'Block-printing & pottery workshop',
      'Candlelit rooftop Rajasthani feast',
    ],
    dailyStayInr: 3000,
    baseTravelInr: 4800,
    dailyActivityInr: 1500,
    vibeBadge: 'Royal Aesthetic',
  },
  {
    id: 'kerala',
    name: 'Kerala',
    region: 'India • Tropical Backwaters',
    shortDescription:
      'Silent palm lagoons, houseboats, and ignoring Slack notifications in 4K.',
    fullDescription:
      'Emerald Alleppey canals, misty Munnar tea slopes, spice plantations, and warm lantern-lit houseboats drifting past coconut groves.',
    sarcasticRoast:
      'Your camera roll is about to become unbearable with coconut tree silhouettes.',
    startingPrice: 18999,
    durationDays: 5,
    rating: 4.9,
    popularity: 92,
    categories: ['Beaches', 'Heritage'],
    image: '/images/tropical-backwaters.jpg',
    attractions: [
      'Alleppey Backwater Canals',
      'Munnar Tea Estates',
      'Fort Kochi Chinese Fishing Nets',
      'Varkala Red Cliffs',
    ],
    suggestedActivities: [
      'Overnight luxury houseboat cruise',
      'Kathakali twilight performance',
      'Dawn spice & tea estate walk',
    ],
    dailyStayInr: 3500,
    baseTravelInr: 6500,
    dailyActivityInr: 1700,
    vibeBadge: 'Burnout Rehab',
  },
  {
    id: 'kashmir',
    name: 'Kashmir',
    region: 'Jammu & Kashmir • Alpine Heaven',
    shortDescription:
      "Glacial valleys, shikaras, and pretending you don't have pending emails.",
    fullDescription:
      "Dal Lake reflections, Gulmarg powder slopes, saffron fields in Pampore, and alpine meadows in Pahalgam that outshine every wallpaper you've ever saved.",
    sarcasticRoast:
      'Looking for inner peace? Start by putting your phone on airplane mode, hero.',
    startingPrice: 24999,
    durationDays: 6,
    rating: 4.9,
    popularity: 94,
    categories: ['Mountains'],
    image: '/images/alpine-peaks.jpg',
    attractions: [
      'Dal Lake Shikara Corridor',
      'Gulmarg Gondola Phase II',
      'Betaab Valley Pahalgam',
      'Mughal Shalimar Bagh',
    ],
    suggestedActivities: [
      'Twilight shikara glide with kahwa',
      'Gulmarg alpine gondola ride',
      'Pahalgam riverside pine trek',
    ],
    dailyStayInr: 4200,
    baseTravelInr: 9000,
    dailyActivityInr: 2200,
    vibeBadge: 'Peak Serenity',
  },
  {
    id: 'bali',
    name: 'Bali',
    region: 'Indonesia • Island Fever',
    shortDescription:
      "Cliffside pools, jungle swings, and 100% chance of posting 'blessed'.",
    fullDescription:
      'Uluwatu sea cliffs, emerald Ubud rice terraces, volcanic sunrises on Mount Batur, and coral sunsets over Nusa Penida.',
    sarcasticRoast:
      "Going to Bali to 'find yourself'? Spoiler: you're still the same person, just tan.",
    startingPrice: 58999,
    durationDays: 6,
    rating: 4.8,
    popularity: 96,
    categories: ['International', 'Beaches', 'Adventure'],
    image: '/images/hero-coastal.jpg',
    attractions: [
      'Uluwatu Cliff Temple',
      'Tegallalang Rice Terraces',
      'Nusa Penida Kelingking',
      'Mount Batur Sunrise Ridge',
    ],
    suggestedActivities: [
      'Mount Batur dawn jeep expedition',
      'Snorkelling with manta rays',
      'Floating breakfast & Balinese spa',
    ],
    dailyStayInr: 5500,
    baseTravelInr: 28000,
    dailyActivityInr: 3200,
    vibeBadge: 'LinkedIn Sabbatical',
  },
  {
    id: 'dubai',
    name: 'Dubai',
    region: 'UAE • Ultra Luxury',
    shortDescription:
      'Glittering towers, desert dunes, and spending like you own oil wells.',
    fullDescription:
      'Futuristic Downtown skylines, golden Lahbab desert safaris, marina yacht cruises, and architectural marvels built purely to flex.',
    sarcasticRoast:
      'Budget बघितलास का आधी? Everything here costs extra, including breathing near a mall.',
    startingPrice: 64999,
    durationDays: 5,
    rating: 4.7,
    popularity: 91,
    categories: ['International', 'Adventure'],
    image: '/images/heritage-skyline.jpg',
    attractions: [
      'Burj Khalifa Sky Deck',
      'Museum of the Future',
      'Al Fahidi Historic District',
      'Dubai Marina Yacht Pier',
    ],
    suggestedActivities: [
      'Red-dune 4x4 desert bash & BBQ',
      'Twilight Marina yacht cruise',
      'Old Dubai souk & abra boat hop',
    ],
    dailyStayInr: 7200,
    baseTravelInr: 24000,
    dailyActivityInr: 4500,
    vibeBadge: 'Wallet Trauma',
  },
  {
    id: 'paris',
    name: 'Paris',
    region: 'France • Romantic Delusion',
    shortDescription:
      'Croissants, twilight boulevards, and pretending euros are Monopoly money.',
    fullDescription:
      'Left Bank bistros, Seine river twilight cruises, Louvre masterpieces, and cobblestone Montmartre corners glowing after dusk.',
    sarcasticRoast:
      'Paris? Bold of you to convert INR to Euros without crying first.',
    startingPrice: 112999,
    durationDays: 6,
    rating: 4.9,
    popularity: 93,
    categories: ['International', 'Heritage'],
    image: '/images/heritage-skyline.jpg',
    attractions: [
      'Eiffel Tower Champ de Mars',
      'Louvre Glass Pyramid',
      'Montmartre Sacré-Cœur',
      'Seine River Twilight Promenade',
    ],
    suggestedActivities: [
      'Midnight Seine river glass-boat cruise',
      'Artisan boulangerie & pastry crawl',
      'Skip-the-line Louvre evening tour',
    ],
    dailyStayInr: 11000,
    baseTravelInr: 52000,
    dailyActivityInr: 5200,
    vibeBadge: 'Euro Panic',
  },
];

export const TRAVEL_PACKAGES: TravelPackage[] = [
  {
    id: 'pkg_goa_budget',
    title: 'Goa Broke-Bestie Hostel Hop',
    destinationId: 'goa',
    destinationName: 'Goa',
    category: 'Budget',
    days: 4,
    hotelCategory: 'Social Boutique Hostel & Beach Cabana',
    activities: [
      'North Goa fort sunset trail',
      'Palolem kayak session',
      'Beach shack crawl',
    ],
    transportInfo: 'AC Sleeper Bus / Express Rail + 2-Wheeler Rental',
    pricePerPerson: 12999,
    sarcasticTagline: "Cheap enough that the group chat can't flake. Probably.",
    image: '/images/hero-coastal.jpg',
  },
  {
    id: 'pkg_manali_adventure',
    title: 'Manali Snow-Burnout Escape',
    destinationId: 'manali',
    destinationName: 'Manali',
    category: 'Adventure',
    days: 5,
    hotelCategory: '3★ Cedar-Wood Mountain Chalet',
    activities: [
      'Solang Valley paragliding',
      'Atal Tunnel snow trek',
      'Bonfire & acoustic night',
    ],
    transportInfo: 'Overnight Volvo + Local 4x4 Snow SUV',
    pricePerPerson: 16999,
    sarcasticTagline: 'Freezing your toes off for 12 good Instagram photos.',
    image: '/images/alpine-peaks.jpg',
  },
  {
    id: 'pkg_jaipur_premium',
    title: 'Jaipur Royal Bankruptcy Tour',
    destinationId: 'jaipur',
    destinationName: 'Jaipur',
    category: 'Premium',
    days: 4,
    hotelCategory: '4★ Restored Heritage Haveli',
    activities: [
      'Amber Fort sunrise entry',
      'Private rooftop thali',
      'Stepwell photo walk',
    ],
    transportInfo: 'Flight / Express Rail + Private Chauffeur Sedan',
    pricePerPerson: 22499,
    sarcasticTagline: 'Live like a Maharaja for 96 hours before Monday arrives.',
    image: '/images/heritage-skyline.jpg',
  },
  {
    id: 'pkg_kerala_family',
    title: 'Kerala Backwater Detox (No Boss)',
    destinationId: 'kerala',
    destinationName: 'Kerala',
    category: 'Family',
    days: 5,
    hotelCategory: 'Private Luxury Houseboat + 4★ Tea Resort',
    activities: [
      'Alleppey canal overnight',
      'Munnar tea tasting',
      'Fort Kochi sunset walk',
    ],
    transportInfo: 'Domestic Flight + Private AC Innova',
    pricePerPerson: 24999,
    sarcasticTagline:
      "Even your relatives won't argue here. Mostly because they're napping.",
    image: '/images/tropical-backwaters.jpg',
  },
  {
    id: 'pkg_bali_romantic',
    title: "Bali 'I Quit My Job' Retreat",
    destinationId: 'bali',
    destinationName: 'Bali',
    category: 'Romantic',
    days: 6,
    hotelCategory: '4★ Cliffside Infinity Villa',
    activities: [
      'Uluwatu fire dance sunset',
      'Nusa Penida boat charter',
      'Couples jungle spa',
    ],
    transportInfo: 'Return Economy Flights + Private Island Transfers',
    pricePerPerson: 62999,
    sarcasticTagline:
      'Warning: may cause permanent refusal to return to your cubicle.',
    image: '/images/hero-coastal.jpg',
  },
  {
    id: 'pkg_dubai_premium',
    title: 'Dubai Gold-Plated Impulse Trip',
    destinationId: 'dubai',
    destinationName: 'Dubai',
    category: 'Premium',
    days: 5,
    hotelCategory: '5★ Marina Skyline Hotel',
    activities: [
      'Burj Khalifa 148th floor',
      'Desert dune bash & dinner',
      'Marina sunset yacht',
    ],
    transportInfo: 'Direct Return Flights + Airport Limo',
    pricePerPerson: 74999,
    sarcasticTagline: 'पैसे कमी आहेत, पण स्वप्नं मोठी आहेत. Respect!',
    image: '/images/heritage-skyline.jpg',
  },
  {
    id: 'pkg_paris_romantic',
    title: 'Paris Croissant & Credit Card Debt',
    destinationId: 'paris',
    destinationName: 'Paris',
    category: 'Romantic',
    days: 6,
    hotelCategory: '4★ Boutique Left Bank Suite',
    activities: [
      'Midnight Seine cruise',
      'Louvre evening access',
      'Montmartre pastry walk',
    ],
    transportInfo: 'Return International Flights + Paris Metro Pass',
    pricePerPerson: 124999,
    sarcasticTagline:
      "Your bank called. They said 'bon voyage' in a passive-aggressive tone.",
    image: '/images/heritage-skyline.jpg',
  },
];

export function formatInr(amount: number): string {
  return `₹${Math.round(amount).toLocaleString('en-IN')}`;
}

export function calculateTripBudget(params: {
  destination: Destination;
  days: number;
  travellers: number;
  accommodationTier: AccommodationTier;
  travelType: TravelType;
  enteredBudgetPerPerson: number;
}): BudgetBreakdown {
  const safeDays = Math.max(1, params.days);
  const safeTravellers = Math.max(1, params.travellers);
  const roomsNeeded = Math.max(1, Math.ceil(safeTravellers / 2));

  const accommodationCost = Math.round(
    params.destination.dailyStayInr *
      params.accommodationTier.multiplier *
      safeDays *
      roomsNeeded
  );

  const typeMultiplier: Record<TravelType, number> = {
    Solo: 1.05,
    Couple: 1.0,
    Friends: 0.92,
    Family: 0.95,
    'Corporate Escape': 1.15,
  };

  const travelCost = Math.round(
    params.destination.baseTravelInr *
      safeTravellers *
      typeMultiplier[params.travelType]
  );

  const activityCost =
    params.destination.dailyActivityInr * safeDays * safeTravellers;

  const totalEstimatedCost = accommodationCost + travelCost + activityCost;
  const costPerPerson = Math.round(totalEstimatedCost / safeTravellers);
  const ratio =
    costPerPerson > 0 ? params.enteredBudgetPerPerson / costPerPerson : 1;

  let realityCheckMessage: string;
  let severity: RealityCheckSeverity;

  if (ratio < 0.6) {
    severity = 'roast';
    realityCheckMessage = params.destination.categories.includes('International')
      ? 'Your dreams are international. Your budget is local. तुझा budget आणि तुझे dreams... वेगवेगळ्याच गोष्टी आहेत.'
      : `${params.destination.name} on ${formatInr(params.enteredBudgetPerPerson)}? Confidence is impressive. पैसे कमी आहेत, पण स्वप्नं मोठी आहेत. Respect!`;
  } else if (ratio < 0.95) {
    severity = 'warning';
    realityCheckMessage =
      'Budget बघितलास का आधी? Tight fit—you may have to skip overpriced airport coffee.';
  } else {
    severity = 'approved';
    realityCheckMessage =
      'Budget accepted. Reality not included. काय भारी! Finally, a decision.';
  }

  return {
    destinationName: params.destination.name,
    days: safeDays,
    travellers: safeTravellers,
    accommodationCost,
    travelCost,
    activityCost,
    totalEstimatedCost,
    costPerPerson,
    enteredBudgetPerPerson: params.enteredBudgetPerPerson,
    realityCheckMessage,
    severity,
  };
}
