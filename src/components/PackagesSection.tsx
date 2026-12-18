import React from 'react';
import { Hotel, Bus, ShoppingBag, Eye, Sparkles } from 'lucide-react';
import { PackageCategory, TravelPackage } from '../types/travel';
import { PACKAGE_CATEGORIES, formatInr } from '../data/travelData';

interface PackagesSectionProps {
  packages: TravelPackage[];
  selectedCategory: PackageCategory;
  onSelectCategory: (cat: PackageCategory) => void;
  onViewDetails: (pkg: TravelPackage) => void;
  onBookNow: (pkg: TravelPackage) => void;
}

export const PackagesSection: React.FC<PackagesSectionProps> = ({
  packages,
  selectedCategory,
  onSelectCategory,
  onViewDetails,
  onBookNow,
}) => {
  return (
    <section
      id="packages"
      className="relative overflow-hidden border-y border-[#F3EFE5]/10 bg-gradient-to-b from-[#075B50]/35 via-[#101116] to-[#101116] py-20"
    >
      <div className="mx-auto max-w-7xl px-4 sm:px-6 lg:px-8">
        <div className="flex flex-col justify-between gap-6 border-b border-[#F3EFE5]/12 pb-8 md:flex-row md:items-end">
          <div>
            <span className="font-mono-code inline-flex items-center gap-1.5 rounded-full bg-[#C7F464]/15 px-3 py-1 text-[11px] font-bold tracking-widest text-[#C7F464] uppercase">
              <Sparkles className="h-3 w-3" />
              02 // CURATED PACKAGES ({packages.length})
            </span>
            <h2 className="font-display mt-3 text-4xl font-extrabold tracking-tight text-[#F3EFE5] sm:text-5xl">
              Pre-packaged{' '}
              <span className="font-editorial font-normal italic text-[#FF695A]">
                poor decisions.
              </span>
            </h2>
            <p className="mt-2 max-w-xl text-sm text-[#858B98]">
              Zero planning effort required. Pick your poison, press Book Now,
              and mute your banking app notifications.
            </p>
          </div>

          <div className="flex flex-wrap gap-2">
            {PACKAGE_CATEGORIES.map((cat) => {
              const active = cat === selectedCategory;
              return (
                <button
                  key={cat}
                  type="button"
                  onClick={() => onSelectCategory(cat)}
                  className={`rounded-full border px-4 py-1.5 text-xs font-bold transition ${
                    active
                      ? 'border-[#C7F464] bg-[#C7F464] text-[#101116]'
                      : 'border-[#F3EFE5]/15 bg-[#161920]/90 text-[#F3EFE5]/80 hover:border-[#B9A5FF] hover:text-[#B9A5FF]'
                  }`}
                >
                  {cat}
                </button>
              );
            })}
          </div>
        </div>

        {/* Boarding-Pass / Magazine Rate Card Grid */}
        <div className="mt-10 grid gap-7 md:grid-cols-2 lg:grid-cols-3">
          {packages.map((pkg, index) => (
            <article
              key={pkg.id}
              className="editorial-glass editorial-card group flex flex-col overflow-hidden rounded-[2rem]"
            >
              <div className="relative h-48 overflow-hidden">
                <img
                  src={pkg.image}
                  alt={pkg.title}
                  className="h-full w-full object-cover transition duration-700 group-hover:scale-110"
                />
                <div className="absolute inset-0 bg-gradient-to-t from-[#161920] via-[#101116]/30 to-transparent" />

                <div className="absolute top-4 right-4 left-4 flex items-center justify-between">
                  <span className="font-mono-code rounded-full bg-[#B9A5FF] px-3 py-1 text-[10px] font-extrabold text-[#101116] uppercase">
                    {pkg.category}
                  </span>
                  <span className="font-mono-code rounded-full border border-[#F3EFE5]/20 bg-[#101116]/85 px-2.5 py-1 text-[10px] font-bold text-[#F3EFE5]">
                    0{index + 1} // {pkg.days} DAYS
                  </span>
                </div>

                <div className="absolute right-5 bottom-3 left-5">
                  <p className="font-mono-code text-[11px] font-bold tracking-wider text-[#C7F464] uppercase">
                    {pkg.destinationName}
                  </p>
                  <h3 className="font-display text-xl font-extrabold text-[#F3EFE5]">
                    {pkg.title}
                  </h3>
                </div>
              </div>

              <div className="flex flex-1 flex-col justify-between p-6">
                <div className="space-y-3.5">
                  <p className="border-l-2 border-[#FF695A] pl-3 text-xs leading-relaxed font-medium text-[#F3EFE5]/90">
                    “{pkg.sarcasticTagline}”
                  </p>

                  <div className="space-y-2 text-xs text-[#858B98]">
                    <p className="flex items-center gap-2 text-[#F3EFE5]/85">
                      <Hotel className="h-3.5 w-3.5 shrink-0 text-[#B9A5FF]" />
                      <span>{pkg.hotelCategory}</span>
                    </p>
                    <p className="flex items-center gap-2">
                      <Bus className="h-3.5 w-3.5 shrink-0 text-[#C7F464]" />
                      <span>{pkg.transportInfo}</span>
                    </p>
                  </div>

                  <div className="flex flex-wrap gap-1.5 pt-1">
                    {pkg.activities.map((act) => (
                      <span
                        key={act}
                        className="rounded-full border border-[#F3EFE5]/10 bg-[#101116] px-2.5 py-1 text-[11px] text-[#F3EFE5]/75"
                      >
                        {act}
                      </span>
                    ))}
                  </div>
                </div>

                {/* Boarding-pass dashed perforation */}
                <div className="mt-6 border-t border-dashed border-[#F3EFE5]/20 pt-5">
                  <div className="flex items-baseline justify-between">
                    <span className="font-mono-code text-[10px] tracking-widest text-[#858B98] uppercase">
                      Per Person
                    </span>
                    <span className="font-mono-code text-2xl font-extrabold tracking-tight text-[#C7F464]">
                      {formatInr(pkg.pricePerPerson)}
                    </span>
                  </div>

                  <div className="mt-4 flex gap-2.5">
                    <button
                      type="button"
                      onClick={() => onViewDetails(pkg)}
                      className="inline-flex flex-1 items-center justify-center gap-1.5 rounded-2xl border border-[#F3EFE5]/15 bg-[#101116]/90 py-3 text-xs font-bold text-[#F3EFE5] transition hover:border-[#B9A5FF] hover:text-[#B9A5FF]"
                    >
                      <Eye className="h-3.5 w-3.5" />
                      View Details
                    </button>
                    <button
                      type="button"
                      onClick={() => onBookNow(pkg)}
                      className="inline-flex flex-1 items-center justify-center gap-1.5 rounded-2xl bg-[#C7F464] py-3 text-xs font-extrabold text-[#101116] shadow-md shadow-[#C7F464]/15 transition hover:bg-[#d6f97f]"
                    >
                      <ShoppingBag className="h-3.5 w-3.5" />
                      Book Now
                    </button>
                  </div>
                </div>
              </div>
            </article>
          ))}
        </div>
      </div>
    </section>
  );
};
