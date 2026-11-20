# MEI de Bolso

**MEI de Bolso** is a Jetpack Compose Android demo for solo service providers (MEI). One install switches between **Prestador** and **Cliente**, backed by an offline mock API (`Mock*Api`, seed data, `DemoNetworkSimulator`). No cloud account is required.

Application ID: `com.meidebolso`

> **Phase 1:** end-to-end offline demo loop.  
> **Phase 1.5 (through PR #50):** DAS estimate, filters/search, revenue summary, SENT quotes, discounts, CI, a11y polish.  
> **Phase 1.6 (through PR #80):** quote notes, average ticket, client search, DAS net breakdown, seed extras, status counts, CI lint.  
> **Phase 1.7 (through PR #107):** instrumented Compose smokes, CI assemble/emulator/artifacts, Money.times, finance helpers, seed extras.  
> **Phase 2 (later):** swap mock repositories for a real API without rewriting the UI loop.

---

## What the app does

| Role | Available now |
|------|---------------|
| **Prestador** | Clients (open-quotes filter + name search), services (name search + unit filter), quotes (notes, status filter/counts, mark SENT, summary text), create quote / 10% off, receipts, paid revenue + average ticket, DAS estimate + net |
| **Cliente** | Persona **Ana Paula**: received quotes (status filter, approve/reject/pay), comprovantes + receipt summary text |
| **Demo controls** | Reset seeds, force network failure, toggle high latency |

Money is stored in **minor units (BRL cents)** end-to-end (`Money` with `formatBrl`, arithmetic, `fromReais`, `isZero`). The last selected demo profile is persisted with **DataStore**.

---

## Screenshots

Captured on a Pixel 9 Pro XL emulator (`docs/screenshots/`). All images render at the same width in three columns.

| Profile selection | Prestador · clients | Prestador · services |
|:---:|:---:|:---:|
| <img src="docs/screenshots/01-profile-selection.png" width="280" alt="Profile selection"/> | <img src="docs/screenshots/02-provider-clients.png" width="280" alt="Prestador clients"/> | <img src="docs/screenshots/03-provider-services.png" width="280" alt="Prestador services"/> |

| Prestador · quotes | Prestador · receipts | Prestador · revenue + DAS |
|:---:|:---:|:---:|
| <img src="docs/screenshots/04-provider-quotes.png" width="280" alt="Prestador quotes"/> | <img src="docs/screenshots/05-provider-receipts.png" width="280" alt="Prestador receipts"/> | <img src="docs/screenshots/06-provider-revenue-das.png" width="280" alt="Prestador revenue and DAS"/> |

| Cliente · quotes | Cliente · after pay | Demo controls |
|:---:|:---:|:---:|
| <img src="docs/screenshots/07-client-quotes.png" width="280" alt="Cliente quotes"/> | <img src="docs/screenshots/08-client-receipts.png" width="280" alt="Cliente after payment"/> | <img src="docs/screenshots/09-demo-controls.png" width="280" alt="Demo controls"/> |

With a device or emulator connected (API 34+):

```bash
./scripts/capture-demo-screenshots.sh
```

Optional: set `ANDROID_SERIAL` when more than one adb device is attached.

| File | Screen |
|------|--------|
| `docs/screenshots/01-profile-selection.png` | Demo profile selection |
| `docs/screenshots/02-provider-clients.png` | Prestador · clients |
| `docs/screenshots/03-provider-services.png` | Prestador · services |
| `docs/screenshots/04-provider-quotes.png` | Prestador · quotes |
| `docs/screenshots/05-provider-receipts.png` | Prestador · receipts |
| `docs/screenshots/06-provider-revenue-das.png` | Prestador · revenue + DAS |
| `docs/screenshots/07-client-quotes.png` | Cliente · received quotes |
| `docs/screenshots/08-client-receipts.png` | Cliente · after approve/pay |
| `docs/screenshots/09-demo-controls.png` | Demo controls / profile switch |

---

## Architecture

```text
app/
  feature/          # UI + ViewModels (provider, client, profile selection)
  core/
    demo/           # Demo profile session + network simulator + reset
    client/         # Client mock catalog
    service/        # Service mock catalog
    quote/          # Quote mock catalog + create/update + summary text
    receipt/        # Receipt mock catalog + fictional payment
    das/            # Simplified DAS estimator (demo rate)
    money/          # Money minor units helpers
    di/             # Hilt modules
    navigation/     # Typed Compose Navigation routes
    ui/             # Shared demo hub scaffold
```

### Design choices

- **UDF ViewModels** – UI state via `StateFlow`; screens collect with lifecycle awareness.
- **Domain / data split** – repositories hide mock APIs; seeds live in `*Seed` objects.
- **Hilt + KSP** – constructor injection for ViewModels and singletons.
- **Typed navigation** – `@Serializable` routes with Compose Navigation.
- **Demo reset** – `DemoSessionRepository.resetDemo()` restores quote/receipt seeds and default network flags.

---

## Tech stack

| Area | Choice |
|------|--------|
| Language | Kotlin 2.2.x |
| UI | Jetpack Compose + Material 3 |
| Build | Android Gradle Plugin 9.5.x |
| DI | Hilt |
| Navigation | Navigation Compose (typed routes) |
| Persistence | DataStore Preferences (demo session) |
| Async | Kotlin Coroutines + Flow |
| Tests | JUnit 4, Truth, kotlinx-coroutines-test |
| CI | GitHub Actions (`android.yml` → assemble + lint + unit tests + API 34 instrumented) |

`minSdk` 34 · `targetSdk` / `compileSdk` 37 · `applicationId` `com.meidebolso`

---

## Getting started

### Requirements

- JDK 11+
- Android Studio (recent stable) or command-line SDK
- Emulator or device running API 34+

### Run

```bash
./gradlew :app:installDebug
```

### Unit tests

```bash
./gradlew :app:testDebugUnitTest
```

### Instrumented tests

```bash
./gradlew :app:connectedDebugAndroidTest
```

Requires a device/emulator (API 34+). CI runs the same task on an API 34 emulator.

### Suggested demo path

1. Open the app → choose **Prestador**.
2. Filter clients with open quotes; search/filter services; review revenue + DAS.
3. Create orçamento (full price or 10% off); mark as **enviado**.
4. Switch profile → **Cliente** (Ana Paula) → approve → **Pagar (demo)** → see comprovante.
5. Switch back to Prestador and confirm recibo / receita / DAS.
6. Profile selection → **Reiniciar demonstração** to restore seeds.

---

## Tests

Coverage highlights on `main` (through PR #107):

- Demo session persistence + reset + network toggles + latency label helper
- Client catalog + open-quotes filter + name search + empty filter state + expanded seed
- Service catalog, name search, unit filter + emergency seed
- Quotes: list, create, discount, SENT, notes, status filter/counts, open-amount/paid/rejected helpers, expanded seed
- Receipts + fictional payment + Cliente comprovantes + receipt summary text
- Paid revenue + average ticket + DAS estimator/breakdown/net revenue helpers
- Money formatting / arithmetic / `isZero` / `percentOf` / `coerceAtLeastZero` / `times`
- Instrumented Compose smokes: package, profile selection, Prestador hub, Cliente hub

---

## Status board

After every merged PR, update this README and the Cursor status canvas
(`mei-de-bolso-status.canvas.tsx`) so the demo loop, persistence, and
quality sections match what landed on `main`.

---

## Roadmap

### Phase 1 — offline demo (done through PR #19)

- [x] Hilt application + typed navigation
- [x] Prestador / Cliente profile selection with DataStore restore
- [x] Clients + services mock catalog (BRL minor units)
- [x] Open-quotes client filter
- [x] Quote → create from service → approve/reject
- [x] Receipt + fictional payment
- [x] Demo reset + network controls

### Phase 1.5 — polish (done through PR #50)

- [x] DAS estimate from paid receipts
- [x] Quote status filter + SENT + summary text
- [x] Service search + unit filter
- [x] Paid revenue summary + discount create
- [x] Cliente comprovantes
- [x] GitHub Actions unit-test CI
- [x] Accessibility content descriptions

### Phase 1.6 — metrics & polish (done through PR #80)

- [x] Quote notes + receipt summary text
- [x] Average ticket + DAS net breakdown
- [x] Client name search + expanded seeds
- [x] Quote status counts on Prestador hub
- [x] CI lintDebug + continued unit coverage

### Phase 1.7 — quality & CI (done through PR #107)

- [x] Instrumented Compose smokes (profile / Prestador / Cliente)
- [x] CI assembleDebug + lint/unit artifacts + API 34 emulator job
- [x] Finance helpers (NetRevenue, OpenAmountTotal, Paid/Rejected counts, Money.times)
- [x] Client search empty state + Diego emergency quote seed

### Phase 2 — real API

- Flip mock data sources for HTTP-backed repositories
- Keep Compose screens and ViewModels; introduce DTOs + auth

---

## License

Private project unless otherwise stated by the repository owner.
