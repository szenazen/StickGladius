---
name: unreal-engine-5
description: >-
  Covers authoring, reviewing, and optimizing UE5 Blueprint/C++ workloads, replication, profiling, packaging, and editor ergonomics.
  Use when designing, implementing, reviewing, or optimizing Unreal Engine 5 projects.
---

# Skill: Unreal Engine 5

Use this skill when designing, implementing, reviewing, or optimizing Unreal Engine 5 projects.

## Core Concepts

- Gameplay framework: `GameMode`, `GameState`, `PlayerController`, `Pawn`, `Character`, `Actor`, `Component`, `PlayerState`.
- Blueprints are strong for iteration and content scripting; C++ is better for core systems, performance-sensitive logic, and reusable foundations.
- Nanite helps with high-detail static geometry but does not remove the need for sensible content budgets.
- Lumen provides dynamic global illumination but has platform and performance tradeoffs.
- Replication requires explicit ownership, relevancy, bandwidth, prediction, and authority decisions.

## Project Structure

- Keep core gameplay types and reusable systems in C++ where stability matters.
- Keep content-specific behavior in Blueprints when designers need iteration speed.
- Avoid Blueprint spaghetti by isolating responsibilities and using components.
- Keep assets named, categorized, and loaded consistently.
- Treat packaging, platform profiles, and config files as production code.

## Review Checklist

- Are responsibilities split between C++ and Blueprints deliberately?
- Are tick functions necessary, bounded, and disabled when unused?
- Are assets loaded synchronously on hot paths?
- Are collision channels, physics, and traces scoped correctly?
- Are replicated properties and RPCs minimal and authority-safe?
- Are scalability settings, LODs, materials, and shaders platform-appropriate?
- Are save game, input, UI, localization, and packaging paths accounted for?

## Optimization

- Profile with Unreal Insights, stat commands, GPU visualizer, and platform tools.
- Watch game thread, render thread, RHI thread, GPU, memory, and asset streaming.
- Prefer event-driven logic over per-frame Blueprint ticks.
- Use object pooling sparingly and only for measured allocation churn.

## Output Format

When using this skill, provide:

1. UE5 system or content area under review.
2. Blueprint/C++ boundary recommendation.
3. Performance or replication risks.
4. Asset/config/package implications.
5. Validation steps in editor and packaged build.
