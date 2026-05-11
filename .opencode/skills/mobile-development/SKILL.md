---
name: mobile-development
description: >-
  Covers shaping or reviewing portable mobile stacks, tooling, responsiveness, UX constraints, parity across OS versions.
  Use when designing, implementing, or reviewing mobile applications across Android, iOS, or cross-platform stacks.
---

# Skill: Mobile Development

Use this skill when designing, implementing, or reviewing mobile applications across Android, iOS, or cross-platform stacks.

## Principles

- Respect app lifecycle, network variability, limited resources, and platform conventions.
- Design offline, retry, and partial-failure behavior intentionally.
- Keep navigation, state restoration, and deep links coherent.
- Treat permissions, privacy prompts, notifications, and background work as product experiences.
- Profile on representative devices, not only simulators or high-end phones.

## Review Checklist

- Are app lifecycle transitions handled: foreground, background, suspend, restore, termination?
- Are network failures, retries, caching, and offline states defined?
- Are storage choices appropriate for sensitivity, size, sync, and backup behavior?
- Are permissions requested just-in-time with clear user value?
- Are push notifications useful, rate-limited, and revocable?
- Are accessibility, localization, dynamic text, and screen sizes considered?
- Are battery, memory, startup time, and package size within target budgets?

## Cross-Platform Considerations

- Prefer shared logic where behavior is truly identical.
- Keep native escape hatches for platform-specific UX, permissions, performance, and SDK integrations.
- Avoid lowest-common-denominator UI when platform conventions matter.
- Test platform-specific behavior on real devices.

## Output Format

When using this skill, provide:

1. Target platforms and device tiers.
2. Lifecycle, offline, and permissions implications.
3. State/navigation approach.
4. Performance and accessibility risks.
5. Device and store validation plan.
