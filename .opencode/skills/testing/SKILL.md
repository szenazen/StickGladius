---
name: testing
description: >-
  Covers ladders for unit, integration, contract, exploratory, or manual validation plus reporting tied to acceptance criteria.
  Use for test planning, test implementation, manual validation, and release confidence.
---

# Skill: Testing

Use this skill for test planning, test implementation, manual validation, and release confidence.

## Practices

- Tie tests to acceptance criteria and observed risk.
- Prefer deterministic tests.
- Test behavior, not implementation details.
- Include regression coverage for fixed bugs.
- Use existing test frameworks and local conventions.
- Keep test fixtures small and explicit.
- Keep fast feedback in lower layers.
- Reserve E2E tests for critical journeys, not every branch.
- Cover failure paths and boundary conditions, not only happy paths.

## Validation Ladder

1. Static checks or lint when relevant.
2. Unit tests for isolated behavior.
3. Integration tests for contracts and persistence boundaries.
4. E2E or manual checks for critical user flows.
5. Observability checks for production or incident follow-up.

## Test Strategy

- Use unit tests for pure logic, transformations, validation, domain invariants, and branching behavior.
- Use integration tests for database behavior, API handlers with real framework wiring, message flows, caches, and queues.
- Use contract tests for provider-consumer agreements, external APIs, webhooks, event schemas, and backward compatibility.
- Use E2E tests for critical user journeys, release gates, and smoke validation of integrated environments.

## High-Value Test Targets

Prioritize tests for:

- Money movement.
- Authorization and tenant isolation.
- Concurrency and duplicate handling.
- Data loss prevention.
- Migrations and backward compatibility.
- Parsing and validation at system boundaries.
- Retry, timeout, and partial-failure behavior.

## Anti-Patterns

- Snapshot-heavy tests with weak assertions.
- Unit tests that mirror implementation line by line.
- E2E suites as the only confidence mechanism.
- Global shared test state.
- Sleeping in tests to wait for async work.

## Output Format

Record what ran, what passed, what failed, what was skipped, and why skipped checks are acceptable or still risky; tie each check to acceptance criteria IDs or headings.
