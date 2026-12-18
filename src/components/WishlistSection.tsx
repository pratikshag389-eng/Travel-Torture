import React from 'react';
import { Heart, ArrowUpRight, Trash2, Sparkles } from 'lucide-react';
import { Destination } from '../types/travel';
import { formatInr } from '../data/travelData';

interface WishlistSectionProps {
  savedDestinations: Destination[];
  onOpenDetails: (dest: Destination) => void;
  onRemoveWishlist: (destId: string) => void;
  onJumpToExplore: () => void;
}

export const WishlistSection: React.FC<WishlistSectionProps> = ({
  savedDestinations,
  onOpenDetails,
  onRemoveWishlist,
  onJumpToExplore,
}) => {
  return (
    <section
      id="wishlist"
      className="mx-auto max-w-7xl px-4 py-20 sm:px-6 lg:px-8"
    >
      <div className="border-b border-[#F3EFE5]/10 pb-8">
        <span className="font-mono-code inline-flex items-center gap-1.5 rounded-full bg-[#FF695A]/15 px-3 py-1 text-[11px] font-bold tracking-widest text-[#FF695A] uppercase">
          <Sparkles className="h-3 w-3" />
          05 // SAVED OBSESSIONS ({savedDestinations.length})
        </span>
        <h2 className="font-display mt-3 text-4xl font-extrabold text-[#F3EFE5] sm:text-5xl">
          Your{' '}
          <span className="font-editorial font-normal italic text-[#B9A5FF]">
            wishlist
          </span>{' '}
          of escapes.
        </h2>
        <p className="mt-2 text-sm text-[#858B98]">
          Saved in localStorage so your procrastination survives browser
          restarts.
        </p>
      </div>

      {savedDestinations.length === 0 ? (
        <div className="emerald-glass mt-10 rounded-[2rem] p-12 text-center">
          <Heart className="mx-auto h-11 w-11 text-[#FF695A]" />
          <h3 className="font-display mt-4 text-2xl font-extrabold text-[#F3EFE5]">
            Your wishlist is empty. Even your dreams need some effort.
          </h3>
          <p className="mx-auto mt-2 max-w-md text-sm text-[#858B98]">
            Tap the heart icon on any destination above to start hoarding trips
            you might take next year.
          </p>
          <button
            type="button"
            onClick={onJumpToExplore}
            className="mt-6 rounded-full bg-[#C7F464] px-6 py-3 text-xs font-extrabold text-[#101116]"
          >
            Explore Destinations
          </button>
        </div>
      ) : (
        <div className="mt-10 grid gap-6 sm:grid-cols-2 lg:grid-cols-12">
          {savedDestinations.map((dest, idx) => (
            <div
              key={dest.id}
              className={`editorial-glass editorial-card group flex flex-col overflow-hidden rounded-[1.75rem] ${
                idx === 0 && savedDestinations.length % 2 === 1
                  ? 'lg:col-span-6'
                  : 'lg:col-span-3'
              }`}
            >
              <div className="relative h-44 overflow-hidden">
                <img
                  src={dest.image}
                  alt={dest.name}
                  className="h-full w-full object-cover transition duration-700 group-hover:scale-110"
                />
                <div className="absolute inset-0 bg-gradient-to-t from-[#101116] via-transparent to-transparent" />
                <span className="font-mono-code absolute top-3 left-3 rounded-full bg-[#B9A5FF] px-2.5 py-1 text-[10px] font-extrabold text-[#101116]">
                  SAVED
                </span>
                <button
                  type="button"
                  onClick={() => onRemoveWishlist(dest.id)}
                  aria-label={`Remove ${dest.name}`}
                  className="absolute top-3 right-3 rounded-full bg-[#101116]/85 p-2 text-[#FF695A] transition hover:bg-[#FF695A] hover:text-[#101116]"
                >
                  <Trash2 className="h-4 w-4" />
                </button>
              </div>
              <div className="flex flex-1 flex-col justify-between p-5">
                <div>
                  <p className="font-mono-code text-[10px] font-semibold text-[#858B98] uppercase">
                    {dest.region}
                  </p>
                  <h3 className="font-display mt-1 text-xl font-extrabold text-[#F3EFE5]">
                    {dest.name}
                  </h3>
                  <p className="font-mono-code mt-1.5 text-sm font-extrabold text-[#C7F464]">
                    From {formatInr(dest.startingPrice)}
                  </p>
                </div>
                <button
                  type="button"
                  onClick={() => onOpenDetails(dest)}
                  className="mt-4 inline-flex w-full items-center justify-center gap-1.5 rounded-xl bg-[#F3EFE5]/10 py-2.5 text-xs font-bold text-[#F3EFE5] transition hover:bg-[#C7F464] hover:text-[#101116]"
                >
                  View Details
                  <ArrowUpRight className="h-3.5 w-3.5" />
                </button>
              </div>
            </div>
          ))}
        </div>
      )}
    </section>
  );
};
