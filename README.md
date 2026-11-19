# MEI de Bolso

**MEI de Bolso** is a Jetpack Compose Android demo for solo service providers (MEI). One install switches between **Prestador** and **Cliente**, backed by an offline mock API (`Mock*Api`, seed data, `DemoNetworkSimulator`). No cloud account is required.

Application ID: `com.meidebolso`

> **Phase 1:** end-to-end offline demo loop.  
> **Phase 1.5 (through PR #50):** DAS estimate, filters/search, revenue summary, SENT quotes, discounts, CI, a11y polish.  
> **Phase 2 (later):** swap mock repositories for a real API without rewriting the UI loop.

---

## What the app does

| Role | Available now |
|------|---------------|
| **Prestador** | Clients (open-quotes filter), services (name search + unit filter), quotes (status filter, mark SENT, summary text), create quote / 10% off, receipts, paid revenue, DAS estimate |
| **Cliente** | Persona **Ana Paula**: received quotes (approve/reject/pay), comprovantes de pagamento |
| **Demo controls** | Reset seeds, force network failure, toggle high latency |

Money is stored in **minor units (BRL cents)** end-to-end (`Money` with `formatBrl`, arithmetic, `fromReais`, `isZero`). The last selected demo profile is persisted with **DataStore**.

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
| CI | GitHub Actions (`android.yml` → `testDebugUnitTest`) |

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

### Suggested demo path

1. Open the app → choose **Prestador**.
2. Filter clients with open quotes; search/filter services; review revenue + DAS.
3. Create orçamento (full price or 10% off); mark as **enviado**.
4. Switch profile → **Cliente** (Ana Paula) → approve → **Pagar (demo)** → see comprovante.
5. Switch back to Prestador and confirm recibo / receita / DAS.
6. Profile selection → **Reiniciar demonstração** to restore seeds.

---

## Tests

Coverage highlights on `main` (through PR #49):

- Demo session persistence + reset + network toggles
- Client catalog + open-quotes filter
- Service catalog, name search, unit filter
- Quotes: list, create, discount, SENT, status filter, summary text
- Receipts + fictional payment + Cliente comprovantes
- Paid revenue + DAS estimator (including zero revenue)
- Money formatting / arithmetic / `isZero`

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

### Phase 2 — real API

- Flip mock data sources for HTTP-backed repositories
- Keep Compose screens and ViewModels; introduce DTOs + auth

---

## License

Private project unless otherwise stated by the repository owner.
