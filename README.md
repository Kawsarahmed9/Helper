# Delivery Profit Checker — Gross + Net Edition

Personal Android-friendly PWA for motorcycle/scooter delivery work across multiple platforms.

## Features
- Shows gross payment and gross earnings per hour.
- Estimates fuel, maintenance/wear and other costs.
- Shows estimated net earnings and net earnings per hour.
- ACCEPT / BORDERLINE / REJECT based on your configurable net hourly target.
- Includes repositioning kilometres and extra waiting time.
- Saves offer history locally, summarizes gross/net performance, and exports CSV.
- Can cache app files for offline use after first load.

## Android installation
PWA installation and offline caching require HTTPS hosting:
1. Upload `index.html`, `manifest.webmanifest`, `sw.js`, and `icon.svg` to an HTTPS static host (GitHub Pages is one option).
2. Open the hosted URL in Chrome on Android.
3. Use Chrome menu → Install app / Add to Home screen.
4. Open the installed app once while online.

You can also open `index.html` directly for basic testing, but PWA installation/offline caching may not work from a local file.

## Formula
Gross = platform payment.
Scooter cost/km = (fuel L/100 km ÷ 100 × fuel price/L) + maintenance/wear per km.
Estimated expenses = total km × scooter cost/km + other costs.
Net = gross − estimated expenses.
Gross €/hour = gross ÷ total job hours.
Net €/hour = net ÷ total job hours.

## Limitations
Does not connect to Uber Eats, Glovo, Deliveroo, live maps, traffic, restaurant queues or demand. Destination quality is a manual input, not a live forecast. Your records stay in this browser's local storage; export CSV backups. Estimates do not include taxes or fixed costs unless you add them.
