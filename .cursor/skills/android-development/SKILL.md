---
name: android-development
description: >-
  Covers native Android implementations, Gradle builds, platform APIs, performance, and Play Store delivery nuances.
  Use when working on native Android apps, Android modules, Gradle builds, Play Store delivery, or Android-specific behavior.
---

# Skill: Android Development

Use this skill when working on native Android apps, Android modules, Gradle builds, Play Store delivery, or Android-specific behavior.

## Principles

- Prefer Kotlin and modern Jetpack patterns unless the project has established alternatives.
- Respect Android lifecycle, configuration changes, process death, and background limits.
- Keep UI state explicit and restorable.
- Use platform APIs for permissions, storage, notifications, and background work.
- Test on real devices and representative API levels.

## Common Stack

- Kotlin, Gradle, Android Gradle Plugin.
- Jetpack Compose or XML views depending on project convention.
- ViewModel, Flow/Coroutines, Room, WorkManager, DataStore, Navigation.
- Hilt/Dagger or the project's established dependency injection pattern.

## Review Checklist

- Are lifecycle and configuration changes handled?
- Is state resilient to process death where needed?
- Are coroutines scoped correctly?
- Are background jobs using WorkManager or platform-appropriate APIs?
- Are permissions requested with user context?
- Are storage and backup settings appropriate for sensitive data?
- Are Compose recompositions or view updates efficient?
- Are ProGuard/R8, signing, versioning, and Play Store requirements accounted for?

## Testing

- Unit tests for pure logic and ViewModels.
- Instrumentation tests for platform behavior.
- Compose/UI tests for critical flows.
- Device matrix checks for API levels, form factors, and OEM quirks.

## Output Format

When using this skill, provide:

1. Android API and stack assumptions.
2. Lifecycle and state implications.
3. Implementation recommendation.
4. Play Store/build implications.
5. Test plan.
