# Agent Work Log

This file is curated memory for future agent sessions.

Do not paste raw conversation transcripts.
Do not include secrets, tokens, credentials, private keys, or sensitive personal data.
Keep entries concise and factual.

## Format

Each entry should use:

### YYYY-MM-DD — Short title

**Context**
What was being worked on.

**Decision / Change**
What changed or what was decided.

**Reason**
Why this was done.

**Files touched**
- path/to/file

**Validation**
- Command run:
- Result:

**Follow-ups**
- [ ] Next action if needed

### 2026-05-11 — Cursor agents aligned with OpenCode workflow

**Context**

Cursor slash commands existed under `.cursor/commands`; OpenCode remained configured via `opencode.json` with local Ollama models.

**Decision / Change**

Added `.cursor/agents/*.md` with prompts mirrored from `opencode.json`, subscription-oriented `model` defaults (`gpt-5.5-medium`, `gpt-5.3-codex`, `composer-2-fast`, Claude thinkers), plus `readonly` where OpenCode forbade edits (`architect`, `reviewer`, `security`). Documented dual-tool workflow and tuning in `AGENTS.md`. Introduced slash command `.cursor/commands/architect-deep.md` for `architect_deep`. Wired `/start-work` to mention optional `architect_deep`.

**Reason**

Reuse the same `.agent/` state while using Cursor IDE commands/subagents with paid-tier models instead of copying Ollama IDs.

**Files touched**

- `.cursor/agents/` (new)
- `.cursor/commands/architect-deep.md` (new)
- `.cursor/commands/start-work.md`
- `AGENTS.md`
- `.agent/logs/LOG.md`

**Validation**

- Documentation and file layout only.

**Follow-ups**

- [ ] Team members tune `model:` in `.cursor/agents/*.md` to match availability and billing (including Max Mode for models that require it).

### 2026-05-11 — Split AGENTS workflow vs playbook

**Context**

Workflow and dense norms lived only in root `AGENTS.md`.

**Decision / Change**

Added [`../guidelines/RULES.md`](../guidelines/RULES.md) for product, architecture, coding, review, and memory etiquette. Shortened [`../../AGENTS.md`](../../AGENTS.md) to workflow index. OpenCode [`../../opencode.json`](../../opencode.json) `instructions` now includes both files. Cursor: always-apply [`../../.cursor/rules/agent-workflow.mdc`](../../.cursor/rules/agent-workflow.mdc) and slash commands updated to read the playbook where appropriate.

**Reason**

Reduce token load in the workflow index while keeping one canonical norms doc for Cursor and OpenCode.

**Files touched**

- `.agent/guidelines/RULES.md` (new)
- `AGENTS.md`
- `opencode.json`
- `.cursor/rules/agent-workflow.mdc` (new)
- `.cursor/commands/*` (read lists)
- `.cursor/agents/orchestrator.md`
- `.agent/logs/LOG.md`

**Validation**

- JSON valid in `opencode.json`.
- Relative links spot-checked from repo root.

**Follow-ups**

- [ ] If an OpenCode version ignores extra `instructions` entries, concatenate playbook into instructions as fallback.

### 2026-05-11 — Disambiguate opencode `instructions` in docs

**Context**

Models sometimes answered “two paths from `instructions`” with the Cursor vs OpenCode table instead of the `instructions` array in `opencode.json`.

**Decision / Change**

Documented in [`AGENTS.md`](../../AGENTS.md) and [`.agent/guidelines/RULES.md`](../guidelines/RULES.md) that `instructions` lists only `AGENTS.md` and `.agent/guidelines/RULES.md`, distinct from the dual-tool table.

**Reason**

Reduce confusion when verifying OpenCode config or answering questions about merged context.

**Files touched**

- `AGENTS.md`
- `.agent/guidelines/RULES.md`
- `.agent/logs/LOG.md`

**Validation**

- N/A (documentation).

**Follow-ups**

- [ ] Re-run OpenCode verification prompt that quotes the `instructions` array verbatim.

### 2026-05-11 — Phase 1 MVP task breakdown from PRD

**Context**

Kickoff toward “Duelist of Paris”: PRD is source of truth; task queue was empty.

**Decision / Change**

Planner pass added seven `mvp-01`…`mvp-07` tasks in [`.agent/tasks.json`](../tasks.json) scoped to PRD Phase 1 (hub, stats/persistence, combat data, training, combat engine, combat UI/defense timing, single-enemy rewards). Added [`.agent/plans/IMPLEMENTATION_PLAN.md`](../plans/IMPLEMENTATION_PLAN.md) with execution order and an architecture checkpoint note before combat engine/UI timing work.

**Reason**

Executable queue for **`coder`** one-task-at-a-time delivery against MVP scope.

**Files touched**

- `.agent/tasks.json`
- `.agent/plans/IMPLEMENTATION_PLAN.md`
- `.agent/logs/LOG.md`

**Validation**

- `python3 -m json.tool .agent/tasks.json`

**Follow-ups**

- [ ] Run `/architect` before `mvp-05`/`mvp-06` if timing boundaries need sign-off.
- [ ] Start with `mvp-01` via `/next-task` or `/implement`.

### 2026-05-11 — Coder: mvp-01 hub navigation

**Context**

`/next-task` — first runnable MVP slice.

**Decision / Change**

Implemented Compose Navigation hub (`Train` / `Fight`), stub destinations with TopAppBar back, `MainActivity` hosts `AppNav`. Added `navigation-compose` + `material-icons-extended` in `app/build.gradle.kts`.

**Reason**

Meet PRD Phase 1 hub entry requirement before stats/combat work.

**Files touched**

- `app/build.gradle.kts`
- `app/src/main/java/com/example/stickgladius/MainActivity.kt`
- `app/src/main/java/com/example/stickgladius/ui/navigation/AppNav.kt`
- `app/src/main/java/com/example/stickgladius/ui/screens/HubScreen.kt`
- `app/src/main/java/com/example/stickgladius/ui/screens/TrainingPlaceholderScreen.kt`
- `app/src/main/java/com/example/stickgladius/ui/screens/FightPlaceholderScreen.kt`
- `.agent/tasks.json` (`mvp-01` → `review`)

**Validation**

- `./gradlew assembleDebug` — not run (no JDK in agent environment); run locally / Android Studio.

**Follow-ups**

- [ ] Human confirm build + back navigation on device/emulator.
- [ ] `/next-task` → `mvp-02` or `mvp-03` per priority (both unblock different chains).

### 2026-05-11 — Product: combat visual direction

**Context**

Team clarified target ship look: modern turn-based RPG readability, FFBE-like battle framing, pixel-art fighters (not hub-only stubs).

**Decision / Change**

Updated [`.agent/prd/PRD.md`](../prd/PRD.md) §2.3 aesthetic identity; added [DEC-003](../logs/DECISIONS.md) (FFBE-style presentation + pixel sprites; stickman superseded for combat depiction).

**Reason**

Align PRD/decisions with implementation roadmap so combat UI (`mvp-06`) and assets converge on agreed references.

**Files touched**

- `.agent/prd/PRD.md`
- `.agent/logs/DECISIONS.md`
- `.agent/logs/LOG.md`

**Validation**

- N/A (documentation).

**Follow-ups**

- [ ] Optionally extend `.agent/tasks.json` / planner pass with explicit sprite/atlas or battlefield-layout task when approaching `mvp-06`.

### 2026-05-11 — Coder: mvp-02 player profile persistence

**Context**

`/next-task` after `mvp-01` complete.

**Decision / Change**

Introduced domain `PlayerStats` / `PlayerProfile`, DataStore-backed `PlayerProfileRepository`, `LocalPlayerProfileRepository` CompositionLocal from `MainActivity`, hub banner for STR/DEF/SPD/ACC/DOD + gold/fame. JVM unit test maps empty prefs to defaults.

**Reason**

Persist progression for training/combat milestones (mvp-04 onward).

**Files touched**

- `app/build.gradle.kts`
- `app/src/main/java/com/example/stickgladius/domain/PlayerStats.kt`
- `app/src/main/java/com/example/stickgladius/data/PlayerProfileRepository.kt`
- `app/src/main/java/com/example/stickgladius/ui/LocalPlayerProfileRepository.kt`
- `app/src/main/java/com/example/stickgladius/ui/screens/HubScreen.kt`
- `app/src/main/java/com/example/stickgladius/MainActivity.kt`
- `app/src/test/java/com/example/stickgladius/data/PreferencesMappingTest.kt`
- `.agent/tasks.json` (`mvp-02` → `review`)

**Validation**

- `./gradlew test assembleDebug` locally (recommended); agent sandbox lacks JDK here.

**Follow-ups**

- [ ] Human verify stats persist across app restart.

### 2026-05-11 — Git workflow per task branch (DEC-004)

**Context**

Agents should commit/push atomically per task branch; **`review`** = merge-ready **`main`** integration.

**Decision / Change**

Documented in **`AGENTS.md`**, RULES (**§Version control**), **DEC-004**, **`.cursor/rules/agent-workflow.mdc`**, **coder / next-task / implement** prompts, reviewer commands, **`.cursor/agents/coder.md`**. OpenCode **coder**: allowed **`git` branch/checkout/add/commit/push`** in **`opencode.json`** (prompt updated).

**Reason**

Deterministic linkage between **`tasks.json`**, git history, and PR/merge hygiene.

**Files touched**

- `AGENTS.md`
- `.agent/guidelines/RULES.md`
- `.agent/logs/DECISIONS.md`
- `.cursor/rules/agent-workflow.mdc`
- `.cursor/agents/coder.md`
- `.cursor/commands/next-task.md`
- `.cursor/commands/implement.md`
- `.cursor/commands/review.md`
- `.cursor/commands/review-task.md`
- `opencode.json`
- `.agent/logs/LOG.md`

**Validation**

- N/A (workflow docs).

**Follow-ups**

- [ ] Ensure CI runs on **`task/**`** branches once added.

### 2026-05-11 — Coder: mvp-03 combat data models

**Context**

`/next-task` — combat prelude before engine/UI (`mvp-05`/`mvp-06`).

**Decision / Change**

Added **`Hit`**, **`AttackSequence`**, **`HitPresentationType`**, deterministic **`hitsInResolveOrder()`**, **`SampleSequences`** (player 2-hit + enemy 3-hit), **`CombatModelsTest`** JVM coverage.

**Reason**

PRD §4.2.13 data-driven modular combat baseline without Android coupling.

**Files touched**

- `app/src/main/java/com/example/stickgladius/combat/CombatModels.kt`
- `app/src/main/java/com/example/stickgladius/combat/SampleSequences.kt`
- `app/src/test/java/com/example/stickgladius/combat/CombatModelsTest.kt`
- `.agent/tasks.json` (`mvp-03` → `review`)

**Validation**

- `./gradlew test` locally recommended (sandbox lacked JDK).

**Follow-ups**

- [ ] Merge **`mvp-02`** to unblock **`mvp-04`** dependency if planner relies on **`done`** only for **`mvp-02`** (currently **`review`**).