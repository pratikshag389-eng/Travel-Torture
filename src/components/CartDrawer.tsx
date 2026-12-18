import React, { useState } from 'react';
import {
  X,
  Trash2,
  ShoppingBag,
  CheckCircle2,
  Plus,
  Minus,
} from 'lucide-react';
import { BookingRecord, CartItem, ToastTone } from '../types/travel';
import { formatInr } from '../data/travelData';

interface CartDrawerProps {
  isOpen: boolean;
  items: CartItem[];
  onClose: () => void;
  onUpdateTravellers: (packageId: string, delta: number) => void;
  onRemoveItem: (packageId: string) => void;
  onShowToast: (message: string, tone?: ToastTone) => void;
  onTriggerLoading: (message: string, callback: () => void) => void;
  onConfirmBooking: (record: BookingRecord) => void;
}

export const CartDrawer: React.FC<CartDrawerProps> = ({
  isOpen,
  items,
  onClose,
  onUpdateTravellers,
  onRemoveItem,
  onShowToast,
  onTriggerLoading,
  onConfirmBooking,
}) => {
  const [fullName, setFullName] = useState('');
  const [email, setEmail] = useState('');
  const [phone, setPhone] = useState('');
  const [travellersInput, setTravellersInput] = useState('2');
  const [travelDates, setTravelDates] = useState('Next Month • Flexible');

  if (!isOpen) return null;

  const totalCartTravellers = items.reduce((sum, i) => sum + i.travellers, 0);
  const subtotal = items.reduce(
    (sum, i) => sum + i.pricePerPerson * i.travellers,
    0
  );
  const discountRate = totalCartTravellers >= 4 ? 0.1 : 0.05;
  const discountLabel =
    totalCartTravellers >= 4
      ? 'Group Chaos Discount (10%)'
      : 'Emotional Support Discount (5%)';
  const discount = items.length > 0 ? Math.round(subtotal * discountRate) : 0;
  const finalTotal = Math.max(0, subtotal - discount);

  const handleCheckout = (e: React.FormEvent) => {
    e.preventDefault();
    if (items.length === 0) {
      onShowToast(
        'Your cart is empty. Trying to check out thin air?',
        'error'
      );
      return;
    }
    if (fullName.trim().length < 2) {
      onShowToast(
        "Enter your full name. 'Anonymous Escapee' doesn't count.",
        'error'
      );
      return;
    }
    if (!email.includes('@') || !email.includes('.')) {
      onShowToast(
        'Enter a valid email so we know where to send your fake ticket.',
        'error'
      );
      return;
    }
    if (phone.replace(/\D/g, '').length < 10) {
      onShowToast('Phone number needs at least 10 digits.', 'error');
      return;
    }
    const travCount = Number(travellersInput);
    if (!Number.isFinite(travCount) || travCount < 1) {
      onShowToast('Number of travellers must be at least 1.', 'error');
      return;
    }
    if (!travelDates.trim()) {
      onShowToast('Enter travel dates unless you plan to teleport.', 'error');
      return;
    }

    onTriggerLoading(
      'About to spend your savings? Respect. Simulating checkout...',
      () => {
        const refCode = `TT-2026-${Math.floor(1000 + Math.random() * 9000)}`;
        const record: BookingRecord = {
          referenceCode: refCode,
          fullName: fullName.trim(),
          email: email.trim(),
          phone: phone.trim(),
          destinationSummary: items.map((i) => i.destinationName).join(' + '),
          travelDates: travelDates.trim(),
          travellers: Math.max(totalCartTravellers, travCount),
          subtotal,
          discount,
          totalAmount: finalTotal,
          status: 'Confirmed (Simulated)',
          createdAt: new Date().toLocaleString(),
          sarcasticNote:
            'Payment simulation successful. Your wallet may need emotional support.',
        };
        onConfirmBooking(record);
      }
    );
  };

  return (
    <div className="fixed inset-0 z-50 flex justify-end bg-black/80 backdrop-blur-sm">
      <div className="flex h-full w-full max-w-lg flex-col border-l border-[#F3EFE5]/15 bg-[#101116] shadow-2xl">
        <div className="flex items-center justify-between border-b border-[#F3EFE5]/10 px-6 py-4">
          <div className="flex items-center gap-2.5">
            <span className="flex h-8 w-8 items-center justify-center rounded-xl bg-[#C7F464] text-[#101116]">
              <ShoppingBag className="h-4 w-4" />
            </span>
            <div>
              <h2 className="font-display text-lg font-extrabold text-[#F3EFE5]">
                Cart & Checkout
              </h2>
              <p className="font-mono-code text-[10px] text-[#858B98] uppercase">
                Simulated Transaction Mode
              </p>
            </div>
          </div>
          <button
            type="button"
            onClick={onClose}
            aria-label="Close cart"
            className="rounded-full p-2 text-[#858B98] hover:bg-[#161920] hover:text-[#F3EFE5]"
          >
            <X className="h-5 w-5" />
          </button>
        </div>

        <div className="flex-1 overflow-y-auto p-6">
          {items.length === 0 ? (
            <div className="emerald-glass rounded-3xl p-8 text-center">
              <ShoppingBag className="mx-auto h-10 w-10 text-[#C7F464]" />
              <h3 className="font-display mt-3 text-xl font-extrabold text-[#F3EFE5]">
                Your cart is tragically empty.
              </h3>
              <p className="mt-2 text-xs text-[#858B98]">
                Browse travel packages and add one before your motivation wears
                off.
              </p>
            </div>
          ) : (
            <div className="space-y-6">
              {/* Items */}
              <div className="space-y-3">
                {items.map((item) => (
                  <div
                    key={item.packageId}
                    className="editorial-glass flex items-center gap-3.5 rounded-2xl p-3.5"
                  >
                    <img
                      src={item.image}
                      alt={item.title}
                      className="h-16 w-16 shrink-0 rounded-xl object-cover"
                    />
                    <div className="min-w-0 flex-1">
                      <p className="font-mono-code text-[10px] font-bold text-[#B9A5FF] uppercase">
                        {item.destinationName} • {item.days} Days
                      </p>
                      <h4 className="truncate text-sm font-bold text-[#F3EFE5]">
                        {item.title}
                      </h4>
                      <p className="text-xs text-[#858B98]">
                        {formatInr(item.pricePerPerson)} / person
                      </p>
                      <div className="mt-2 flex items-center justify-between">
                        <div className="flex items-center gap-2">
                          <button
                            type="button"
                            onClick={() =>
                              onUpdateTravellers(item.packageId, -1)
                            }
                            aria-label="Decrease travellers"
                            className="rounded-lg bg-[#161920] p-1 text-[#FF695A] hover:bg-[#FF695A] hover:text-[#101116]"
                          >
                            <Minus className="h-3.5 w-3.5" />
                          </button>
                          <span className="font-mono-code text-xs font-bold text-[#F3EFE5]">
                            {item.travellers}
                          </span>
                          <button
                            type="button"
                            onClick={() =>
                              onUpdateTravellers(item.packageId, 1)
                            }
                            aria-label="Increase travellers"
                            className="rounded-lg bg-[#161920] p-1 text-[#C7F464] hover:bg-[#C7F464] hover:text-[#101116]"
                          >
                            <Plus className="h-3.5 w-3.5" />
                          </button>
                        </div>
                        <span className="font-mono-code text-sm font-extrabold text-[#C7F464]">
                          {formatInr(item.pricePerPerson * item.travellers)}
                        </span>
                      </div>
                    </div>
                    <button
                      type="button"
                      onClick={() => onRemoveItem(item.packageId)}
                      aria-label={`Remove ${item.title}`}
                      className="rounded-lg p-1.5 text-[#858B98] hover:text-[#FF695A]"
                    >
                      <Trash2 className="h-4 w-4" />
                    </button>
                  </div>
                ))}
              </div>

              {/* Price Summary */}
              <div className="emerald-glass rounded-2xl p-4 text-sm">
                <div className="flex justify-between text-[#F3EFE5]/80">
                  <span>Subtotal</span>
                  <span className="font-mono-code">{formatInr(subtotal)}</span>
                </div>
                <div className="mt-2 flex justify-between text-[#B9A5FF]">
                  <span>{discountLabel}</span>
                  <span className="font-mono-code">
                    - {formatInr(discount)}
                  </span>
                </div>
                <div className="mt-3 flex justify-between border-t border-[#F3EFE5]/15 pt-3 text-base font-extrabold">
                  <span className="text-[#F3EFE5]">Final Simulated Total</span>
                  <span className="font-mono-code text-[#C7F464]">
                    {formatInr(finalTotal)}
                  </span>
                </div>
              </div>

              {/* Checkout Form */}
              <form onSubmit={handleCheckout} className="space-y-3">
                <p className="font-mono-code text-xs font-bold text-[#B9A5FF] uppercase">
                  TRAVELLER CHECKOUT DETAILS
                </p>
                <input
                  type="text"
                  placeholder="Full Name"
                  value={fullName}
                  onChange={(e) => setFullName(e.target.value)}
                  className="w-full rounded-xl border border-[#F3EFE5]/15 bg-[#161920] px-4 py-3 text-sm text-[#F3EFE5] placeholder-[#858B98] outline-none focus:border-[#C7F464]"
                />
                <input
                  type="email"
                  placeholder="Email Address"
                  value={email}
                  onChange={(e) => setEmail(e.target.value)}
                  className="w-full rounded-xl border border-[#F3EFE5]/15 bg-[#161920] px-4 py-3 text-sm text-[#F3EFE5] placeholder-[#858B98] outline-none focus:border-[#C7F464]"
                />
                <div className="grid grid-cols-2 gap-3">
                  <input
                    type="tel"
                    placeholder="Phone Number"
                    value={phone}
                    onChange={(e) => setPhone(e.target.value)}
                    className="w-full rounded-xl border border-[#F3EFE5]/15 bg-[#161920] px-4 py-3 text-sm text-[#F3EFE5] placeholder-[#858B98] outline-none focus:border-[#C7F464]"
                  />
                  <input
                    type="number"
                    min={1}
                    placeholder="Travellers"
                    value={travellersInput}
                    onChange={(e) => setTravellersInput(e.target.value)}
                    className="w-full rounded-xl border border-[#F3EFE5]/15 bg-[#161920] px-4 py-3 text-sm text-[#F3EFE5] placeholder-[#858B98] outline-none focus:border-[#C7F464]"
                  />
                </div>
                <input
                  type="text"
                  placeholder="Preferred Travel Dates"
                  value={travelDates}
                  onChange={(e) => setTravelDates(e.target.value)}
                  className="w-full rounded-xl border border-[#F3EFE5]/15 bg-[#161920] px-4 py-3 text-sm text-[#F3EFE5] placeholder-[#858B98] outline-none focus:border-[#C7F464]"
                />

                <p className="text-[11px] text-[#858B98]">
                  About to spend your savings? Respect. No real payment gateway
                  is connected.
                </p>

                <button
                  type="submit"
                  className="inline-flex w-full items-center justify-center gap-2 rounded-full bg-[#C7F464] py-3.5 text-sm font-extrabold text-[#101116] shadow-lg shadow-[#C7F464]/20 transition hover:bg-[#d6f97f]"
                >
                  <CheckCircle2 className="h-4 w-4" />
                  Confirm Simulated Booking
                </button>
              </form>
            </div>
          )}
        </div>
      </div>
    </div>
  );
};
