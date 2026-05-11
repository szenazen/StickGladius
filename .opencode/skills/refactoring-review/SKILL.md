---
name: refactoring-review
description: >-
  Provides sequencing and safeguards before medium or large refactors with shared blast radius and legacy coupling.
  Use this skill before medium or large refactors, especially in legacy, shared, or business-critical code.
---

# Skill: Refactoring Review

Use this skill before medium or large refactors, especially in legacy, shared, or business-critical code.

## Objectives

- Reduce design risk without destabilizing production.
- Prefer incremental, reversible changes.
- Preserve behavior while improving structure.
- Separate refactoring from behavior changes unless explicitly approved.

## Workflow

1. Identify current responsibilities and dependencies.
2. Define what must not change in behavior.
3. Identify missing test safety nets.
4. Sequence the refactor into small reversible steps.
5. Call out migrations, data shape changes, and rollout risks.
6. Propose rollback or feature-flag strategy when relevant.

## Review Checklist

- Is this a refactor or a behavior change disguised as one?
- What dependencies make extraction risky?
- Where should tests be added first?
- Can an adapter or anti-corruption layer reduce blast radius?
- Should the change be split into preparatory commits or tasks?
- How will success be validated in CI and production?
- Are external contracts preserved?

## Safe Refactoring Patterns

- Split orchestration from pure logic.
- Split validation from persistence.
- Move I/O and framework details to adapters.
- Introduce small domain types or value objects for invariants.
- Replace flag arguments with explicit functions or strategies.
- Reduce hidden shared mutable state.

## Anti-Patterns

- Large rewrite with no intermediate safe states.
- Refactor plus feature change in one PR.
- Moving code around without improving boundaries.
- Breaking external contracts during internal cleanup.
- Adding generic framework wrappers before the domain needs them.

## Output Format

- Whether the delta is refactor-only versus behavior-changing; invariant list.
- Risk drivers: dependencies, shared contracts, hotspots, rollout/migration coupling.
- Proposed sequencing, smallest safe first slice, validation hooks per slice.
- Test gaps remediated next; rollback/feature-flag stance when warranted.
