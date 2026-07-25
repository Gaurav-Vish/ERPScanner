# ERP Scanner — Minimal Demo

A one-day scoped demo of the Android companion app described in the JD:
scan a barcode → look up the item → show its detail.

## What's real vs. stubbed

**Real, working, on-device:**
- Jetpack Compose UI
- CameraX live camera preview
- ML Kit barcode scanning (free, on-device, no API key/billing)
- MVVM architecture with a `CoreRepository` interface

**Stubbed for the demo, with a clear seam to swap in later:**
- `HardcodedCoreRepository` returns 3 fake records instead of calling the
  real ERP API. Swapping to a real Retrofit-backed `RemoteCoreRepository`
  is a one-line change in `MainActivity.kt` — see the commented sketch
  at the bottom of `CoreRepository.kt`.
- Entra ID auth is not wired in. MSAL setup (tenant app registration,
  redirect URIs) is the next real step, not built for this demo.

## Test values

Since there's no physical barcode to scan yet, print or display these
strings as barcodes (e.g. paste each into a free online barcode generator
like `barcode.tec-it.com`, screen or print, and scan with the app):

| Serial      | Result                                   |
|-------------|-------------------------------------------|
| BC-10234    | Battery Core, Warehouse A / Bin 14, In Stock |
| PLT-88291   | Pallet, Warehouse B / Dock 3, Pending Receiving |
| BC-55501    | Battery Core, Warehouse A / Bin 02, Reserved for Transfer |
| anything else | "No record found" screen |

## Running it

1. Open this folder in Android Studio (Koala or newer).
2. Let Gradle sync (all dependencies are free, no billing tied to any of them).
3. Run on a physical device or emulator with a camera.
   - Emulators: use "Virtual scene" camera or a webcam-backed emulator so
     ML Kit has something to actually scan.
4. Grant camera permission when prompted.
5. Point at a generated barcode from the table above.

## Roadmap (what I'd say in the interview)

1. Add `RemoteCoreRepository` backed by Retrofit, calling the real
   `GET /cores/{serial}` endpoint exposed by the ERP system.
2. Add MSAL for Android, register the app in the Entra ID tenant, acquire
   a token, attach it via an OkHttp interceptor to every Retrofit call.
3. Add the transfer-creation and receiving-event workflows using the
   same repository-interface pattern.
4. Swap ML Kit's camera-based scanner for the Zebra/Honeywell SDK
   (DataWedge) once testing against real rugged hardware.
