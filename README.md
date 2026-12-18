# TRIP TORTURE

> *Your dream vacation. Our unnecessary attitude.*

Built for the **"Beauty and the Bug"** college website-building competition (**Ragebait UI** category).  
**TRIP TORTURE** looks and operates like a sleek, dark-themed travel-tech startup—while sarcastically roasting your indecisiveness, budget delusions, and procrastination in English + Marathi-English (Roman script) at every click.

---

## Project Structure

```text
├── index.html                  # Root HTML5 shell + Google Fonts (Syne, Plus Jakarta Sans, JetBrains Mono)
├── package.json                # React 19, TypeScript, Vite, Tailwind CSS v4, Lucide React
├── tsconfig.json               # Strict TypeScript config
├── vite.config.ts              # Vite + React + Tailwind v4 configuration
├── vercel.json                 # Vercel SPA rewrite rules
├── public/
│   └── images/                 # Bundled high-resolution dark-twilight travel photography
└── src/
    ├── index.css               # Tailwind v4, CSS color variables (--tt-obsidian, --tt-emerald, --tt-lime, --tt-coral, --tt-lavender), glassmorphism & animations
    ├── main.tsx                # React entry point
    ├── App.tsx                 # Main application state, routing, and localStorage sync
    ├── types/
    │   └── travel.ts           # TypeScript interfaces for destinations, packages, cart, itinerary, bookings
    ├── data/
    │   └── travelData.ts       # 8 destinations, 7 packages, Marathi-English roasts, budget calculator
    ├── hooks/
    │   └── useLocalStorage.ts  # Persistent client-side state hook
    └── components/
        ├── Navbar.tsx          # Responsive sticky glass navbar with live Wishlist/Cart/Bookings counters
        ├── HeroSection.tsx     # Hero banner, destination search, Explore Now, and Surprise Me
        ├── DestinationExplorer.tsx # 8 destinations, category filters, search, sorting, wishlist toggles
        ├── PackagesSection.tsx # 7 travel packages with Budget/Premium/Adventure/Romantic/Family filters
        ├── TripPlanner.tsx     # Interactive planner, date/budget validation, Budget Reality Check, Exit Intention dialog
        ├── ItinerarySection.tsx # Live itinerary manager with edit modal and auto-updating totals
        ├── WishlistSection.tsx # Persistent wishlist with sarcastic empty state
        ├── CartDrawer.tsx      # Slide-over cart, traveller steppers, sarcastic discounts, simulated checkout
        ├── BookingsSection.tsx # Booking history, details modal, and cancellation confirmation
        └── ModalsAndOverlays.tsx # Destination/Package/Surprise/Confirmation modals, DramaticLoader, ToastContainer, Footer
```

---

## Run Locally

1. **Install dependencies:**
   ```bash
   npm install
   ```
2. **Start the development server:**
   ```bash
   npm run dev
   ```
3. **Open in browser:**  
   Visit the local URL printed by Vite (typically `http://localhost:5173`).

4. **Type-check and create production build:**
   ```bash
   npm run build
   ```

---

## Key Functionality Implemented

- **Hero & Surprise Me:** Live destination search, smooth scrolling, and a dramatic *"Surprise Me"* wheel with loading overlay and random destination reveal.
- **Destination Explorer:** 8 destinations (`Goa`, `Manali`, `Jaipur`, `Kerala`, `Kashmir`, `Bali`, `Dubai`, `Paris`), category filters (`All`, `Mountains`, `Beaches`, `Adventure`, `International`, `Heritage`), sorting (`Popularity`, `Price: Low to High`, `Price: High to Low`, `Rating`), and detail modals.
- **Travel Packages:** 7 categorized packages (`Budget`, `Premium`, `Adventure`, `Romantic`, `Family`) with full detail modals and `Book Now` cart integration.
- **Interactive Trip Planner & Budget Reality Check:** Date validation (`return > departure`), traveller stepper, accommodation tiers, itemized accommodation/travel/activity cost breakdown, witty Budget Reality Check verdicts, and an Exit Intention confirmation dialog.
- **Itinerary, Wishlist, Cart & Simulated Bookings:** Full CRUD persisted in `localStorage`, traveller quantity adjustments, sarcastic discounts (`Emotional Support Discount 5%` / `Group Chaos Discount 10%`), validated simulated checkout, unique booking reference generation (`TT-2026-XXXX`), and booking cancellation.

---

## Known Limitations

- **Simulated Prototype Only:** No real payment gateway, airline/hotel API, or backend database is connected. No actual travel reservations or financial charges are made.
- **Client-Side Persistence:** Wishlist, Itinerary, Cart, and Bookings are stored in the browser's `localStorage` and are local to the device/browser profile.

---

## Push to GitHub & Deploy (Vercel / Netlify)

### Push to GitHub
```bash
git init
git add .
git commit -m "Build TRIP TORTURE ragebait travel booking website"
git branch -M main
git remote add origin https://github.com/<your-username>/trip-torture.git
git push -u origin main
```

### Deploy to Vercel
1. Go to [vercel.com](https://vercel.com) and click **Add New Project**.
2. Import your `trip-torture` GitHub repository.
3. Keep the detected **Vite** preset (`Build Command: npm run build`, `Output Directory: dist`).
4. Click **Deploy**.

### Deploy to Netlify
1. Go to [app.netlify.com](https://app.netlify.com) and choose **Import from Git**.
2. Select your repository, set **Build command** to `npm run build` and **Publish directory** to `dist`.
3. Click **Deploy site**.
