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
- Do not commit, push, or delete files unless explicitly instructed.
- Never expose or print secrets.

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
