---
name: api-design
description: >-
  Covers HTTP, RPC, event, webhook, and service contract design decisions for maintainable integrations.
  Use when designing or reviewing HTTP, RPC, event, webhook, or service contracts.
---

# Skill: API Design

Use this skill when designing or reviewing HTTP, RPC, event, webhook, or service contracts.

## Principles

- Design around domain capabilities, not controller convenience.
- Make contracts explicit, stable, and documented.
- Preserve backward compatibility for shipped clients.
- Support safe retries for externally triggered writes when needed.
- Make errors actionable, consistent, and machine-usable.
- Keep transport-specific concerns from leaking into domain logic.

## Review Checklist

- Are resources and operations modeled clearly?
- Is the versioning and deprecation strategy explicit?
- Are pagination, sorting, and filtering bounded and documented?
- Are errors typed, consistent, and useful to clients?
- Are field names, enum values, and optionality future-safe?
- Are write operations idempotent where clients, webhooks, or jobs may retry?
- Are payloads avoiding both over-fetching and under-specified contracts?
- Are auth, rate limits, and validation applied at the boundary?

## Recommendations

- Prefer cursor pagination over offset pagination at scale.
- Validate input schemas and return useful error details.
- Keep error models consistent across endpoints.
- Treat enums carefully because they ossify quickly.
- Document migration paths for breaking changes.
- Use stable idempotency keys for retryable external writes.

## Anti-Patterns

- One endpoint serving unrelated concerns.
- Undocumented breaking changes.
- Opaque 500 errors for user-correctable input.
- Unbounded list endpoints.
- Internal service topology exposed to public clients.
- Client-visible fields whose meaning changes by context.

## Output Format

- Contract surface summarized (capabilities, versioning, deprecation path).
- Auth, retries/idempotency, pagination, validation, and consistent error stance.
- Backward-compat or migration implications for shipped clients or events.
- Open questions needing architect/product alignment before finalize.
