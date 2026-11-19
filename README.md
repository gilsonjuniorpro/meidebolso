# MEI de Bolso

**MEI de Bolso** is a Jetpack Compose Android demo for solo service providers (MEI). One install switches between **Prestador** and **Cliente**, backed by an offline mock API (`Mock*Api`, seed data, `DemoNetworkSimulator`). No cloud account is required.

Application ID: `com.meidebolso`

> **Phase 1 (today):** end-to-end offline demo loop — profiles, clients, services, quotes, receipts, reset/network controls.  
> **Phase 2 (later):** swap mock repositories for a real API without rewriting the UI loop.

---

## What the app does

| Role | Available now |
|------|---------------|
| **Prestador** | Client list (filter open quotes), service catalog with BRL minor units, quote list, create quote from a service, receipt list |
| **Cliente** | Persona **Ana Paula** sees received quotes; approve / reject; fictional pay on approved quotes (creates receipt in centavos) |
| **Demo controls** | Profile selection: reset demo seeds, force network failure, toggle high latency |

Money is stored in **minor units (BRL cents)** end-to-end (`Money`). The last selected demo profile is persisted with **DataStore**.

---

## Architecture

```text
app/
  feature/          # UI + ViewModels (provider, client, profile selection)
  core/
    demo/           # Demo profile session + network simulator + reset
    client/         # Client mock catalog
    service/        # Service mock catalog
    quote/          # Quote mock catalog + create/update
    receipt/        # Receipt mock catalog + fictional payment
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
2. Filter clients with open quotes; browse services and orçamentos.
3. Tap **Criar orçamento** on a service (uses the first demo client).
4. Switch profile → **Cliente** (Ana Paula) → approve a quote → **Pagar (demo)**.
5. Switch back to Prestador and confirm the new recibo.
6. Return to profile selection → **Reiniciar demonstração** to restore seeds.

---

## Tests

Coverage highlights on `main`:

- Demo session persistence + reset
- Client catalog, open-quotes filter
- Service catalog + `Money` formatting
- Quote list, create-from-service, client filter, approve/reject
- Receipt list + fictional payment (centavos)
- Profile selection network toggles (force failure / latency)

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
- [ ] DAS estimate (optional polish)

### Phase 2 — real API

- Flip mock data sources for HTTP-backed repositories
- Keep Compose screens and ViewModels; introduce DTOs + auth

---

## License

Private project unless otherwise stated by the repository owner.
