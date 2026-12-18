import React from 'react';
import {
  Heart,
  Star,
  Clock,
  ArrowUpDown,
  MapPin,
  RotateCcw,
  ArrowUpRight,
} from 'lucide-react';
import {
  Destination,
  DestinationCategory,
  DestinationSort,
} from '../types/travel';
import { DESTINATION_CATEGORIES, formatInr } from '../data/travelData';

interface DestinationExplorerProps {
  destinations: Destination[];
  searchQuery: string;
  selectedCategory: DestinationCategory;
  selectedSort: DestinationSort;
  wishlistIds: string[];
  onSelectCategory: (cat: DestinationCategory) => void;
  onSelectSort: (sort: DestinationSort) => void;
  onResetFilters: () => void;
  onOpenDetails: (dest: Destination) => void;
  onToggleWishlist: (destId: string) => void;
}

export const DestinationExplorer: React.FC<DestinationExplorerProps> = ({
  destinations,
  searchQuery,
  selectedCategory,
  selectedSort,
  wishlistIds,
  onSelectCategory,
  onSelectSort,
  onResetFilters,
  onOpenDetails,
  onToggleWishlist,
}) => {
  const leadDestination = destinations[0];
  const restDestinations = destinations.slice(1);

  return (
    <section
      id="destinations"
      className="mx-auto max-w-7xl px-4 py-16 sm:px-6 sm:py-20 lg:px-8"
    >
      {/* Editorial Section Heading */}
      <div className="flex flex-col justify-between gap-6 border-b border-[#F3EFE5]/10 pb-8 md:flex-row md:items-end">
        <div>
          <span className="font-mono-code inline-block rounded-full bg-[#B9A5FF]/15 px-3 py-1 text-[11px] font-bold tracking-widest text-[#B9A5FF] uppercase">
            01 // DESTINATION EXPLORER ({destinations.length})
          </span>
          <h2 className="font-display mt-3 text-4xl font-extrabold tracking-tight text-[#F3EFE5] sm:text-5xl">
            Pick your{' '}
            <span className="font-editorial font-normal italic text-[#C7F464]">
              financial
            </span>{' '}
            regret.
          </h2>
          <p className="mt-2 max-w-xl text-sm text-[#858B98]">
            Editorial escapes curated to destroy your savings politely. Tap any
            spot for attractions, itineraries, and unwarranted sarcasm.
          </p>
        </div>

        {/* Sort Console */}
        <div className="flex items-center gap-3 self-start rounded-2xl border border-[#F3EFE5]/12 bg-[#161920] px-4 py-2.5 md:self-auto">
          <ArrowUpDown className="h-4 w-4 text-[#C7F464]" />
          <label
            htmlFor="dest-sort"
            className="font-mono-code text-[11px] font-semibold text-[#858B98] uppercase"
          >
            Sort
          </label>
          <select
            id="dest-sort"
            value={selectedSort}
            onChange={(e) => onSelectSort(e.target.value as DestinationSort)}
            className="bg-transparent text-sm font-semibold text-[#F3EFE5] outline-none"
          >
            <option value="popularity" className="bg-[#161920]">
              Popularity
            </option>
            <option value="price_asc" className="bg-[#161920]">
              Price: Low to High
            </option>
            <option value="price_desc" className="bg-[#161920]">
              Price: High to Low
            </option>
            <option value="rating" className="bg-[#161920]">
              Rating
            </option>
          </select>
        </div>
      </div>

      {/* Category Filter Pills */}
      <div className="mt-6 flex flex-wrap gap-2">
        {DESTINATION_CATEGORIES.map((category) => {
          const active = category === selectedCategory;
          return (
            <button
              key={category}
              type="button"
              onClick={() => onSelectCategory(category)}
              className={`rounded-full border px-4 py-2 text-xs font-bold transition ${
                active
                  ? 'border-[#B9A5FF] bg-[#B9A5FF] text-[#101116] shadow-lg shadow-[#B9A5FF]/15'
                  : 'border-[#F3EFE5]/12 bg-[#161920] text-[#F3EFE5]/80 hover:border-[#C7F464]/50 hover:text-[#C7F464]'
              }`}
            >
              {category}
            </button>
          );
        })}
      </div>

      {/* Empty Search State */}
      {destinations.length === 0 ? (
        <div className="editorial-glass mt-10 rounded-[2rem] p-12 text-center">
          <p className="font-mono-code text-xs font-bold text-[#FF695A]">
            404 // ESCAPE NOT FOUND
          </p>
          <h3 className="font-display mt-2 text-3xl font-extrabold text-[#F3EFE5]">
            Zero matches for &ldquo;{searchQuery}&rdquo;.
          </h3>
          <p className="mx-auto mt-2 max-w-md text-sm text-[#858B98]">
            Even our sarcasm couldn&apos;t locate that place. Reset your
            filters and pick somewhere on planet Earth.
          </p>
          <button
            type="button"
            onClick={onResetFilters}
            className="mt-6 inline-flex items-center gap-2 rounded-full bg-[#C7F464] px-6 py-3 text-xs font-extrabold text-[#101116] transition hover:scale-[1.03]"
          >
            <RotateCcw className="h-4 w-4" />
            Reset Filters
          </button>
        </div>
      ) : (
        <div className="mt-10 space-y-8">
          {/* Asymmetric Hero Spread Card for Top Result */}
          {leadDestination && (
            <article className="emerald-glass editorial-card group relative overflow-hidden rounded-[2rem]">
              <div className="grid items-stretch lg:grid-cols-12">
                <div className="relative min-h-[280px] overflow-hidden lg:col-span-7">
                  <img
                    src={leadDestination.image}
                    alt={leadDestination.name}
                    className="h-full w-full object-cover transition duration-700 group-hover:scale-105"
                  />
                  <div className="absolute inset-0 bg-gradient-to-t from-[#101116]/90 via-transparent to-transparent lg:bg-gradient-to-r lg:from-transparent lg:to-[#101116]/80" />

                  <span className="font-mono-code absolute top-5 left-5 rounded-full bg-[#C7F464] px-3.5 py-1 text-[11px] font-extrabold text-[#101116]">
                    SPOTLIGHT // {leadDestination.vibeBadge.toUpperCase()}
                  </span>

                  <button
                    type="button"
                    onClick={() => onToggleWishlist(leadDestination.id)}
                    aria-label={
                      wishlistIds.includes(leadDestination.id)
                        ? `Remove ${leadDestination.name} from wishlist`
                        : `Add ${leadDestination.name} to wishlist`
                    }
                    className={`absolute top-5 right-5 flex h-10 w-10 items-center justify-center rounded-full border transition ${
                      wishlistIds.includes(leadDestination.id)
                        ? 'border-[#FF695A] bg-[#FF695A] text-[#101116]'
                        : 'border-[#F3EFE5]/25 bg-[#101116]/80 text-[#F3EFE5] hover:border-[#FF695A]'
                    }`}
                  >
                    <Heart
                      className={`h-4 w-4 ${
                        wishlistIds.includes(leadDestination.id)
                          ? 'fill-current'
                          : ''
                      }`}
                    />
                  </button>
                </div>

                <div className="flex flex-col justify-between p-6 sm:p-8 lg:col-span-5">
                  <div>
                    <div className="flex items-center justify-between gap-2">
                      <span className="inline-flex items-center gap-1.5 font-mono-code text-xs text-[#B9A5FF]">
                        <MapPin className="h-3.5 w-3.5" />
                        {leadDestination.region}
                      </span>
                      <span className="font-mono-code inline-flex items-center gap-1 rounded-full bg-[#101116]/75 px-2.5 py-1 text-xs font-bold text-[#C7F464]">
                        <Star className="h-3.5 w-3.5 fill-[#C7F464]" />
                        {leadDestination.rating}
                      </span>
                    </div>

                    <h3 className="font-display mt-3 text-4xl font-extrabold text-[#F3EFE5]">
                      {leadDestination.name}
                    </h3>
                    <p className="mt-2 text-sm leading-relaxed text-[#F3EFE5]/80">
                      {leadDestination.fullDescription}
                    </p>

                    <div className="mt-4 rounded-2xl border border-[#FF695A]/40 bg-[#101116]/70 px-4 py-3 text-xs font-medium text-[#FF695A]">
                      “{leadDestination.sarcasticRoast}”
                    </div>
                  </div>

                  <div className="mt-6 border-t border-[#F3EFE5]/12 pt-5">
                    <div className="flex items-end justify-between">
                      <div>
                        <span className="block text-[10px] tracking-widest text-[#858B98] uppercase">
                          Starting From
                        </span>
                        <span className="font-mono-code text-2xl font-extrabold text-[#C7F464]">
                          {formatInr(leadDestination.startingPrice)}
                        </span>
                      </div>
                      <span className="inline-flex items-center gap-1.5 font-mono-code text-xs text-[#F3EFE5]">
                        <Clock className="h-4 w-4 text-[#B9A5FF]" />
                        {leadDestination.durationDays} Days
                      </span>
                    </div>

                    <div className="mt-4 flex gap-3">
                      <button
                        type="button"
                        onClick={() => onOpenDetails(leadDestination)}
                        className="inline-flex flex-1 items-center justify-center gap-2 rounded-2xl bg-[#C7F464] py-3 text-xs font-extrabold text-[#101116] transition hover:bg-[#d6f97f]"
                      >
                        Explore Details
                        <ArrowUpRight className="h-4 w-4" />
                      </button>
                      <button
                        type="button"
                        onClick={() => onToggleWishlist(leadDestination.id)}
                        className="rounded-2xl border border-[#F3EFE5]/20 bg-[#101116]/75 px-4 py-3 text-xs font-bold text-[#F3EFE5] transition hover:border-[#FF695A] hover:text-[#FF695A]"
                      >
                        {wishlistIds.includes(leadDestination.id)
                          ? 'Saved'
                          : '+ Wishlist'}
                      </button>
                    </div>
                  </div>
                </div>
              </div>
            </article>
          )}

          {/* Asymmetric Grid for Remaining Destinations */}
          {restDestinations.length > 0 && (
            <div className="grid gap-6 md:grid-cols-2 lg:grid-cols-12">
              {restDestinations.map((dest, idx) => {
                const isSaved = wishlistIds.includes(dest.id);
                // Alternate asymmetric spans on desktop: e.g. wide-narrow-narrow-wide rhythm
                const colSpanClass =
                  idx % 5 === 0
                    ? 'lg:col-span-5'
                    : idx % 5 === 1
                    ? 'lg:col-span-4'
                    : idx % 5 === 2
                    ? 'lg:col-span-3'
                    : idx % 5 === 3
                    ? 'lg:col-span-6'
                    : 'lg:col-span-6';

                return (
                  <article
                    key={dest.id}
                    className={`editorial-glass editorial-card group relative flex flex-col overflow-hidden rounded-[1.75rem] ${colSpanClass}`}
                  >
                    <div className="relative h-56 overflow-hidden">
                      <img
                        src={dest.image}
                        alt={dest.name}
                        className="h-full w-full object-cover transition duration-700 group-hover:scale-110"
                      />
                      <div className="absolute inset-0 bg-gradient-to-t from-[#101116] via-[#101116]/25 to-transparent" />

                      <span className="font-mono-code absolute top-4 left-4 rounded-full border border-[#B9A5FF]/40 bg-[#101116]/85 px-3 py-1 text-[10px] font-bold text-[#B9A5FF] backdrop-blur">
                        {dest.vibeBadge}
                      </span>

                      <button
                        type="button"
                        onClick={() => onToggleWishlist(dest.id)}
                        aria-label={
                          isSaved
                            ? `Remove ${dest.name} from wishlist`
                            : `Add ${dest.name} to wishlist`
                        }
                        className={`absolute top-4 right-4 flex h-9 w-9 items-center justify-center rounded-full border backdrop-blur transition ${
                          isSaved
                            ? 'border-[#FF695A] bg-[#FF695A] text-[#101116]'
                            : 'border-[#F3EFE5]/25 bg-[#101116]/80 text-[#F3EFE5] hover:border-[#FF695A]'
                        }`}
                      >
                        <Heart
                          className={`h-4 w-4 ${isSaved ? 'fill-current' : ''}`}
                        />
                      </button>

                      {/* Floating Overlapping Rating Chip */}
                      <div className="absolute right-4 bottom-3 left-4 flex items-end justify-between">
                        <div>
                          <p className="font-mono-code text-[10px] font-semibold text-[#C7F464] uppercase">
                            {dest.region}
                          </p>
                          <h3 className="font-display text-2xl font-extrabold text-[#F3EFE5]">
                            {dest.name}
                          </h3>
                        </div>
                        <span className="font-mono-code inline-flex items-center gap-1 rounded-full bg-[#161920]/90 px-2.5 py-1 text-xs font-bold text-[#C7F464]">
                          <Star className="h-3 w-3 fill-[#C7F464]" />
                          {dest.rating}
                        </span>
                      </div>
                    </div>

                    <div className="flex flex-1 flex-col justify-between p-5">
                      <p className="text-sm leading-relaxed text-[#858B98]">
                        {dest.shortDescription}
                      </p>

                      <div className="mt-5 border-t border-[#F3EFE5]/10 pt-4">
                        <div className="flex items-center justify-between">
                          <div>
                            <span className="block text-[10px] tracking-wider text-[#858B98] uppercase">
                              Starting From
                            </span>
                            <span className="font-mono-code text-lg font-extrabold text-[#C7F464]">
                              {formatInr(dest.startingPrice)}
                            </span>
                          </div>
                          <span className="inline-flex items-center gap-1 font-mono-code text-xs text-[#B9A5FF]">
                            <Clock className="h-3.5 w-3.5" />
                            {dest.durationDays}D
                          </span>
                        </div>

                        <div className="mt-4 flex gap-2">
                          <button
                            type="button"
                            onClick={() => onOpenDetails(dest)}
                            className="inline-flex flex-1 items-center justify-center gap-1.5 rounded-xl bg-[#F3EFE5]/10 py-2.5 text-xs font-bold text-[#F3EFE5] transition hover:bg-[#C7F464] hover:text-[#101116]"
                          >
                            Explore Details
                            <ArrowUpRight className="h-3.5 w-3.5" />
                          </button>
                          <button
                            type="button"
                            onClick={() => onToggleWishlist(dest.id)}
                            className="rounded-xl border border-[#F3EFE5]/12 px-3 py-2.5 text-xs font-semibold text-[#F3EFE5]/80 transition hover:border-[#FF695A] hover:text-[#FF695A]"
                          >
                            {isSaved ? 'Saved' : '+ Save'}
                          </button>
                        </div>
                      </div>
                    </div>
                  </article>
                );
              })}
            </div>
          )}
        </div>
      )}
    </section>
  );
};
