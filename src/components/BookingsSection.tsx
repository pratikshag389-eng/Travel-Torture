import React, { useState } from 'react';
import { Ticket, Eye, XCircle, X } from 'lucide-react';
import { BookingRecord } from '../types/travel';
import { formatInr } from '../data/travelData';

interface BookingsSectionProps {
  bookings: BookingRecord[];
  onCancelBooking: (refCode: string) => void;
  onJumpToPackages: () => void;
}

export const BookingsSection: React.FC<BookingsSectionProps> = ({
  bookings,
  onCancelBooking,
  onJumpToPackages,
}) => {
  const [detailBooking, setDetailBooking] = useState<BookingRecord | null>(
    null
  );
  const [cancelTarget, setCancelTarget] = useState<BookingRecord | null>(null);

  return (
    <section
      id="bookings"
      className="border-t border-[#F3EFE5]/10 bg-[#161920]/65 py-20"
    >
      <div className="mx-auto max-w-7xl px-4 sm:px-6 lg:px-8">
        <div className="border-b border-[#F3EFE5]/10 pb-8">
          <span className="font-mono-code inline-block rounded-full bg-[#075B50] px-3.5 py-1 text-[11px] font-bold tracking-widest text-[#C7F464] uppercase">
            06 // MY BOOKINGS ({bookings.length})
          </span>
          <h2 className="font-display mt-3 text-4xl font-extrabold text-[#F3EFE5] sm:text-5xl">
            Simulated{' '}
            <span className="font-editorial font-normal italic text-[#C7F464]">
              Hall of Fame.
            </span>
          </h2>
          <p className="mt-2 text-xs text-[#858B98]">
            Simulated Competition Prototype — No real travel reservation or
            payment was processed.
          </p>
        </div>

        {bookings.length === 0 ? (
          <div className="editorial-glass mt-10 rounded-[2rem] p-12 text-center">
            <Ticket className="mx-auto h-11 w-11 text-[#C7F464]" />
            <h3 className="font-display mt-4 text-2xl font-extrabold text-[#F3EFE5]">
              No simulated bookings yet. Only tabs open.
            </h3>
            <p className="mx-auto mt-2 max-w-md text-sm text-[#858B98]">
              Add a travel package to your cart and complete simulated checkout
              to earn your boarding stub.
            </p>
            <button
              type="button"
              onClick={onJumpToPackages}
              className="mt-6 rounded-full bg-[#C7F464] px-6 py-3 text-xs font-extrabold text-[#101116]"
            >
              Browse Travel Packages
            </button>
          </div>
        ) : (
          <div className="mt-10 grid gap-6 md:grid-cols-2">
            {bookings.map((booking) => {
              const cancelled = booking.status.includes('Cancelled');
              return (
                <div
                  key={booking.referenceCode}
                  className="editorial-glass editorial-card rounded-[2rem] p-6"
                >
                  <div className="flex flex-wrap items-center justify-between gap-2">
                    <span className="font-mono-code inline-flex items-center gap-1.5 rounded-full bg-[#B9A5FF]/15 px-3 py-1 text-xs font-bold text-[#B9A5FF]">
                      <Ticket className="h-3.5 w-3.5" />
                      {booking.referenceCode}
                    </span>
                    <span
                      className={`font-mono-code rounded-full px-3 py-1 text-[11px] font-bold ${
                        cancelled
                          ? 'bg-[#FF695A]/15 text-[#FF695A]'
                          : 'bg-[#075B50] text-[#C7F464]'
                      }`}
                    >
                      {booking.status}
                    </span>
                  </div>

                  <h3 className="font-display mt-4 text-2xl font-extrabold text-[#F3EFE5]">
                    {booking.destinationSummary}
                  </h3>
                  <p className="font-mono-code mt-1 text-xs text-[#858B98]">
                    {booking.travelDates} • {booking.travellers} traveller(s)
                  </p>
                  <p className="mt-3 border-l-2 border-[#B9A5FF] pl-3 text-xs font-medium text-[#F3EFE5]/85">
                    {booking.sarcasticNote}
                  </p>

                  <div className="mt-6 flex flex-wrap items-center justify-between gap-3 border-t border-dashed border-[#F3EFE5]/18 pt-4">
                    <div>
                      <span className="font-mono-code block text-[10px] text-[#858B98] uppercase">
                        Simulated Total
                      </span>
                      <span className="font-mono-code text-xl font-extrabold text-[#C7F464]">
                        {formatInr(booking.totalAmount)}
                      </span>
                    </div>

                    <div className="flex gap-2">
                      <button
                        type="button"
                        onClick={() => setDetailBooking(booking)}
                        className="inline-flex items-center gap-1.5 rounded-full border border-[#F3EFE5]/15 bg-[#101116] px-4 py-2 text-xs font-bold text-[#F3EFE5] hover:border-[#B9A5FF] hover:text-[#B9A5FF]"
                      >
                        <Eye className="h-3.5 w-3.5" />
                        Details
                      </button>
                      {!cancelled && (
                        <button
                          type="button"
                          onClick={() => setCancelTarget(booking)}
                          className="inline-flex items-center gap-1.5 rounded-full border border-[#FF695A]/60 bg-[#FF695A]/12 px-4 py-2 text-xs font-bold text-[#FF695A] hover:bg-[#FF695A] hover:text-[#101116]"
                        >
                          <XCircle className="h-3.5 w-3.5" />
                          Cancel
                        </button>
                      )}
                    </div>
                  </div>
                </div>
              );
            })}
          </div>
        )}
      </div>

      {/* Booking Details Modal */}
      {detailBooking && (
        <div className="fixed inset-0 z-50 flex items-center justify-center bg-black/80 p-4 backdrop-blur-sm">
          <div className="editorial-glass w-full max-w-md rounded-3xl p-6">
            <div className="flex items-center justify-between">
              <span className="font-mono-code text-xs font-bold text-[#B9A5FF]">
                {detailBooking.referenceCode}
              </span>
              <button
                type="button"
                onClick={() => setDetailBooking(null)}
                className="rounded-lg p-1 text-[#858B98] hover:text-[#F3EFE5]"
              >
                <X className="h-5 w-5" />
              </button>
            </div>
            <h3 className="font-display mt-2 text-2xl font-extrabold text-[#F3EFE5]">
              {detailBooking.destinationSummary}
            </h3>
            <dl className="mt-4 space-y-2 text-sm">
              <div className="flex justify-between">
                <dt className="text-[#858B98]">Traveller</dt>
                <dd className="text-[#F3EFE5]">{detailBooking.fullName}</dd>
              </div>
              <div className="flex justify-between">
                <dt className="text-[#858B98]">Email</dt>
                <dd className="text-[#F3EFE5]">{detailBooking.email}</dd>
              </div>
              <div className="flex justify-between">
                <dt className="text-[#858B98]">Phone</dt>
                <dd className="text-[#F3EFE5]">{detailBooking.phone}</dd>
              </div>
              <div className="flex justify-between">
                <dt className="text-[#858B98]">Travel Dates</dt>
                <dd className="text-[#F3EFE5]">{detailBooking.travelDates}</dd>
              </div>
              <div className="flex justify-between">
                <dt className="text-[#858B98]">Status</dt>
                <dd className="text-[#B9A5FF]">{detailBooking.status}</dd>
              </div>
              <div className="flex justify-between border-t border-[#F3EFE5]/15 pt-2 font-bold">
                <dt className="text-[#F3EFE5]">Simulated Total</dt>
                <dd className="font-mono-code text-[#C7F464]">
                  {formatInr(detailBooking.totalAmount)}
                </dd>
              </div>
            </dl>
            <p className="mt-4 text-[11px] text-[#858B98]">
              Simulated competition booking — no real travel reservation was
              made.
            </p>
          </div>
        </div>
      )}

      {/* Cancel Confirmation Dialog */}
      {cancelTarget && (
        <div className="fixed inset-0 z-50 flex items-center justify-center bg-black/80 p-4 backdrop-blur-sm">
          <div className="editorial-glass max-w-md rounded-3xl border border-[#FF695A]/60 p-6">
            <h3 className="font-display text-xl font-extrabold text-[#FF695A]">
              Getting cold feet?
            </h3>
            <p className="mt-2 text-sm text-[#F3EFE5]/85">
              Cancel simulated booking{' '}
              <strong className="text-[#C7F464]">
                {cancelTarget.referenceCode}
              </strong>{' '}
              ({cancelTarget.destinationSummary})? Your group chat will judge
              you forever.
            </p>
            <div className="mt-6 flex justify-end gap-3">
              <button
                type="button"
                onClick={() => setCancelTarget(null)}
                className="rounded-full border border-[#F3EFE5]/20 px-4 py-2 text-xs font-bold text-[#F3EFE5]"
              >
                Keep Trip
              </button>
              <button
                type="button"
                onClick={() => {
                  onCancelBooking(cancelTarget.referenceCode);
                  setCancelTarget(null);
                  setDetailBooking(null);
                }}
                className="rounded-full bg-[#FF695A] px-5 py-2 text-xs font-extrabold text-[#101116]"
              >
                Yes, Cancel It
              </button>
            </div>
          </div>
        </div>
      )}
    </section>
  );
};
