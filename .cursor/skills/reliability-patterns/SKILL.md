---
name: reliability-patterns
description: >-
  Covers retries, concurrency, saga-like flows, webhook safety, queues, durability, and consistency tradeoffs.
  Use when work involves retries, concurrent updates, distributed side effects, event publication, webhook handling, queues, jobs, or consistency tradeoffs.
---

# Skill: Reliability Patterns

Use this skill when work involves retries, concurrent updates, distributed side effects, event publication, webhook handling, queues, jobs, or consistency tradeoffs.

## First Principles

- Assume networks fail.
- Assume clients retry.
- Assume handlers may run more than once.
- Assume messages may be delayed, duplicated, or reordered.
- Treat exactly-once behavior as a product of idempotency, deduplication, durable state, and bounded guarantees.

## Pattern Guide

### Idempotency

Use when the same logical request may be submitted multiple times.

Good fits:

- Payment, purchase, or provisioning requests.
- Webhook processing.
- Job triggers and command handling.
- Public APIs with client retries.

Rules:

- Use a stable idempotency key tied to the logical operation.
- Persist request outcome or operation status.
- Define scope and TTL for keys.
- Reject, replay, or return the previous result safely when the same key arrives again.

### Deduplication

Use with idempotency for externally retried operations and message processing. Deduplication detects or suppresses repeated processing attempts; idempotency makes repeated logical operations safe.

### Optimistic Locking

Use when concurrent updates are possible but conflicts are relatively rare.

Rules:

- Store a version, revision, or `updated_at` value with conflict semantics.
- Update with a compare-and-swap condition.
- Return a conflict response with guidance to retry or refresh.
- Do not silently overwrite concurrent changes.

### Outbox Pattern

Use when a database state change and event publication must stay consistent.

Rules:

- Write the domain change and outbox record in the same database transaction.
- Publish asynchronously from the outbox table.
- Make the publisher retry-safe and idempotent.
- Consumers still need idempotency because duplicates can happen.

### Retries And Backoff

Use retries only for transient failures.

Rules:

- Classify errors as retryable or terminal.
- Use exponential backoff with jitter.
- Cap attempts and total retry time.
- Avoid retry storms across layers.
- Never retry non-idempotent side effects blindly.

### Sagas And Compensating Actions

Use for cross-service workflows that cannot use one ACID transaction.

Rules:

- Model each step and compensation explicitly.
- Track workflow state durably.
- Design for partial completion and human intervention where needed.

## Webhook Idempotency Template

- Verify provider signature before processing.
- Capture the provider event ID.
- Persist event receipt with status.
- Process inside a transaction where possible.
- Make downstream side effects idempotent too.
- Return success for already-processed duplicate events when safe.
- Emit metrics for duplicate rate, failure rate, and processing latency.

## Review Questions

- What happens if the request is repeated?
- What happens if the message is delivered twice?
- What happens if two users update the same record concurrently?
- What happens if database write succeeds but event publish fails?
- What happens if a dependency times out after performing the side effect?
- Which invariants require strong consistency and which can be eventual?

## Output Format

When using this skill, provide:

1. Failure modes.
2. Chosen pattern and why.
3. Persistence strategy.
4. Retry and dedupe behavior.
5. API or schema changes required.
6. Operational considerations and metrics.

## Anti-Patterns

- Assuming queue means exactly once.
- Retrying POST side effects with no idempotency key.
- Dual writes without an outbox or equivalent guarantee.
- Last write wins where lost updates matter.
- No conflict response for stale updates.
- Dedupe only in memory.
