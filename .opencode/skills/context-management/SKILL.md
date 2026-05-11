---
name: context-management
description: >-
  Covers structuring long-running investigations, compaction, durable state, safe handoffs, and memory hygiene.
  Use when work spans many files, many steps, or multiple sessions.
---

# Skill: Context Management

Use this skill when work spans many files, many steps, or multiple sessions.

## Practices

- Keep the active context narrow and task-specific.
- Store durable state in files, not only in chat.
- Prefer paths, identifiers, and summaries over large pasted outputs.
- Separate storage from presentation: keep durable logs and memory in files, then assemble only the working view needed now.
- Retrieve just in time. Start from file paths, ticket IDs, source names, or chunk summaries, then read details only when they affect the next decision.
- Scope sub-agents by default. Give them a task contract, relevant references, and file boundaries instead of the full parent history.
- Update `.agent/state/HANDOFF.md` before stopping, switching roles, or asking another agent to continue.
- Keep `.agent/state/CURRENT_TASK.md` focused on the current objective and next action.
- Move durable lessons into `.agent/memory/SUMMARY.md`.
- Follow `.agent/memory/MEMORY_POLICY.md` before writing durable memory.
- Summarize process, not critical facts. Preserve exact decisions, constraints, commands, validation results, and source references.

## Context Budget

Set a context budget before broad exploration:

- `small`: one focused file or one narrow question.
- `medium`: a small feature area, a few files, or one role plus one to three skills.
- `large`: cross-cutting design, multi-session work, or broad investigation. Use summaries and handoffs aggressively.

When context grows beyond the current budget, stop adding raw output. Summarize, update state, and either narrow the next step or split the task.

## Handoff Capsule

Each handoff should include:

- Status: active, blocked, done, or stale.
- Original task and current task ID.
- Work mode, base branch, current branch, and git state.
- Context budget and current context risk.
- Goal in one sentence.
- Constraints and file scope.
- Completed steps.
- Current output or decision.
- Evidence and provenance for important findings.
- Files touched.
- Commands run and results.
- Open questions.
- Next safest action.
- Do-not-repeat notes for failed attempts or forbidden file scopes.

Before resuming from a handoff, verify that the status is not stale, the branch matches the current checkout, and the next action is still valid.

## Compaction Trigger

Summarize when logs are noisy, more than five tasks are complete, the next agent would need to reconstruct state from chat history, context is nearing the tool's effective limit, or the same approach has failed twice without progress.

## Memory Write Policy

Write memory only when the information is stable, reusable, safe to persist, and likely to change future decisions. Do not store secrets, customer data, raw incident payloads, temporary scratch notes, or facts that belong only to the active task.

Memory needs maintenance. During summaries, remove noise, mark stale facts, preserve source references, and move cross-project reusable lessons to `~/.agents/memory/` only when global memory is installed and the lesson is not repository-specific.

## Output Format

- Current objective, context budget, and what was trimmed or postponed.
- `CURRENT_TASK.md` / `HANDOFF.md` updates or the equivalent capsule delivered.
- Facts vs summaries: list durable commands, IDs, paths, decisions that must persist.
- Next safest action plus stale-state warnings when resuming mid-task.
