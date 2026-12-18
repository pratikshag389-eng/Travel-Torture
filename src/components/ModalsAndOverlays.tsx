import React from 'react';
import {
  X,
  Heart,
  MapPin,
  Dices,
  CheckCircle2,
  Sparkles,
  AlertCircle,
  PlaneTakeoff,
  Github,
  Instagram,
  Twitter,
  ShoppingBag,
} from 'lucide-react';
import {
  BookingRecord,
  Destination,
  ToastItem,
  TravelPackage,
} from '../types/travel';
import { formatInr } from '../data/travelData';

export const DestinationModal: React.FC<{
  destination: Destination | null;
  isWishlisted: boolean;
  onClose: () => void;
  onToggleWishlist: (id: string) => void;
  onPlanTrip: (id: string) => void;
  onBookPackage: (destId: string) => void;
}> = ({
  destination,
  isWishlisted,
  onClose,
  onToggleWishlist,
  onPlanTrip,
  onBookPackage,
}) => {
  if (!destination) return null;

  return (
    <div className="fixed inset-0 z-50 flex items-center justify-center bg-black/80 p-4 backdrop-blur-sm">
      <div className="editorial-glass animate-fade-up max-h-[90vh] w-full max-w-2xl overflow-y-auto rounded-[2rem]">
        <div className="relative h-64">
          <img
            src={destination.image}
            alt={destination.name}
            className="h-full w-full object-cover"
          />
          <div className="absolute inset-0 bg-gradient-to-t from-[#101116] via-transparent to-transparent" />
          <button
            type="button"
            onClick={onClose}
            aria-label="Close modal"
            className="absolute top-4 right-4 rounded-full bg-[#101116]/85 p-2 text-[#F3EFE5] hover:bg-[#C7F464] hover:text-[#101116]"
          >
            <X className="h-5 w-5" />
          </button>
          <div className="absolute right-6 bottom-4 left-6">
            <p className="font-mono-code flex items-center gap-1.5 text-xs font-bold text-[#B9A5FF]">
              <MapPin className="h-3.5 w-3.5" />
              {destination.region}
            </p>
            <h3 className="font-display text-3xl font-extrabold text-[#F3EFE5]">
              {destination.name}
            </h3>
          </div>
        </div>

        <div className="space-y-5 p-6">
          <div className="rounded-2xl border border-[#FF695A]/50 bg-[#FF695A]/12 p-4 text-sm font-semibold text-[#F3EFE5]">
            “{destination.sarcasticRoast}”
          </div>

          <p className="text-sm leading-relaxed text-[#F3EFE5]/80">
            {destination.fullDescription}
          </p>

          <div className="grid gap-4 sm:grid-cols-2">
            <div>
              <h4 className="font-mono-code text-xs font-bold text-[#C7F464] uppercase">
                Top Attractions
              </h4>
              <ul className="mt-2 space-y-1.5 text-sm text-[#858B98]">
                {destination.attractions.map((a) => (
                  <li key={a}>• {a}</li>
                ))}
              </ul>
            </div>
            <div>
              <h4 className="font-mono-code text-xs font-bold text-[#B9A5FF] uppercase">
                Suggested Activities
              </h4>
              <ul className="mt-2 space-y-1.5 text-sm text-[#F3EFE5]/85">
                {destination.suggestedActivities.map((act) => (
                  <li key={act}>• {act}</li>
                ))}
              </ul>
            </div>
          </div>

          <div className="flex flex-wrap items-center justify-between gap-4 border-t border-[#F3EFE5]/15 pt-4">
            <div>
              <span className="font-mono-code block text-[10px] text-[#858B98] uppercase">
                Packages Starting From
              </span>
              <span className="font-mono-code text-xl font-extrabold text-[#C7F464]">
                {formatInr(destination.startingPrice)} •{' '}
                {destination.durationDays} Days
              </span>
            </div>

            <div className="flex flex-wrap gap-2">
              <button
                type="button"
                onClick={() => onToggleWishlist(destination.id)}
                className="inline-flex items-center gap-1.5 rounded-full border border-[#F3EFE5]/20 px-4 py-2.5 text-xs font-bold text-[#F3EFE5] hover:border-[#FF695A]"
              >
                <Heart
                  className={`h-4 w-4 ${
                    isWishlisted ? 'fill-[#FF695A] text-[#FF695A]' : ''
                  }`}
                />
                {isWishlisted ? 'Saved' : 'Wishlist'}
              </button>
              <button
                type="button"
                onClick={() => onPlanTrip(destination.id)}
                className="rounded-full border border-[#B9A5FF] px-4 py-2.5 text-xs font-bold text-[#B9A5FF] hover:bg-[#B9A5FF] hover:text-[#101116]"
              >
                Plan Custom Trip
              </button>
              <button
                type="button"
                onClick={() => onBookPackage(destination.id)}
                className="rounded-full bg-[#C7F464] px-5 py-2.5 text-xs font-extrabold text-[#101116] hover:bg-[#d6f97f]"
              >
                Book Package
              </button>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
};

export const PackageModal: React.FC<{
  pkg: TravelPackage | null;
  onClose: () => void;
  onBookNow: (pkg: TravelPackage) => void;
}> = ({ pkg, onClose, onBookNow }) => {
  if (!pkg) return null;

  return (
    <div className="fixed inset-0 z-50 flex items-center justify-center bg-black/80 p-4 backdrop-blur-sm">
      <div className="editorial-glass animate-fade-up w-full max-w-lg rounded-[2rem] p-6">
        <div className="flex items-center justify-between">
          <span className="font-mono-code rounded-full bg-[#B9A5FF] px-3 py-1 text-[10px] font-extrabold text-[#101116] uppercase">
            {pkg.category} • {pkg.days} Days
          </span>
          <button
            type="button"
            onClick={onClose}
            className="rounded-full p-1.5 text-[#858B98] hover:text-[#F3EFE5]"
          >
            <X className="h-5 w-5" />
          </button>
        </div>
        <h3 className="font-display mt-3 text-2xl font-extrabold text-[#F3EFE5]">
          {pkg.title}
        </h3>
        <p className="mt-1.5 text-sm font-medium text-[#FF695A]">
          “{pkg.sarcasticTagline}”
        </p>
        <div className="mt-4 space-y-2 text-sm text-[#858B98]">
          <p>
            <strong className="text-[#F3EFE5]">Destination:</strong>{' '}
            {pkg.destinationName}
          </p>
          <p>
            <strong className="text-[#F3EFE5]">Stay:</strong>{' '}
            {pkg.hotelCategory}
          </p>
          <p>
            <strong className="text-[#F3EFE5]">Transport:</strong>{' '}
            {pkg.transportInfo}
          </p>
        </div>
        <div className="mt-4">
          <p className="font-mono-code text-xs font-bold text-[#C7F464] uppercase">
            Included Activities
          </p>
          <ul className="mt-1.5 space-y-1 text-sm text-[#F3EFE5]/85">
            {pkg.activities.map((a) => (
              <li key={a}>• {a}</li>
            ))}
          </ul>
        </div>
        <div className="mt-6 flex items-center justify-between border-t border-dashed border-[#F3EFE5]/20 pt-4">
          <span className="font-mono-code text-xl font-extrabold text-[#C7F464]">
            {formatInr(pkg.pricePerPerson)} / person
          </span>
          <button
            type="button"
            onClick={() => onBookNow(pkg)}
            className="inline-flex items-center gap-2 rounded-full bg-[#C7F464] px-5 py-2.5 text-xs font-extrabold text-[#101116]"
          >
            <ShoppingBag className="h-4 w-4" />
            Add to Cart
          </button>
        </div>
      </div>
    </div>
  );
};

export const SurpriseModal: React.FC<{
  destination: Destination | null;
  message: string;
  isWishlisted: boolean;
  onClose: () => void;
  onExplore: (dest: Destination) => void;
  onToggleWishlist: (id: string) => void;
  onSpinAgain: () => void;
}> = ({
  destination,
  message,
  isWishlisted,
  onClose,
  onExplore,
  onToggleWishlist,
  onSpinAgain,
}) => {
  if (!destination) return null;

  return (
    <div className="fixed inset-0 z-50 flex items-center justify-center bg-black/80 p-4 backdrop-blur-sm">
      <div className="emerald-glass animate-fade-up w-full max-w-md rounded-[2rem] border border-[#C7F464]/50 p-6">
        <div className="flex items-center justify-between">
          <span className="font-mono-code inline-flex items-center gap-1.5 text-xs font-bold text-[#C7F464]">
            <Dices className="h-4 w-4" />
            DESTINY HAS SPOKEN
          </span>
          <button
            type="button"
            onClick={onClose}
            className="rounded-full p-1 text-[#858B98] hover:text-[#F3EFE5]"
          >
            <X className="h-5 w-5" />
          </button>
        </div>
        <img
          src={destination.image}
          alt={destination.name}
          className="mt-4 h-44 w-full rounded-2xl object-cover"
        />
        <h3 className="font-display mt-4 text-3xl font-extrabold text-[#F3EFE5]">
          {destination.name}
        </h3>
        <p className="mt-1 text-sm font-semibold text-[#B9A5FF]">{message}</p>
        <div className="mt-5 flex gap-2.5">
          <button
            type="button"
            onClick={() => onToggleWishlist(destination.id)}
            className="inline-flex flex-1 items-center justify-center gap-1.5 rounded-full border border-[#F3EFE5]/20 py-2.5 text-xs font-bold text-[#F3EFE5]"
          >
            <Heart
              className={`h-4 w-4 ${
                isWishlisted ? 'fill-[#FF695A] text-[#FF695A]' : ''
              }`}
            />
            {isWishlisted ? 'Wishlisted' : 'Add to Wishlist'}
          </button>
          <button
            type="button"
            onClick={() => onExplore(destination)}
            className="flex-1 rounded-full bg-[#C7F464] py-2.5 text-xs font-extrabold text-[#101116]"
          >
            Explore Details
          </button>
        </div>
        <button
          type="button"
          onClick={onSpinAgain}
          className="mt-3 w-full text-center text-xs font-bold text-[#FF695A] hover:underline"
        >
          Spin Again (Still Indecisive?)
        </button>
      </div>
    </div>
  );
};

export const BookingConfirmationModal: React.FC<{
  booking: BookingRecord | null;
  onClose: () => void;
}> = ({ booking, onClose }) => {
  if (!booking) return null;

  return (
    <div className="fixed inset-0 z-50 flex items-center justify-center bg-black/85 p-4 backdrop-blur-md">
      <div className="emerald-glass animate-fade-up w-full max-w-md rounded-[2rem] border border-[#C7F464]/70 p-7 text-center">
        {/* Animated Concentric Success Indicator */}
        <div className="relative mx-auto flex h-20 w-20 items-center justify-center">
          <span className="absolute inset-0 animate-ping rounded-full bg-[#C7F464]/25" />
          <span className="animate-pop-success relative flex h-16 w-16 items-center justify-center rounded-full bg-[#C7F464] text-[#101116] shadow-lg shadow-[#C7F464]/30">
            <CheckCircle2 className="h-9 w-9" />
          </span>
        </div>

        <span className="font-mono-code mt-4 inline-block rounded-full bg-[#B9A5FF]/20 px-3 py-1 text-[10px] font-bold tracking-widest text-[#B9A5FF] uppercase">
          SIMULATED BOOKING CONFIRMED
        </span>

        <h3 className="font-display mt-3 text-2xl font-extrabold text-[#F3EFE5]">
          Booking confirmed! आता फिरायला जा, काम नंतर कर.
        </h3>
        <p className="mt-1.5 text-sm font-medium text-[#C7F464]">
          {booking.sarcasticNote}
        </p>

        <div className="mt-5 space-y-2 rounded-2xl border border-[#F3EFE5]/15 bg-[#101116]/90 p-4 text-left text-sm">
          <p className="font-mono-code font-bold text-[#B9A5FF]">
            Reference: {booking.referenceCode}
          </p>
          <p className="text-[#F3EFE5]">
            Destination: {booking.destinationSummary}
          </p>
          <p className="text-[#858B98]">Dates: {booking.travelDates}</p>
          <p className="text-[#858B98]">Travellers: {booking.travellers}</p>
          <p className="border-t border-dashed border-[#F3EFE5]/20 pt-2 font-mono-code font-extrabold text-[#C7F464]">
            Simulated Total: {formatInr(booking.totalAmount)}
          </p>
        </div>

        <p className="mt-3 text-[11px] text-[#858B98]">
          Simulated booking only — no real travel reservation or payment was
          made.
        </p>

        <button
          type="button"
          onClick={onClose}
          className="mt-5 w-full rounded-full bg-[#C7F464] py-3.5 text-sm font-extrabold text-[#101116] transition hover:bg-[#d6f97f]"
        >
          View in My Bookings
        </button>
      </div>
    </div>
  );
};

export const DramaticLoader: React.FC<{ message: string | null }> = ({
  message,
}) => {
  if (!message) return null;

  return (
    <div className="fixed inset-0 z-50 flex items-center justify-center bg-[#101116]/88 p-4 backdrop-blur-md">
      <div className="emerald-glass max-w-sm rounded-[2rem] border border-[#C7F464]/50 p-8 text-center">
        <div className="mx-auto h-12 w-12 animate-spin rounded-full border-4 border-[#161920] border-t-[#C7F464] border-r-[#B9A5FF]" />
        <p className="font-mono-code mt-5 text-[11px] font-bold tracking-widest text-[#B9A5FF] uppercase">
          HOLD YOUR BREATH
        </p>
        <p className="mt-2 text-base font-bold text-[#F3EFE5]">{message}</p>
      </div>
    </div>
  );
};

export const ToastContainer: React.FC<{
  toasts: ToastItem[];
  onDismiss: (id: number) => void;
}> = ({ toasts, onDismiss }) => {
  if (toasts.length === 0) return null;

  return (
    <div className="fixed right-4 bottom-4 z-50 flex w-full max-w-sm flex-col gap-2.5 pl-4">
      {toasts.map((toast) => {
        const border =
          toast.tone === 'error'
            ? 'border-[#FF695A]'
            : toast.tone === 'success'
            ? 'border-[#C7F464]'
            : 'border-[#B9A5FF]';
        return (
          <div
            key={toast.id}
            className={`editorial-glass animate-fade-up flex items-start gap-3 rounded-2xl border ${border} p-3.5 shadow-2xl`}
          >
            {toast.tone === 'error' ? (
              <AlertCircle className="mt-0.5 h-4 w-4 shrink-0 text-[#FF695A]" />
            ) : toast.tone === 'success' ? (
              <CheckCircle2 className="mt-0.5 h-4 w-4 shrink-0 text-[#C7F464]" />
            ) : (
              <Sparkles className="mt-0.5 h-4 w-4 shrink-0 text-[#B9A5FF]" />
            )}
            <p className="flex-1 text-xs leading-relaxed font-semibold text-[#F3EFE5]">
              {toast.message}
            </p>
            <button
              type="button"
              onClick={() => onDismiss(toast.id)}
              aria-label="Dismiss notification"
              className="text-[#858B98] hover:text-[#F3EFE5]"
            >
              <X className="h-4 w-4" />
            </button>
          </div>
        );
      })}
    </div>
  );
};

export const Footer: React.FC<{
  onNavigateSection: (id: string) => void;
}> = ({ onNavigateSection }) => (
  <footer className="border-t border-[#F3EFE5]/10 bg-[#101116] py-14">
    <div className="mx-auto max-w-7xl px-4 sm:px-6 lg:px-8">
      <div className="grid gap-10 md:grid-cols-3">
        <div>
          <div className="flex items-center gap-3">
            <span className="flex h-10 w-10 items-center justify-center rounded-2xl bg-[#C7F464] text-[#101116]">
              <PlaneTakeoff className="h-5 w-5" />
            </span>
            <span className="font-display text-xl font-extrabold text-[#F3EFE5]">
              TRIP TORTURE
            </span>
          </div>
          <p className="mt-3 text-sm text-[#858B98]">
            Your dream vacation. Our unnecessary attitude. Built for the
            &ldquo;Beauty and the Bug&rdquo; Ragebait UI competition.
          </p>
        </div>

        <div>
          <h4 className="font-mono-code text-xs font-bold text-[#B9A5FF] uppercase">
            Quick Navigation
          </h4>
          <ul className="mt-3 grid grid-cols-2 gap-2 text-sm text-[#F3EFE5]/80">
            {[
              ['home', 'Home'],
              ['destinations', 'Destinations'],
              ['packages', 'Packages'],
              ['planner', 'Trip Planner'],
              ['itinerary', 'My Itinerary'],
              ['bookings', 'My Bookings'],
            ].map(([id, label]) => (
              <li key={id}>
                <button
                  type="button"
                  onClick={() => onNavigateSection(id)}
                  className="hover:text-[#C7F464]"
                >
                  {label}
                </button>
              </li>
            ))}
          </ul>
        </div>

        <div>
          <h4 className="font-mono-code text-xs font-bold text-[#C7F464] uppercase">
            Contact & Attitude
          </h4>
          <p className="mt-3 text-sm text-[#858B98]">
            support@triptorture.demo • +91 98765 43210
            <br />
            Pune & Mumbai, Maharashtra
          </p>
          <div className="mt-4 flex gap-3">
            {[Instagram, Twitter, Github].map((IconComp, idx) => (
              <a
                key={idx}
                href="#home"
                aria-label="Social link"
                className="rounded-full border border-[#F3EFE5]/15 bg-[#161920] p-2.5 text-[#F3EFE5]/80 transition hover:border-[#C7F464] hover:text-[#C7F464]"
              >
                <IconComp className="h-4 w-4" />
              </a>
            ))}
          </div>
        </div>
      </div>

      <div className="emerald-glass mt-10 rounded-3xl p-5 text-center text-sm font-bold text-[#C7F464]">
        Thanks for wasting your time here. At least you planned a vacation.
      </div>

      <p className="mt-6 text-center font-mono-code text-[11px] text-[#858B98]">
        © 2026 TRIP TORTURE // SIMULATED COMPETITION PROTOTYPE
      </p>
    </div>
  </footer>
);
