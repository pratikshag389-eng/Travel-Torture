import React, { useState } from 'react';
import {
  Edit3,
  Trash2,
  Luggage,
  ShoppingBag,
  Plus,
  X,
} from 'lucide-react';
import { ItineraryItem } from '../types/travel';
import { formatInr } from '../data/travelData';

interface ItinerarySectionProps {
  items: ItineraryItem[];
  onEditItem: (
    id: string,
    updates: {
      departureDate: string;
      returnDate: string;
      travellers: number;
      notes: string;
    }
  ) => void;
  onRemoveItem: (id: string) => void;
  onBookMatchingPackage: (item: ItineraryItem) => void;
  onJumpToPlanner: () => void;
}

export const ItinerarySection: React.FC<ItinerarySectionProps> = ({
  items,
  onEditItem,
  onRemoveItem,
  onBookMatchingPackage,
  onJumpToPlanner,
}) => {
  const [editing, setEditing] = useState<ItineraryItem | null>(null);
  const [editDep, setEditDep] = useState('');
  const [editRet, setEditRet] = useState('');
  const [editTravellers, setEditTravellers] = useState(1);
  const [editNotes, setEditNotes] = useState('');

  const totalCost = items.reduce((sum, item) => sum + item.estimatedTotal, 0);

  const openEdit = (item: ItineraryItem) => {
    setEditing(item);
    setEditDep(item.departureDate);
    setEditRet(item.returnDate);
    setEditTravellers(item.travellers);
    setEditNotes(item.notes);
  };

  const handleSaveEdit = (e: React.FormEvent) => {
    e.preventDefault();
    if (!editing) return;
    onEditItem(editing.id, {
      departureDate: editDep,
      returnDate: editRet,
      travellers: Math.max(1, editTravellers),
      notes: editNotes,
    });
    setEditing(null);
  };

  return (
    <section
      id="itinerary"
      className="border-y border-[#F3EFE5]/10 bg-[#161920]/60 py-20"
    >
      <div className="mx-auto max-w-7xl px-4 sm:px-6 lg:px-8">
        <div className="flex flex-col justify-between gap-6 border-b border-[#F3EFE5]/10 pb-8 sm:flex-row sm:items-end">
          <div>
            <span className="font-mono-code inline-block rounded-full bg-[#B9A5FF]/15 px-3 py-1 text-[11px] font-bold tracking-widest text-[#B9A5FF] uppercase">
              04 // MY ITINERARY ({items.length})
            </span>
            <h2 className="font-display mt-3 text-4xl font-extrabold text-[#F3EFE5] sm:text-5xl">
              Proof you{' '}
              <span className="font-editorial font-normal italic text-[#C7F464]">
                planned
              </span>{' '}
              something.
            </h2>
            <p className="mt-2 text-sm text-[#858B98]">
              Live timeline. Totals recalculate automatically when you edit
              dates or travellers.
            </p>
          </div>

          <div className="emerald-glass flex items-center gap-5 rounded-3xl px-6 py-4">
            <div>
              <span className="font-mono-code block text-[10px] tracking-widest text-[#F3EFE5]/70 uppercase">
                Total Planned Damage
              </span>
              <span className="font-mono-code text-2xl font-extrabold text-[#C7F464]">
                {formatInr(totalCost)}
              </span>
            </div>
            <button
              type="button"
              onClick={onJumpToPlanner}
              className="inline-flex items-center gap-1.5 rounded-full bg-[#C7F464] px-4 py-2.5 text-xs font-extrabold text-[#101116] transition hover:scale-[1.03]"
            >
              <Plus className="h-4 w-4" />
              Add Trip
            </button>
          </div>
        </div>

        {items.length === 0 ? (
          <div className="editorial-glass mt-10 rounded-[2rem] p-12 text-center">
            <Luggage className="mx-auto h-11 w-11 text-[#B9A5FF]" />
            <h3 className="font-display mt-4 text-2xl font-extrabold text-[#F3EFE5]">
              परत घरी बसणार? काय उपयोग मग!
            </h3>
            <p className="mx-auto mt-2 max-w-md text-sm text-[#858B98]">
              Your itinerary is empty. Use the Trip Planner above to lock in a
              plan before another weekend disappears.
            </p>
            <button
              type="button"
              onClick={onJumpToPlanner}
              className="mt-6 rounded-full bg-[#C7F464] px-6 py-3 text-xs font-extrabold text-[#101116]"
            >
              Open Trip Planner
            </button>
          </div>
        ) : (
          <div className="relative mt-10 space-y-6 border-l-2 border-[#B9A5FF]/40 pl-6 sm:pl-8">
            {items.map((item, idx) => (
              <div
                key={item.id}
                className="editorial-glass editorial-card relative rounded-3xl p-6"
              >
                {/* Timeline node */}
                <span className="font-mono-code absolute top-7 -left-[35px] flex h-6 w-6 items-center justify-center rounded-full bg-[#C7F464] text-[10px] font-extrabold text-[#101116] sm:-left-[43px]">
                  {idx + 1}
                </span>

                <div className="flex flex-wrap items-start justify-between gap-4">
                  <div>
                    <span className="font-mono-code text-[11px] font-bold text-[#B9A5FF] uppercase">
                      {item.travelType} • {item.accommodationLabel}
                    </span>
                    <h3 className="font-display mt-1 text-2xl font-extrabold text-[#F3EFE5]">
                      {item.destinationName}
                    </h3>
                    <p className="font-mono-code mt-1 text-xs text-[#C7F464]">
                      {item.departureDate} → {item.returnDate} •{' '}
                      {item.travellers} traveller(s)
                    </p>
                  </div>

                  <div className="flex items-center gap-2">
                    <button
                      type="button"
                      onClick={() => openEdit(item)}
                      aria-label={`Edit ${item.destinationName}`}
                      className="rounded-full border border-[#F3EFE5]/15 bg-[#101116] p-2.5 text-[#B9A5FF] hover:border-[#B9A5FF]"
                    >
                      <Edit3 className="h-4 w-4" />
                    </button>
                    <button
                      type="button"
                      onClick={() => onRemoveItem(item.id)}
                      aria-label={`Remove ${item.destinationName}`}
                      className="rounded-full border border-[#F3EFE5]/15 bg-[#101116] p-2.5 text-[#FF695A] hover:border-[#FF695A]"
                    >
                      <Trash2 className="h-4 w-4" />
                    </button>
                  </div>
                </div>

                {item.linkedPackageTitle && (
                  <p className="mt-3 inline-block rounded-full border border-[#075B50] bg-[#075B50]/35 px-3 py-1 text-xs font-semibold text-[#C7F464]">
                    Matched Package: {item.linkedPackageTitle}
                  </p>
                )}

                {item.notes && (
                  <p className="mt-3 text-xs text-[#858B98]">{item.notes}</p>
                )}

                <div className="mt-5 flex flex-wrap items-center justify-between gap-4 border-t border-[#F3EFE5]/10 pt-4">
                  <div>
                    <span className="font-mono-code block text-[10px] text-[#858B98] uppercase">
                      Estimated Total
                    </span>
                    <span className="font-mono-code text-xl font-extrabold text-[#C7F464]">
                      {formatInr(item.estimatedTotal)}
                    </span>
                  </div>
                  <button
                    type="button"
                    onClick={() => onBookMatchingPackage(item)}
                    className="inline-flex items-center gap-2 rounded-full bg-[#FF695A] px-5 py-2.5 text-xs font-extrabold text-[#101116] transition hover:opacity-95"
                  >
                    <ShoppingBag className="h-3.5 w-3.5" />
                    Send Package to Cart
                  </button>
                </div>
              </div>
            ))}
          </div>
        )}
      </div>

      {/* Edit Modal */}
      {editing && (
        <div className="fixed inset-0 z-50 flex items-center justify-center bg-black/80 p-4 backdrop-blur-sm">
          <form
            onSubmit={handleSaveEdit}
            className="editorial-glass w-full max-w-md rounded-3xl p-6"
          >
            <div className="flex items-center justify-between">
              <h3 className="font-display text-xl font-extrabold text-[#F3EFE5]">
                Edit {editing.destinationName}
              </h3>
              <button
                type="button"
                onClick={() => setEditing(null)}
                className="rounded-lg p-1.5 text-[#858B98] hover:text-[#F3EFE5]"
              >
                <X className="h-5 w-5" />
              </button>
            </div>
            <div className="mt-4 space-y-3">
              <div>
                <label className="mb-1 block text-xs text-[#858B98]">
                  Departure Date
                </label>
                <input
                  type="date"
                  value={editDep}
                  onChange={(e) => setEditDep(e.target.value)}
                  className="w-full rounded-xl border border-[#F3EFE5]/15 bg-[#101116] px-3 py-2.5 text-sm text-[#F3EFE5]"
                />
              </div>
              <div>
                <label className="mb-1 block text-xs text-[#858B98]">
                  Return Date
                </label>
                <input
                  type="date"
                  value={editRet}
                  onChange={(e) => setEditRet(e.target.value)}
                  className="w-full rounded-xl border border-[#F3EFE5]/15 bg-[#101116] px-3 py-2.5 text-sm text-[#F3EFE5]"
                />
              </div>
              <div>
                <label className="mb-1 block text-xs text-[#858B98]">
                  Travellers
                </label>
                <input
                  type="number"
                  min={1}
                  max={20}
                  value={editTravellers}
                  onChange={(e) =>
                    setEditTravellers(Math.max(1, Number(e.target.value) || 1))
                  }
                  className="w-full rounded-xl border border-[#F3EFE5]/15 bg-[#101116] px-3 py-2.5 text-sm text-[#F3EFE5]"
                />
              </div>
              <div>
                <label className="mb-1 block text-xs text-[#858B98]">
                  Notes
                </label>
                <textarea
                  rows={2}
                  value={editNotes}
                  onChange={(e) => setEditNotes(e.target.value)}
                  className="w-full rounded-xl border border-[#F3EFE5]/15 bg-[#101116] px-3 py-2.5 text-sm text-[#F3EFE5]"
                />
              </div>
            </div>
            <div className="mt-5 flex justify-end gap-2">
              <button
                type="button"
                onClick={() => setEditing(null)}
                className="rounded-full border border-[#F3EFE5]/15 px-4 py-2 text-xs font-semibold text-[#858B98]"
              >
                Cancel
              </button>
              <button
                type="submit"
                className="rounded-full bg-[#C7F464] px-5 py-2 text-xs font-extrabold text-[#101116]"
              >
                Save Changes
              </button>
            </div>
          </form>
        </div>
      )}
    </section>
  );
};
