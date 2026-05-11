---
name: coding
description: >-
  Provides implementation discipline for repository code, configs, and adjacent documentation.
  Use for implementation, refactoring, configuration, and code-adjacent documentation.
---

# Skill: Coding

Use this skill for implementation, refactoring, configuration, and code-adjacent documentation.

## Practices

- Read files before changing them.
- Search for existing patterns before adding new ones.
- Keep changes scoped to the task.
- Prefer simple code that matches local conventions.
- Add abstractions only when they reduce real complexity or match established patterns.
- Preserve public contracts, persisted data, and shipped behavior unless the task explicitly changes them.
- Avoid unrelated formatting churn.
- Prefer explicit invariants over hidden assumptions.
- Keep side effects at the edges where practical.
- Make invalid states hard to represent.
- Prefer duplication over the wrong abstraction when similar flows may diverge.

## Refactor Triggers

Consider refactoring when several of these appear together:

- A function, module, or component does more than one conceptual thing.
- Many conditionals are driven by type, mode, or feature flags.
- The same business rule is repeated in multiple files.
- Tests require excessive mocks to exercise normal behavior.
- A change request touches many unrelated files.
- Names keep becoming more generic: helper, manager, processor, util.
- A component both loads data and renders complex UI.
- One module imports a large portion of the codebase.

Prefer incremental refactoring with tests over sweeping rewrites.

## Abstraction Rules

- Extract a function when it improves readability, testability, side-effect isolation, or names a real domain concept.
- Create a shared utility only when repeated logic has the same meaning in each place.
- Do not extract only to make a file look clean if it obscures the main flow.
- Avoid generic abstractions with a single caller.
- Flag utility dumping grounds, god classes, god components, and boolean flag explosions.

## Validation

- Run the narrowest useful check first.
- Broaden validation when shared behavior, public interfaces, or user-facing flows change.
- Record commands and outcomes in the handoff.

## Output Format

- Files/commands touched versus explicitly untouched scope.
- Key decisions anchored to acceptance criteria plus validation evidence.
- Residual assumptions and what would disprove them fastest.

## Safety

- Do not remove unrelated code.
- Do not touch secrets unless explicitly approved and required.
- Stop when the implementation path requires product, architecture, or operational decisions not covered by the task.
