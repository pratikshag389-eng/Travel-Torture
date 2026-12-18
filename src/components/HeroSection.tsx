import React from 'react';
import {
  Search,
  Compass,
  Dices,
  ArrowUpRight,
  Sparkles,
  Flame,
} from 'lucide-react';

interface HeroSectionProps {
  searchQuery: string;
  onSearchChange: (q: string) => void;
  onExploreNow: () => void;
  onSurpriseMe: () => void;
}

export const HeroSection: React.FC<HeroSectionProps> = ({
  searchQuery,
  onSearchChange,
  onExploreNow,
  onSurpriseMe,
}) => {
  const handleSubmit = (e: React.FormEvent) => {
    e.preventDefault();
    onExploreNow();
  };

  return (
    <section id="home" className="relative overflow-hidden bg-[#101116]">
      {/* Full-bleed atmospheric backdrop */}
      <div className="absolute inset-0">
        <img
          src="/images/hero-coastal.jpg"
          alt="Luxury coastal cliffs at twilight"
          className="h-full w-full object-cover object-center opacity-50"
        />
        <div className="absolute inset-0 bg-gradient-to-b from-[#101116]/75 via-[#101116]/85 to-[#101116]" />
        <div className="absolute inset-0 bg-[radial-gradient(circle_at_top_right,rgba(7,91,80,0.45),transparent_55%)]" />
      </div>

      <div className="relative mx-auto max-w-7xl px-4 pt-12 pb-16 sm:px-6 sm:pt-18 sm:pb-24 lg:px-8">
        <div className="grid items-center gap-12 lg:grid-cols-12">
          {/* Left Editorial Headline & Search */}
          <div className="animate-fade-up lg:col-span-7">
            <div className="mb-6 flex flex-wrap items-center gap-2.5">
              <span className="font-mono-code inline-flex items-center gap-2 rounded-full border border-[#B9A5FF]/50 bg-[#B9A5FF]/15 px-3.5 py-1.5 text-[11px] font-bold tracking-wider text-[#B9A5FF] uppercase">
                <Sparkles className="h-3.5 w-3.5 text-[#C7F464]" />
                ADULTHOOD CAN WAIT. MAYBE.
              </span>
              <span className="font-mono-code rounded-full border border-[#F3EFE5]/15 bg-[#161920]/90 px-3 py-1.5 text-[11px] text-[#858B98]">
                BIG DREAMS. QUESTIONABLE FINANCES.
              </span>
            </div>

            <h1 className="font-display text-4xl leading-[0.98] font-extrabold tracking-tight text-[#F3EFE5] sm:text-6xl lg:text-[68px]">
              YOUR LIFE IS{' '}
              <span className="inline-block rounded-2xl bg-[#C7F464] px-3 py-0.5 text-[#101116]">
                BORING.
              </span>
              <span className="mt-3 block">
                YOUR TRAVEL PLANS{' '}
                <span className="font-editorial text-5xl font-normal italic text-[#FF695A] sm:text-7xl lg:text-[78px]">
                  don&apos;t have to be.
                </span>
              </span>
            </h1>

            <p className="mt-6 max-w-xl text-base leading-relaxed text-[#F3EFE5]/80 sm:text-lg">
              Discover places, spend money, collect memories and pretend your
              responsibilities don&apos;t exist.{' '}
              <span className="font-semibold text-[#B9A5FF]">
                फिरायला जायचंय की फक्त Pinterest वर फोटो बघायचे?
              </span>
            </p>

            {/* Search Console */}
            <form
              onSubmit={handleSubmit}
              className="editorial-glass mt-8 rounded-3xl p-3 shadow-2xl"
            >
              <div className="flex flex-col gap-3 sm:flex-row sm:items-center">
                <div className="relative flex-1">
                  <Search className="pointer-events-none absolute top-1/2 left-4 h-5 w-5 -translate-y-1/2 text-[#C7F464]" />
                  <input
                    type="text"
                    value={searchQuery}
                    onChange={(e) => onSearchChange(e.target.value)}
                    placeholder="Search Goa, Manali, Paris, Mountains..."
                    className="w-full rounded-2xl border border-[#F3EFE5]/10 bg-[#101116]/90 py-3.5 pr-4 pl-12 text-sm text-[#F3EFE5] placeholder-[#858B98] outline-none transition focus:border-[#C7F464]"
                  />
                </div>

                <div className="flex flex-col gap-2.5 sm:flex-row">
                  <button
                    type="submit"
                    className="inline-flex items-center justify-center gap-2 rounded-2xl bg-[#C7F464] px-6 py-3.5 text-sm font-extrabold text-[#101116] shadow-lg shadow-[#C7F464]/20 transition hover:scale-[1.02] hover:bg-[#d6f97f]"
                  >
                    <Compass className="h-4 w-4" />
                    Explore Now
                  </button>
                  <button
                    type="button"
                    onClick={onSurpriseMe}
                    className="inline-flex items-center justify-center gap-2 rounded-2xl border border-[#FF695A]/70 bg-[#FF695A]/15 px-5 py-3.5 text-sm font-bold text-[#FF695A] transition hover:bg-[#FF695A] hover:text-[#101116]"
                  >
                    <Dices className="h-4 w-4" />
                    Surprise Me
                  </button>
                </div>
              </div>
              <div className="mt-2.5 flex flex-wrap items-center justify-between gap-2 px-2 text-[11px] text-[#858B98]">
                <span>
                  “Still scrolling Instagram travel reels? Embarrassing. Book
                  something.”
                </span>
                <span className="font-mono-code text-[#C7F464]">
                  Budget: Limited. Attitude: Unlimited.
                </span>
              </div>
            </form>
          </div>

          {/* Right Asymmetric Overlapping Magazine Collage */}
          <div className="relative lg:col-span-5">
            <div className="relative mx-auto max-w-md lg:max-w-none">
              {/* Emerald Spotlight Card */}
              <div className="emerald-glass group relative overflow-hidden rounded-[2rem] p-5 shadow-2xl">
                <div className="flex items-center justify-between">
                  <span className="font-mono-code inline-flex items-center gap-1.5 rounded-full bg-[#101116]/80 px-3 py-1 text-[10px] font-bold text-[#C7F464]">
                    <Flame className="h-3 w-3 text-[#FF695A]" />
                    EDITOR&apos;S PICK • KERALA
                  </span>
                  <span className="font-mono-code text-[11px] text-[#F3EFE5]/80">
                    4.9 ★
                  </span>
                </div>

                <div className="mt-4 overflow-hidden rounded-2xl border border-[#F3EFE5]/15">
                  <img
                    src="/images/tropical-backwaters.jpg"
                    alt="Kerala backwaters houseboat"
                    className="h-64 w-full object-cover transition duration-700 group-hover:scale-105"
                  />
                </div>

                <div className="mt-4 flex items-end justify-between gap-4">
                  <div>
                    <p className="font-mono-code text-[11px] text-[#B9A5FF] uppercase">
                      Burnout Rehab • 5 Days
                    </p>
                    <h3 className="font-display text-2xl font-extrabold text-[#F3EFE5]">
                      Kerala Lagoons
                    </h3>
                  </div>
                  <div className="text-right">
                    <span className="block text-[10px] text-[#858B98] uppercase">
                      From
                    </span>
                    <span className="font-mono-code text-xl font-bold text-[#C7F464]">
                      ₹18,999
                    </span>
                  </div>
                </div>

                <button
                  type="button"
                  onClick={onExploreNow}
                  className="mt-4 flex w-full items-center justify-between rounded-2xl border border-[#F3EFE5]/15 bg-[#101116]/85 px-4 py-3 text-xs font-bold text-[#F3EFE5] transition hover:border-[#C7F464] hover:text-[#C7F464]"
                >
                  <span>Browse all 8 escapes</span>
                  <ArrowUpRight className="h-4 w-4" />
                </button>
              </div>

              {/* Floating Overlapping Lavender Roast Sticker */}
              <div className="mt-4 rounded-2xl border border-[#B9A5FF]/50 bg-[#B9A5FF] p-4 text-[#101116] shadow-2xl sm:absolute sm:-bottom-6 sm:-left-8 sm:mt-0 sm:max-w-[240px] sm:-rotate-2">
                <p className="font-mono-code text-[10px] font-bold tracking-wider uppercase opacity-75">
                  REALITY CHECK
                </p>
                <p className="mt-1 text-xs leading-snug font-extrabold">
                  &ldquo;Your vacation is calling. Your wallet is crying.&rdquo;
                </p>
              </div>
            </div>
          </div>
        </div>
      </div>

      {/* Editorial Divider Strip */}
      <div className="border-y border-[#F3EFE5]/10 bg-[#161920] px-4 py-3">
        <div className="mx-auto flex max-w-7xl flex-wrap items-center justify-center gap-x-8 gap-y-2 text-center font-mono-code text-[11px] font-semibold tracking-widest text-[#858B98] uppercase">
          <span className="text-[#C7F464]">✦ BIG DREAMS. QUESTIONABLE FINANCES.</span>
          <span>✦ ADULTHOOD CAN WAIT. MAYBE.</span>
          <span className="text-[#FF695A]">✦ NO REFUND ON EMOTIONAL DAMAGE</span>
          <span className="text-[#B9A5FF]">✦ 08 CURATED ESCAPES</span>
        </div>
      </div>
    </section>
  );
};
