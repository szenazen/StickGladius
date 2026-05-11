# Agent playbook — detailed norms

Shared by **OpenCode** (`opencode.json` `instructions`: `AGENTS.md` + this file) and **Cursor** (read when doing substantive work; see `AGENTS.md` for workflow). Those two paths are **injected docs**, not the “Cursor vs OpenCode” runner table in `AGENTS.md`.

For **task picking, status lifecycle, and sequence**, use [AGENTS.md](../../AGENTS.md).

## Memory etiquette

When updating project memory:

- Add concise, factual entries to `.agent/logs/LOG.md` after meaningful progress.
- Update `.agent/logs/DECISIONS.md` only for stable decisions (product, architecture, workflow, model choice).
- Do not paste raw conversation transcripts into logs.
- Do not store secrets, tokens, credentials, private keys, or sensitive personal data.

## Product rules

The product manager should create PRDs with:

- problem statement
- target users
- goals
- non-goals
- MVP scope
- later scope
- user journeys
- functional requirements
- non-functional requirements
- edge cases
- analytics and success metrics
- risks
- open questions
- acceptance criteria

The product manager should ask clarification questions only when they materially change the PRD. Otherwise, make reasonable assumptions and list them.

## Architecture rules

Use the architect when the task affects:

- API boundaries
- data model
- authentication or authorization
- multi-service behavior
- infrastructure
- deployment
- scalability
- security
- backward compatibility
- migration strategy

Architecture output should include:

- recommendation
- alternatives considered
- trade-offs
- risks
- migration path
- validation plan
- rollback strategy

## Coding principles

- Prefer simple solutions.
- Avoid large rewrites unless explicitly requested.
- Follow existing project patterns.
- Add or update tests for behavior changes.
- Do not introduce dependencies without explaining why.
- Validate inputs at boundaries.
- Handle errors intentionally.
- Keep public APIs stable unless the task requires changing them.
- Never expose or print secrets.

## Version control (Git)

Cadence aligns with [.agent/tasks.json](../../.agent/tasks.json) and **`AGENTS.md`**:

- **Branch:** For each coder task, use a dedicated branch **`task/<task-id>-short-slug`** from **`main`**. Implement only that task’s scope on that branch.
- **Commit:** Prefer **atomic** commits: one cohesive commit before handoff is ideal; otherwise a small, narrated sequence. Message should reference the **task id** (e.g. `mvp-03: add combat sequences`).
- **Push:** **`git push origin <branch>`** when setting the task to **`review`** so the branch is visible for PR/merge. Do **not** push speculative work solely on `main` unless the maintainer declares a hotfix exception.
- **Statuses:** **`review`** = branch is ready to merge to **`main`**. After merge (and retention of history as the team prefers), mark the task **`done`**.
- **Safety:** No `--force` to **`main`** or shared protected branches unless a maintainer explicitly instructs recovery steps. Avoid destructive **`git`** operations unrelated to the task.

## Review rules

A review should check:

- correctness
- regression risk
- edge cases
- missing tests
- unnecessary complexity
- security risks
- operational risks
- consistency with existing patterns
- **Merge readiness:** confirm the change lives on a **`task/<id>-...`** branch that is **pushed** with an **atomic-ish** commit naming the task; **`tasks.json` status `review`** aligns with merging to **`main`** (see **AGENTS.md** / RULES §Version control).
