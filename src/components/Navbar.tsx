import React, { useState } from 'react';
import {
  PlaneTakeoff,
  Heart,
  ShoppingBag,
  Menu,
  X,
  Ticket,
  Sparkles,
} from 'lucide-react';

interface NavbarProps {
  tagline: string;
  wishlistCount: number;
  cartCount: number;
  bookingsCount: number;
  itineraryCount: number;
  onNavigateSection: (sectionId: string) => void;
  onOpenCart: () => void;
}

const NAV_LINKS = [
  { id: 'home', label: 'Home' },
  { id: 'destinations', label: 'Explore' },
  { id: 'packages', label: 'Packages' },
  { id: 'planner', label: 'Trip Planner' },
  { id: 'itinerary', label: 'Itinerary' },
  { id: 'wishlist', label: 'Wishlist' },
  { id: 'bookings', label: 'Bookings' },
];

export const Navbar: React.FC<NavbarProps> = ({
  tagline,
  wishlistCount,
  cartCount,
  bookingsCount,
  itineraryCount,
  onNavigateSection,
  onOpenCart,
}) => {
  const [mobileOpen, setMobileOpen] = useState(false);

  const handleLinkClick = (id: string) => {
    setMobileOpen(false);
    onNavigateSection(id);
  };

  return (
    <header className="sticky top-0 z-40 border-b border-[#F3EFE5]/10 bg-[#101116]/85 backdrop-blur-xl">
      {/* Editorial Top Attitude Ticker */}
      <div className="border-b border-[#F3EFE5]/8 bg-[#075B50]/65 px-4 py-1.5 text-center text-[11px] font-semibold tracking-wide text-[#F3EFE5]">
        <span className="inline-flex items-center gap-2">
          <Sparkles className="h-3.5 w-3.5 text-[#C7F464]" />
          <span>{tagline}</span>
          <span className="hidden rounded-full bg-[#B9A5FF]/20 px-2 py-0.5 font-mono-code text-[10px] text-[#B9A5FF] sm:inline">
            ISSUE 01 // RAGEBAIT UI
          </span>
        </span>
      </div>

      <div className="mx-auto flex max-w-7xl items-center justify-between gap-4 px-4 py-3.5 sm:px-6 lg:px-8">
        {/* Editorial Logo */}
        <button
          type="button"
          onClick={() => handleLinkClick('home')}
          className="group flex items-center gap-3 text-left"
        >
          <span className="flex h-10 w-10 items-center justify-center rounded-2xl border border-[#C7F464]/40 bg-[#C7F464] text-[#101116] shadow-lg shadow-[#C7F464]/15 transition-transform duration-300 group-hover:-rotate-6">
            <PlaneTakeoff className="h-5 w-5" />
          </span>
          <span>
            <span className="font-display block text-lg font-extrabold tracking-tight text-[#F3EFE5]">
              TRIP TORTURE
            </span>
            <span className="font-mono-code block text-[10px] tracking-widest text-[#858B98] uppercase">
              Attitude Included
            </span>
          </span>
        </button>

        {/* Desktop Links */}
        <nav className="hidden items-center gap-1 rounded-full border border-[#F3EFE5]/10 bg-[#161920]/90 p-1 xl:flex">
          {NAV_LINKS.map((link) => {
            const count =
              link.id === 'wishlist'
                ? wishlistCount
                : link.id === 'bookings'
                ? bookingsCount
                : link.id === 'itinerary'
                ? itineraryCount
                : 0;
            return (
              <button
                key={link.id}
                type="button"
                onClick={() => handleLinkClick(link.id)}
                className="inline-flex items-center gap-1.5 rounded-full px-3.5 py-1.5 text-xs font-semibold text-[#F3EFE5]/80 transition hover:bg-[#F3EFE5]/10 hover:text-[#C7F464]"
              >
                <span>{link.label}</span>
                {count > 0 && (
                  <span className="font-mono-code rounded-full bg-[#B9A5FF]/25 px-1.5 py-0.5 text-[10px] font-bold text-[#B9A5FF]">
                    {count}
                  </span>
                )}
              </button>
            );
          })}
        </nav>

        {/* Right Controls */}
        <div className="flex items-center gap-2">
          <button
            type="button"
            onClick={() => handleLinkClick('wishlist')}
            aria-label="Wishlist"
            className="relative hidden rounded-full border border-[#F3EFE5]/12 bg-[#161920] p-2.5 text-[#F3EFE5] transition hover:border-[#FF695A] hover:text-[#FF695A] sm:inline-flex"
          >
            <Heart className="h-4 w-4" />
            {wishlistCount > 0 && (
              <span className="font-mono-code absolute -top-1 -right-1 flex h-4 min-w-4 items-center justify-center rounded-full bg-[#FF695A] px-1 text-[10px] font-bold text-[#101116]">
                {wishlistCount}
              </span>
            )}
          </button>

          <button
            type="button"
            onClick={() => handleLinkClick('bookings')}
            aria-label="My Bookings"
            className="relative hidden rounded-full border border-[#F3EFE5]/12 bg-[#161920] p-2.5 text-[#F3EFE5] transition hover:border-[#B9A5FF] hover:text-[#B9A5FF] sm:inline-flex"
          >
            <Ticket className="h-4 w-4" />
            {bookingsCount > 0 && (
              <span className="font-mono-code absolute -top-1 -right-1 flex h-4 min-w-4 items-center justify-center rounded-full bg-[#B9A5FF] px-1 text-[10px] font-bold text-[#101116]">
                {bookingsCount}
              </span>
            )}
          </button>

          <button
            type="button"
            onClick={onOpenCart}
            className="inline-flex items-center gap-2 rounded-full bg-[#C7F464] px-4 py-2 text-xs font-extrabold text-[#101116] shadow-lg shadow-[#C7F464]/20 transition hover:scale-[1.03] hover:bg-[#d4f87d]"
          >
            <ShoppingBag className="h-4 w-4" />
            <span>CART</span>
            <span className="font-mono-code rounded-full bg-[#101116] px-2 py-0.5 text-[11px] text-[#C7F464]">
              {cartCount}
            </span>
          </button>

          <button
            type="button"
            onClick={() => setMobileOpen((prev) => !prev)}
            aria-label="Toggle navigation menu"
            className="inline-flex rounded-full border border-[#F3EFE5]/15 bg-[#161920] p-2.5 text-[#F3EFE5] xl:hidden"
          >
            {mobileOpen ? <X className="h-5 w-5" /> : <Menu className="h-5 w-5" />}
          </button>
        </div>
      </div>

      {/* Mobile Drawer */}
      {mobileOpen && (
        <div className="border-t border-[#F3EFE5]/10 bg-[#101116] px-4 py-3 xl:hidden">
          <div className="grid gap-1.5 sm:grid-cols-2">
            {NAV_LINKS.map((link) => {
              const count =
                link.id === 'wishlist'
                  ? wishlistCount
                  : link.id === 'bookings'
                  ? bookingsCount
                  : link.id === 'itinerary'
                  ? itineraryCount
                  : 0;
              return (
                <button
                  key={link.id}
                  type="button"
                  onClick={() => handleLinkClick(link.id)}
                  className="flex items-center justify-between rounded-xl border border-[#F3EFE5]/8 bg-[#161920] px-4 py-2.5 text-left text-xs font-semibold text-[#F3EFE5] hover:border-[#C7F464]/50"
                >
                  <span>{link.label}</span>
                  {count > 0 && (
                    <span className="font-mono-code rounded-full bg-[#B9A5FF]/20 px-2 py-0.5 text-[10px] text-[#B9A5FF]">
                      {count}
                    </span>
                  )}
                </button>
              );
            })}
          </div>
        </div>
      )}
    </header>
  );
};
