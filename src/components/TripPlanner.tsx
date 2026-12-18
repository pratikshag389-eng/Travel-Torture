import React, { useState } from 'react';
import {
  Calculator,
  BookmarkPlus,
  AlertTriangle,
  RotateCcw,
  Users,
  Calendar,
  Gauge,
} from 'lucide-react';
import {
  AccommodationTierId,
  BudgetBreakdown,
  ToastTone,
  TravelType,
} from '../types/travel';
import {
  ACCOMMODATION_TIERS,
  DESTINATIONS,
  calculateTripBudget,
  formatInr,
} from '../data/travelData';

interface TripPlannerProps {
  selectedDestinationId: string;
  onSelectDestinationId: (id: string) => void;
  onShowToast: (message: string, tone?: ToastTone) => void;
  onTriggerLoading: (message: string, callback: () => void) => void;
  onAddToItinerary: (item: {
    destinationId: string;
    destinationName: string;
    departureDate: string;
    returnDate: string;
    travellers: number;
    travelType: TravelType;
    accommodationLabel: string;
    estimatedTotal: number;
    notes: string;
  }) => void;
}

const TRAVEL_TYPES: TravelType[] = [
  'Solo',
  'Couple',
  'Friends',
  'Family',
  'Corporate Escape',
];

function offsetIsoDate(daysFromNow: number): string {
  const d = new Date();
  d.setDate(d.getDate() + daysFromNow);
  return d.toISOString().split('T')[0];
}

export const TripPlanner: React.FC<TripPlannerProps> = ({
  selectedDestinationId,
  onSelectDestinationId,
  onShowToast,
  onTriggerLoading,
  onAddToItinerary,
}) => {
  const [departureDate, setDepartureDate] = useState<string>(() =>
    offsetIsoDate(14)
  );
  const [returnDate, setReturnDate] = useState<string>(() => offsetIsoDate(18));
  const [travellers, setTravellers] = useState<number>(2);
  const [travelType, setTravelType] = useState<TravelType>('Friends');
  const [budgetInput, setBudgetInput] = useState<string>('18000');
  const [accommodationId, setAccommodationId] =
    useState<AccommodationTierId>('comfort_3');
  const [breakdown, setBreakdown] = useState<BudgetBreakdown | null>(null);
  const [dirty, setDirty] = useState<boolean>(false);
  const [showExitConfirm, setShowExitConfirm] = useState<boolean>(false);

  const destination =
    DESTINATIONS.find((d) => d.id === selectedDestinationId) ?? DESTINATIONS[0];
  const accommodation =
    ACCOMMODATION_TIERS.find((t) => t.id === accommodationId) ??
    ACCOMMODATION_TIERS[1];

  const validateInputs = (): { days: number; budget: number } | null => {
    if (!departureDate || !returnDate) {
      onShowToast(
        'Pick both departure and return dates. Wing-it mode is disabled.',
        'error'
      );
      return null;
    }
    const depMs = new Date(departureDate).getTime();
    const retMs = new Date(returnDate).getTime();
    if (Number.isNaN(depMs) || Number.isNaN(retMs) || retMs <= depMs) {
      onShowToast(
        'Return date must be after departure. Time travel costs extra.',
        'error'
      );
      return null;
    }
    if (travellers < 1) {
      onShowToast(
        'At least 1 traveller is required. Imaginary friends travel free.',
        'error'
      );
      return null;
    }
    const parsedBudget = Number(budgetInput);
    if (!Number.isFinite(parsedBudget) || parsedBudget <= 0) {
      onShowToast(
        "Enter a positive budget amount. 'Vibes' is not accepted by airlines.",
        'error'
      );
      return null;
    }
    const days = Math.max(
      1,
      Math.round((retMs - depMs) / (1000 * 60 * 60 * 24))
    );
    return { days, budget: parsedBudget };
  };

  const handleCalculate = (e: React.FormEvent) => {
    e.preventDefault();
    const validated = validateInputs();
    if (!validated) return;

    const loadingText =
      Math.random() > 0.5
        ? "Calculating how much money you're about to lose..."
        : 'Consulting your bank balance...';

    onTriggerLoading(loadingText, () => {
      const result = calculateTripBudget({
        destination,
        days: validated.days,
        travellers,
        accommodationTier: accommodation,
        travelType,
        enteredBudgetPerPerson: validated.budget,
      });
      setBreakdown(result);
      onShowToast("Let's see how financially responsible you are.", 'info');
    });
  };

  const handleAddToItinerary = () => {
    const validated = validateInputs();
    if (!validated) return;

    const activeBreakdown =
      breakdown ??
      calculateTripBudget({
        destination,
        days: validated.days,
        travellers,
        accommodationTier: accommodation,
        travelType,
        enteredBudgetPerPerson: validated.budget,
      });

    setBreakdown(activeBreakdown);
    setDirty(false);

    onAddToItinerary({
      destinationId: destination.id,
      destinationName: destination.name,
      departureDate,
      returnDate,
      travellers,
      travelType,
      accommodationLabel: accommodation.label,
      estimatedTotal: activeBreakdown.totalEstimatedCost,
      notes: accommodation.sarcasticNote,
    });
  };

  const performReset = () => {
    setDepartureDate(offsetIsoDate(14));
    setReturnDate(offsetIsoDate(18));
    setTravellers(2);
    setTravelType('Friends');
    setBudgetInput('18000');
    setAccommodationId('comfort_3');
    setBreakdown(null);
    setDirty(false);
    setShowExitConfirm(false);
    onShowToast('Plan wiped clean. Back to pretending you work hard.', 'roast');
  };

  const handleCancelClick = () => {
    if (dirty || breakdown) {
      setShowExitConfirm(true);
    } else {
      performReset();
    }
  };

  const stayPct = breakdown
    ? Math.round(
        (breakdown.accommodationCost / breakdown.totalEstimatedCost) * 100
      )
    : 0;
  const travelPct = breakdown
    ? Math.round((breakdown.travelCost / breakdown.totalEstimatedCost) * 100)
    : 0;
  const activityPct = breakdown ? Math.max(0, 100 - stayPct - travelPct) : 0;

  return (
    <section
      id="planner"
      className="mx-auto max-w-7xl px-4 py-20 sm:px-6 lg:px-8"
    >
      <div className="mb-10 flex flex-col justify-between gap-4 border-b border-[#F3EFE5]/10 pb-8 md:flex-row md:items-end">
        <div>
          <span className="font-mono-code inline-block rounded-full bg-[#075B50] px-3.5 py-1 text-[11px] font-bold tracking-widest text-[#C7F464] uppercase">
            03 // TRIP COMMAND DASHBOARD
          </span>
          <h2 className="font-display mt-3 text-4xl font-extrabold tracking-tight text-[#F3EFE5] sm:text-5xl">
            Planning without checking your{' '}
            <span className="font-editorial font-normal italic text-[#FF695A]">
              bank balance?
            </span>{' '}
            Brave.
          </h2>
          <p className="mt-2 max-w-2xl text-sm text-[#858B98]">
            इतका विचार? आधी destination ठरव! Configure your dates, squad, and
            comfort level to trigger our Budget Reality Check.
          </p>
        </div>
        <span className="font-mono-code self-start rounded-full border border-[#B9A5FF]/40 bg-[#B9A5FF]/10 px-3.5 py-1.5 text-xs font-semibold text-[#B9A5FF] md:self-auto">
          Budget: Limited. Attitude: Unlimited.
        </span>
      </div>

      <div className="grid gap-8 lg:grid-cols-12">
        {/* Dashboard Input Panel */}
        <form
          onSubmit={handleCalculate}
          className="editorial-glass rounded-[2rem] p-6 sm:p-8 lg:col-span-7"
        >
          <div className="grid gap-5 sm:grid-cols-2">
            {/* Destination */}
            <div className="sm:col-span-2">
              <label
                htmlFor="planner-dest"
                className="font-mono-code mb-2 block text-[11px] font-bold tracking-wider text-[#B9A5FF] uppercase"
              >
                01. Destination
              </label>
              <select
                id="planner-dest"
                value={selectedDestinationId}
                onChange={(e) => {
                  onSelectDestinationId(e.target.value);
                  setBreakdown(null);
                  setDirty(true);
                }}
                className="w-full rounded-2xl border border-[#F3EFE5]/15 bg-[#101116] px-4 py-3.5 text-sm font-semibold text-[#F3EFE5] outline-none focus:border-[#C7F464]"
              >
                {DESTINATIONS.map((d) => (
                  <option key={d.id} value={d.id}>
                    {d.name} — {d.region} (From {formatInr(d.startingPrice)})
                  </option>
                ))}
              </select>
            </div>

            {/* Departure Date */}
            <div>
              <label
                htmlFor="planner-dep"
                className="font-mono-code mb-2 flex items-center gap-1.5 text-[11px] font-bold tracking-wider text-[#B9A5FF] uppercase"
              >
                <Calendar className="h-3.5 w-3.5 text-[#C7F464]" />
                02. Departure Date
              </label>
              <input
                id="planner-dep"
                type="date"
                value={departureDate}
                onChange={(e) => {
                  setDepartureDate(e.target.value);
                  setBreakdown(null);
                  setDirty(true);
                  onShowToast(
                    'Choose your dates. Your attendance shortage is your problem.',
                    'roast'
                  );
                }}
                className="w-full rounded-2xl border border-[#F3EFE5]/15 bg-[#101116] px-4 py-3.5 text-sm text-[#F3EFE5] outline-none focus:border-[#C7F464]"
              />
            </div>

            {/* Return Date */}
            <div>
              <label
                htmlFor="planner-ret"
                className="font-mono-code mb-2 flex items-center gap-1.5 text-[11px] font-bold tracking-wider text-[#B9A5FF] uppercase"
              >
                <Calendar className="h-3.5 w-3.5 text-[#C7F464]" />
                03. Return Date
              </label>
              <input
                id="planner-ret"
                type="date"
                value={returnDate}
                onChange={(e) => {
                  setReturnDate(e.target.value);
                  setBreakdown(null);
                  setDirty(true);
                }}
                className="w-full rounded-2xl border border-[#F3EFE5]/15 bg-[#101116] px-4 py-3.5 text-sm text-[#F3EFE5] outline-none focus:border-[#C7F464]"
              />
            </div>

            {/* Travellers */}
            <div>
              <label className="font-mono-code mb-2 flex items-center gap-1.5 text-[11px] font-bold tracking-wider text-[#B9A5FF] uppercase">
                <Users className="h-3.5 w-3.5 text-[#C7F464]" />
                04. Travellers
              </label>
              <div className="flex items-center justify-between rounded-2xl border border-[#F3EFE5]/15 bg-[#101116] px-3 py-2.5">
                <button
                  type="button"
                  onClick={() => {
                    const next = Math.max(1, travellers - 1);
                    setTravellers(next);
                    setBreakdown(null);
                    setDirty(true);
                    if (next === 1) {
                      onShowToast(
                        'Travelling alone? Character development arc unlocked.',
                        'roast'
                      );
                    }
                  }}
                  className="flex h-8 w-8 items-center justify-center rounded-xl bg-[#161920] text-base font-bold text-[#FF695A] hover:bg-[#FF695A] hover:text-[#101116]"
                >
                  -
                </button>
                <span className="font-mono-code text-sm font-bold text-[#F3EFE5]">
                  {travellers} {travellers === 1 ? 'Solo Soul' : 'Travellers'}
                </span>
                <button
                  type="button"
                  onClick={() => {
                    setTravellers((t) => Math.min(20, t + 1));
                    setBreakdown(null);
                    setDirty(true);
                  }}
                  className="flex h-8 w-8 items-center justify-center rounded-xl bg-[#161920] text-base font-bold text-[#C7F464] hover:bg-[#C7F464] hover:text-[#101116]"
                >
                  +
                </button>
              </div>
            </div>

            {/* Budget Per Person */}
            <div>
              <label
                htmlFor="planner-budget"
                className="font-mono-code mb-2 block text-[11px] font-bold tracking-wider text-[#B9A5FF] uppercase"
              >
                05. Budget Per Person (₹)
              </label>
              <input
                id="planner-budget"
                type="number"
                min={1}
                value={budgetInput}
                onChange={(e) => {
                  setBudgetInput(e.target.value);
                  setBreakdown(null);
                  setDirty(true);
                }}
                placeholder="e.g. 20000"
                className="font-mono-code w-full rounded-2xl border border-[#F3EFE5]/15 bg-[#101116] px-4 py-3.5 text-sm font-bold text-[#C7F464] outline-none focus:border-[#C7F464]"
              />
            </div>

            {/* Travel Type */}
            <div className="sm:col-span-2">
              <span className="font-mono-code mb-2 block text-[11px] font-bold tracking-wider text-[#B9A5FF] uppercase">
                06. Squad Dynamic
              </span>
              <div className="flex flex-wrap gap-2">
                {TRAVEL_TYPES.map((type) => (
                  <button
                    key={type}
                    type="button"
                    onClick={() => {
                      setTravelType(type);
                      setBreakdown(null);
                      setDirty(true);
                    }}
                    className={`rounded-full border px-4 py-1.5 text-xs font-bold transition ${
                      travelType === type
                        ? 'border-[#B9A5FF] bg-[#B9A5FF] text-[#101116]'
                        : 'border-[#F3EFE5]/15 bg-[#101116] text-[#F3EFE5]/80 hover:border-[#C7F464]/50'
                    }`}
                  >
                    {type}
                  </button>
                ))}
              </div>
            </div>

            {/* Preferred Accommodation */}
            <div className="sm:col-span-2">
              <span className="font-mono-code mb-2 block text-[11px] font-bold tracking-wider text-[#B9A5FF] uppercase">
                07. Preferred Accommodation
              </span>
              <div className="grid gap-3 sm:grid-cols-2">
                {ACCOMMODATION_TIERS.map((tier) => {
                  const selected = tier.id === accommodationId;
                  return (
                    <button
                      key={tier.id}
                      type="button"
                      onClick={() => {
                        setAccommodationId(tier.id);
                        setBreakdown(null);
                        setDirty(true);
                      }}
                      className={`rounded-2xl border p-3.5 text-left transition ${
                        selected
                          ? 'border-[#C7F464] bg-[#075B50]/45'
                          : 'border-[#F3EFE5]/10 bg-[#101116]/85 hover:border-[#F3EFE5]/30'
                      }`}
                    >
                      <div className="flex items-center justify-between">
                        <span className="text-sm font-bold text-[#F3EFE5]">
                          {tier.label}
                        </span>
                        <span className="font-mono-code text-xs font-bold text-[#C7F464]">
                          {tier.multiplier}x
                        </span>
                      </div>
                      <p className="mt-1 text-xs text-[#858B98]">
                        {tier.sarcasticNote}
                      </p>
                    </button>
                  );
                })}
              </div>
            </div>
          </div>

          <div className="mt-7 flex flex-col gap-3 sm:flex-row">
            <button
              type="button"
              onClick={handleCancelClick}
              className="inline-flex items-center justify-center gap-2 rounded-2xl border border-[#F3EFE5]/15 bg-[#101116] px-5 py-3.5 text-xs font-bold text-[#858B98] transition hover:border-[#FF695A] hover:text-[#FF695A]"
            >
              <RotateCcw className="h-4 w-4" />
              Cancel / Reset
            </button>
            <button
              type="submit"
              className="inline-flex flex-1 items-center justify-center gap-2 rounded-2xl bg-[#C7F464] px-6 py-3.5 text-sm font-extrabold text-[#101116] shadow-lg shadow-[#C7F464]/20 transition hover:bg-[#d6f97f]"
            >
              <Calculator className="h-4 w-4" />
              Calculate My Budget
            </button>
          </div>
        </form>

        {/* Results & Visual Cost Breakdown Dashboard */}
        <div className="lg:col-span-5">
          {breakdown ? (
            <div className="emerald-glass animate-fade-up rounded-[2rem] p-6 sm:p-8">
              <div
                className={`rounded-2xl border p-4 ${
                  breakdown.severity === 'roast'
                    ? 'border-[#FF695A]/70 bg-[#FF695A]/15'
                    : breakdown.severity === 'warning'
                    ? 'border-[#B9A5FF]/70 bg-[#B9A5FF]/15'
                    : 'border-[#C7F464]/70 bg-[#C7F464]/15'
                }`}
              >
                <div className="flex items-start gap-3">
                  <AlertTriangle
                    className={`mt-0.5 h-5 w-5 shrink-0 ${
                      breakdown.severity === 'roast'
                        ? 'text-[#FF695A]'
                        : breakdown.severity === 'warning'
                        ? 'text-[#B9A5FF]'
                        : 'text-[#C7F464]'
                    }`}
                  />
                  <div>
                    <p className="font-mono-code text-[10px] font-bold tracking-widest uppercase">
                      REALITY CHECK VERDICT
                    </p>
                    <p className="mt-1 text-sm font-bold text-[#F3EFE5]">
                      {breakdown.realityCheckMessage}
                    </p>
                  </div>
                </div>
              </div>

              <div className="mt-6">
                <p className="font-mono-code text-xs text-[#858B98] uppercase">
                  {breakdown.destinationName} • {breakdown.days} Days •{' '}
                  {breakdown.travellers} Traveller(s)
                </p>
                <p className="font-mono-code mt-1 text-4xl font-extrabold text-[#C7F464]">
                  {formatInr(breakdown.totalEstimatedCost)}
                </p>
                <p className="text-xs text-[#F3EFE5]/75">
                  Total Estimated Cost ({formatInr(breakdown.costPerPerson)} per
                  person)
                </p>

                {/* Visual Proportional Cost Bar */}
                <div className="mt-5">
                  <div className="flex h-3 w-full overflow-hidden rounded-full bg-[#101116]">
                    <div
                      style={{ width: `${stayPct}%` }}
                      className="bg-[#C7F464]"
                      title="Accommodation"
                    />
                    <div
                      style={{ width: `${travelPct}%` }}
                      className="bg-[#B9A5FF]"
                      title="Travel"
                    />
                    <div
                      style={{ width: `${activityPct}%` }}
                      className="bg-[#FF695A]"
                      title="Activities"
                    />
                  </div>
                  <div className="mt-2 flex justify-between font-mono-code text-[10px] text-[#858B98]">
                    <span className="text-[#C7F464]">■ Stay {stayPct}%</span>
                    <span className="text-[#B9A5FF]">■ Travel {travelPct}%</span>
                    <span className="text-[#FF695A]">
                      ■ Fun {activityPct}%
                    </span>
                  </div>
                </div>

                <dl className="mt-6 space-y-3 border-t border-[#F3EFE5]/15 pt-4 text-sm">
                  <div className="flex justify-between">
                    <dt className="text-[#858B98]">Accommodation</dt>
                    <dd className="font-mono-code font-bold text-[#F3EFE5]">
                      {formatInr(breakdown.accommodationCost)}
                    </dd>
                  </div>
                  <div className="flex justify-between">
                    <dt className="text-[#858B98]">Travel & Transfers</dt>
                    <dd className="font-mono-code font-bold text-[#F3EFE5]">
                      {formatInr(breakdown.travelCost)}
                    </dd>
                  </div>
                  <div className="flex justify-between">
                    <dt className="text-[#858B98]">Activities & Bad Ideas</dt>
                    <dd className="font-mono-code font-bold text-[#F3EFE5]">
                      {formatInr(breakdown.activityCost)}
                    </dd>
                  </div>
                </dl>

                <button
                  type="button"
                  onClick={handleAddToItinerary}
                  className="mt-6 inline-flex w-full items-center justify-center gap-2 rounded-2xl bg-[#FF695A] px-5 py-3.5 text-sm font-extrabold text-[#101116] transition hover:opacity-95"
                >
                  <BookmarkPlus className="h-4 w-4" />
                  Add to My Itinerary
                </button>
              </div>
            </div>
          ) : (
            <div className="editorial-glass flex h-full flex-col justify-center rounded-[2rem] p-8 text-center">
              <Gauge className="mx-auto h-10 w-10 text-[#C7F464]" />
              <p className="font-mono-code mt-4 text-xs font-bold text-[#B9A5FF]">
                AWAITING TELEMETRY
              </p>
              <h3 className="font-display mt-2 text-2xl font-extrabold text-[#F3EFE5]">
                Your wallet awaits its verdict.
              </h3>
              <p className="mt-3 text-sm leading-relaxed text-[#858B98]">
                Set your dates, crew size, and target budget, then click{' '}
                <strong className="text-[#C7F464]">Calculate My Budget</strong>{' '}
                to see if your trip is feasible or pure financial fiction.
              </p>
              <button
                type="button"
                onClick={handleAddToItinerary}
                className="mx-auto mt-6 inline-flex items-center gap-2 rounded-full border border-[#F3EFE5]/20 bg-[#101116] px-5 py-2.5 text-xs font-bold text-[#F3EFE5] transition hover:border-[#C7F464] hover:text-[#C7F464]"
              >
                <BookmarkPlus className="h-4 w-4" />
                Quick-Add Current Plan
              </button>
            </div>
          )}
        </div>
      </div>

      {/* Exit Intention Modal */}
      {showExitConfirm && (
        <div className="fixed inset-0 z-50 flex items-center justify-center bg-black/80 p-4 backdrop-blur-sm">
          <div className="editorial-glass max-w-md rounded-3xl border border-[#FF695A]/60 p-6">
            <h3 className="font-display text-xl font-extrabold text-[#FF695A]">
              Leaving already? Your vacation hasn&apos;t even started.
            </h3>
            <p className="mt-2 text-sm text-[#F3EFE5]/80">
              You have unsaved planning edits. Are you actually going to abandon
              your dreams and go answer emails instead?
            </p>
            <div className="mt-6 flex justify-end gap-3">
              <button
                type="button"
                onClick={performReset}
                className="rounded-full border border-[#F3EFE5]/20 px-4 py-2 text-xs font-bold text-[#858B98] hover:text-[#F3EFE5]"
              >
                Discard & Leave
              </button>
              <button
                type="button"
                onClick={() => setShowExitConfirm(false)}
                className="rounded-full bg-[#C7F464] px-5 py-2 text-xs font-extrabold text-[#101116]"
              >
                Continue Planning
              </button>
            </div>
          </div>
        </div>
      )}
    </section>
  );
};
