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