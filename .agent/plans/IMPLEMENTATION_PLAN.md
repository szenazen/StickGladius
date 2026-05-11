# Implementation plan — Phase 1 MVP (“Duelist of Paris”)

Source: [`.agent/prd/PRD.md`](../prd/PRD.md) §14 Phase 1 — MVP (combat prototype, training system, one enemy, basic progression).

Stack baseline: Kotlin, Jetpack Compose, existing `app/` module ([`MainActivity.kt`](../../app/src/main/java/com/example/stickgladius/MainActivity.kt)).

## Goals for this phase

- Prove the **hybrid combat loop**: discrete turns + **real-time defense** during enemy combos (PRD §4.2).
- Prove **Train → Fight → Earn → spend** for one enemy (PRD §3, §14).
- Keep systems **deterministic and data-driven** where the PRD requires it (§4.2.13).

## Task order (see [`.agent/tasks.json`](../tasks.json))

| Order | id | Summary |
| :--- | :--- | :--- |
| 1 | `mvp-01` | Hub + navigation (Train / Fight) |
| 2 | `mvp-02` | Player stats + persistence |
| 3 | `mvp-03` | Combat data models + sample sequences (can parallelize with 01–02 if needed) |
| 4 | `mvp-04` | Training screen + stat gains |
| 5 | `mvp-05` | Pure combat engine + tests |
| 6 | `mvp-06` | Combat Compose UI + dodge/parry windows |
| 7 | `mvp-07` | One enemy, rewards, basic spend loop |

Dependency rule: pick the next `todo` with all dependencies `done`; one **`coder`** task per invocation per [DEC-001](../logs/DECISIONS.md).

## Architecture checkpoint (before `mvp-05` / `mvp-06`)

Hybrid timing spans **domain clock** vs **frame/touch**. Before implementing `mvp-05` and especially `mvp-06`, optionally run **`/architect`** (or **`/architect-deep`** only if debates persist) on:

- Where hit windows are scheduled (engine monotonic clock vs UI coroutine/frame sync).
- How defense events cross the boundary (callbacks, channels, immutable snapshots).
- Test strategy for deterministic golden-path tests vs UI timing fuzz.

This satisfies the workflow “architect when architecture or failure modes shift.” No separate DEC required unless decisions stabilize.

## Out of scope (later PRD phases)

- Multiple enemies, armory depth, bosses, multiplayer, monetization UX, cloud save — see PRD §14 later phases.

## Validation habit

After each task: `./gradlew assembleDebug`; use `./gradlew test` when JVM logic is added.
