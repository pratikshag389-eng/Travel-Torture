export type DestinationCategory =
  | 'All'
  | 'Mountains'
  | 'Beaches'
  | 'Adventure'
  | 'International'
  | 'Heritage';

export type DestinationSort =
  | 'popularity'
  | 'price_asc'
  | 'price_desc'
  | 'rating';

export type PackageCategory =
  | 'All'
  | 'Budget'
  | 'Premium'
  | 'Adventure'
  | 'Romantic'
  | 'Family';

export type TravelType =
  | 'Solo'
  | 'Couple'
  | 'Friends'
  | 'Family'
  | 'Corporate Escape';

export type AccommodationTierId =
  | 'hostel'
  | 'comfort_3'
  | 'boutique_4'
  | 'luxury_5';

export interface AccommodationTier {
  id: AccommodationTierId;
  label: string;
  multiplier: number;
  sarcasticNote: string;
}

export interface Destination {
  id: string;
  name: string;
  region: string;
  shortDescription: string;
  fullDescription: string;
  sarcasticRoast: string;
  startingPrice: number;
  durationDays: number;
  rating: number;
  popularity: number;
  categories: Exclude<DestinationCategory, 'All'>[];
  image: string;
  attractions: string[];
  suggestedActivities: string[];
  dailyStayInr: number;
  baseTravelInr: number;
  dailyActivityInr: number;
  vibeBadge: string;
}

export interface TravelPackage {
  id: string;
  title: string;
  destinationId: string;
  destinationName: string;
  category: Exclude<PackageCategory, 'All'>;
  days: number;
  hotelCategory: string;
  activities: string[];
  transportInfo: string;
  pricePerPerson: number;
  sarcasticTagline: string;
  image: string;
}

export type RealityCheckSeverity = 'roast' | 'warning' | 'approved';

export interface BudgetBreakdown {
  destinationName: string;
  days: number;
  travellers: number;
  accommodationCost: number;
  travelCost: number;
  activityCost: number;
  totalEstimatedCost: number;
  costPerPerson: number;
  enteredBudgetPerPerson: number;
  realityCheckMessage: string;
  severity: RealityCheckSeverity;
}

export interface ItineraryItem {
  id: string;
  destinationId: string;
  destinationName: string;
  departureDate: string;
  returnDate: string;
  travellers: number;
  travelType: TravelType;
  accommodationLabel: string;
  linkedPackageTitle?: string;
  estimatedTotal: number;
  notes: string;
}

export interface CartItem {
  packageId: string;
  title: string;
  destinationId: string;
  destinationName: string;
  days: number;
  pricePerPerson: number;
  travellers: number;
  travelDates: string;
  image: string;
}

export interface BookingRecord {
  referenceCode: string;
  fullName: string;
  email: string;
  phone: string;
  destinationSummary: string;
  travelDates: string;
  travellers: number;
  subtotal: number;
  discount: number;
  totalAmount: number;
  status: 'Confirmed (Simulated)' | 'Cancelled (Cold Feet)';
  createdAt: string;
  sarcasticNote: string;
}

export type ToastTone = 'success' | 'error' | 'info' | 'roast';

export interface ToastItem {
  id: number;
  message: string;
  tone: ToastTone;
}
