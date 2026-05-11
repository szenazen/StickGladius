# Project agent workflow

This file is the **workflow index**. Detailed PRD, architecture, coding, and review norms live in [`.agent/guidelines/RULES.md`](./.agent/guidelines/RULES.md) (loaded by OpenCode `instructions` with this file; Cursor should read it for substantive work).

## Two ways to run the same process

| Tool | Entry | Models |
| :--- | :--- | :--- |
| **Cursor** | Slash commands in [`.cursor/commands/`](./.cursor/commands) → specialists in [`.cursor/agents/`](./.cursor/agents) | Tune each agent YAML `model:` ([subagents docs](https://cursor.com/docs/subagents.md)). |
| **OpenCode** | [`opencode.json`](./opencode.json) agents + merged `instructions` | Local **`ollama/...`** in config. |

**OpenCode `instructions` vs this table:** The table above compares **how you run** the workflow (Cursor IDE vs OpenCode). It is **not** the contents of the `instructions` array in `opencode.json`. That array lists only the **markdown files** merged into every OpenCode agent’s context: `AGENTS.md` and `.agent/guidelines/RULES.md`. It does **not** include `.cursor/...` paths or re-list “Cursor vs OpenCode.”

**Shared state** (canonical for both):

- `.agent/tasks.json` — queue and statuses
- `.agent/logs/LOG.md` — chronological memory
- `.agent/logs/DECISIONS.md` — stable decisions
- `.agent/prd/PRD.md` — product requirements
- `.agent/plans/` — plans
- `.agent/adr/` — ADRs

**Cursor:** type **`/`** in Agent chat → pick a command ([commands format](https://cursor.com/docs/reference/plugins.md#commands-format)). Heavier work: **`/start-work`** (orchestrator). **Further norms:** [.agent/guidelines/RULES.md](./.agent/guidelines/RULES.md).

## Roles

- `orchestrator` — routes phases; delegates to specialists
- `product_manager` — PRDs
- `planner` — tasks into `.agent/tasks.json`
- `architect` / `architect_deep` — design review / deep challenge pass
- `coder` — one task per run
- `reviewer` / `security` — diff review
- `docs` — docs and curated logs

## Default sequence

1. Product Manager updates `.agent/prd/PRD.md`.
2. Planner updates `.agent/tasks.json`.
3. Architect if architecture, APIs, data model, auth, infra, or deployment shifts.
4. Coder implements **one** task.
5. Reviewer reviews the diff.
6. Security when the diff is risk-sensitive (auth, data, shells, deps, secrets, …).
7. Docs updates README/ADRs and memory logs.

## One-task rule (coder)

- Implement **exactly one** selected task per invocation; do **not** start the next task automatically.
- Report: task id, files changed, validation run, result, recommended status `review` | `blocked` | `done`.

## Task states

`.agent/tasks.json` is the source of truth. Statuses: `todo`, `in_progress`, `blocked`, `review`, `done`.

**Before coding:** Read `tasks.json`. Pick highest-priority `todo` with dependencies `done`. Set `in_progress` when editing. **After:** Add a short `result`; set `review` unless validation failed → then `blocked` with reason.

## Git branches and merges (coder)

- **One task → one branch** off **`main`** (or the repo’s agreed default integration branch): e.g. `task/mvp-02-player-profile`. Create/checkout that branch **before** code changes for the task.
- **Atomic handoff:** when work is ready for human review, make a **focused commit** (prefer one coherent commit; a short numbered series is OK if each is purposeful), **push** to **`origin`**, and set the task status to **`review`** in `tasks.json`. Put the **task `id`** in the commit subject or body (e.g. `mvp-02: persist player profile`).
- **`review` means merge-ready** for that branch — CI/commands green, acceptance criteria addressed. After a human **merges to `main`**, flip the task to **`done`**.
- **No scope mixing:** avoid unrelated fixes on the same task branch unless the human explicitly folds them in.
- **Direct pushes to `main`** only for agreed hotfixes/doc-only edits; default feature flow is branch → PR/merge → `done`.

(OpenCode inherits this via merged instructions; Cursor also has [`.cursor/rules/agent-workflow.mdc`](./.cursor/rules/agent-workflow.mdc). Detailed Git norms: [`.agent/guidelines/RULES.md`](./.agent/guidelines/RULES.md).)

## Memory (brief)

**Before non-trivial work:** `.agent/tasks.json`, `.agent/logs/DECISIONS.md`, recent `.agent/logs/LOG.md`, this file, and **`.agent/guidelines/RULES.md`** for full etiquette and norms.

**After progress:** Update `LOG.md`; touch `DECISIONS.md` only for stable decisions. Details: [.agent/guidelines/RULES.md](./.agent/guidelines/RULES.md).

## Command vs agent

**Commands** are user shortcuts (e.g. `.cursor/commands`). **Agents** are executors (OpenCode subagents; Cursor subagents under `.cursor/agents/`). Coordinators should **delegate with the `Task` tool**, not simulate slash commands. In Cursor, `Task` runs configured subagents (e.g. after `/start-work`).
