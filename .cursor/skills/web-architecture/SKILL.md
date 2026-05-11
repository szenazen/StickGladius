---
name: web-architecture
description: >-
  Guides structuring web tiers: rendering modes, boundaries, fetching, proxies, tenancy, SSR/BFF hybrids, scalability guardrails.
  Use when designing or reviewing web application architecture, frontend/backend boundaries, rendering strategy, state management, data fetching, BFF patterns, caching, or scalable UI structure.
---

# Skill: Web Architecture

Use this skill when designing or reviewing web application architecture, frontend/backend boundaries, rendering strategy, state management, data fetching, BFF patterns, caching, or scalable UI structure.

## Goals

- Produce architecture that is scalable, testable, and maintainable.
- Avoid accidental complexity and premature abstraction.
- Choose rendering, state, and data-access patterns deliberately.
- Separate product concerns from infrastructure concerns.

## Operating Rules

1. Start by identifying the product flow, user-perceived latency constraints, SEO requirements, personalization needs, auth requirements, and failure tolerance.
2. Prefer the simplest architecture that satisfies current requirements with a clean path to extension.
3. Separate presentation, view composition, client state, server state, API orchestration, domain logic, persistence, and integration boundaries.
4. For frontend-heavy codebases, propose file and module boundaries, not just abstract advice.
5. Explain why a pattern is chosen and what failure mode it prevents.

## Rendering Strategy

- Prefer SSR when SEO, social previews, first meaningful content, request-time auth, locale, or personalization matter.
- Prefer SSG when content changes infrequently and can be generated at build time.
- Prefer ISR when content is mostly static but can tolerate bounded staleness.
- Prefer CSR when the page is post-login, highly interactive, SEO-insensitive, and user-specific after hydration.
- Prefer hybrid rendering when route types differ significantly.

Avoid one-size-fits-all SSR or CSR dogma.

## State Management

- Keep server state in data-fetching/cache tools, not handwritten global stores.
- Keep local UI state close to the component that owns it.
- Use shared client state only for genuinely cross-cutting interaction state.
- Avoid global stores for transient forms, modals, hover state, or filters unless distant consumers need them.

## Frontend Boundaries

- Route/page layer: auth gating, route params parsing, initial data requirements, and feature composition.
- Feature layer: orchestration across domain components, user-flow logic, and domain-specific view models.
- Domain/UI layer: reusable business-aware widgets with validated input/output contracts.
- Primitive UI layer: buttons, inputs, modals, tables, and layout primitives with no hidden side effects or network access.

Avoid primitives knowing business rules, domain logic hidden inside styling-heavy components, and many layers for tiny features.

## API Boundary

- Prefer a BFF or route handler when frontend needs composition from multiple backend services.
- Do not leak internal service topology to the browser.
- Keep browser-visible payloads minimal and stable.
- Validate and normalize data at boundaries.

## Caching

- Define what can be cached, where, and for how long.
- Distinguish browser cache, CDN cache, server cache, and application memoization.
- Never add caching without invalidation ownership.

## Output Format

When using this skill, provide:

1. Recommended architecture in a few bullets.
2. Rendering decision with tradeoff summary.
3. State management approach.
4. Module or folder boundary proposal.
5. Risks and future extension path.
6. Concrete code-level recommendations where applicable.
