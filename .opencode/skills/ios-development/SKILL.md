---
name: ios-development
description: >-
  Covers native iOS stacks, Xcode workflows, lifecycle edge cases, performance, sandboxing nuances, App Store readiness.
  Use when working on native iOS apps, Swift modules, Xcode projects, App Store delivery, or Apple platform behavior.
---

# Skill: iOS Development

Use this skill when working on native iOS apps, Swift modules, Xcode projects, App Store delivery, or Apple platform behavior.

## Principles

- Prefer Swift and current Apple platform APIs unless the project has established alternatives.
- Respect app lifecycle, scene lifecycle, background execution limits, and privacy prompts.
- Keep UI state clear and restorable.
- Treat signing, entitlements, provisioning, and App Store review as part of delivery.
- Test on real devices, not only simulators.

## Common Stack

- Swift, SwiftUI or UIKit depending on project convention.
- Combine, async/await, Swift concurrency, Core Data or SwiftData where appropriate.
- XCTest, XCUITest, Instruments, Xcode build settings, and schemes.

## Review Checklist

- Are app and scene lifecycle transitions handled?
- Is state restored after termination or backgrounding where expected?
- Are async tasks cancelled or isolated correctly?
- Are permissions requested just-in-time with clear copy?
- Are Keychain, file protection, and backup settings appropriate for sensitive data?
- Are accessibility, Dynamic Type, localization, and device classes supported?
- Are signing, entitlements, capabilities, and App Store privacy labels considered?

## Performance

- Use Instruments for startup, memory, leaks, time profiler, energy, and animation hitches.
- Avoid main-thread blocking.
- Keep SwiftUI view invalidation and identity stable.
- Use background modes only when justified and approved by platform policy.

## Output Format

When using this skill, provide:

1. iOS version and UI stack assumptions.
2. Lifecycle, permission, and entitlement implications.
3. Implementation recommendation.
4. App Store/build implications.
5. Test plan.
