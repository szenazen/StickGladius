---
name: game-engine-selection
description: >-
  Guides evaluating engines, stacks, tooling, scalability, fidelity, staffing, licensing, versus product constraints.
  Use when choosing or reviewing a game engine, rendering stack, simulation architecture, or platform strategy.
---

# Skill: Game Engine Selection

Use this skill when choosing or reviewing a game engine, rendering stack, simulation architecture, or platform strategy.

## Decision Inputs

- Target platforms: PC, console, mobile, web, VR/AR, embedded, or cloud streaming.
- Game type: 2D, 3D, multiplayer, simulation-heavy, content-heavy, UGC, procedural, or cinematic.
- Team skills: C++, C#, GDScript, TypeScript, artists, technical artists, live-ops, backend.
- Performance needs: fidelity, frame rate, scale, memory, load times, networking.
- Production needs: tooling, asset pipeline, source control, CI, build farm, modding.
- Licensing, revenue share, marketplace, source access, and long-term maintenance.

## Common Choices

- Unreal Engine: high-fidelity 3D, large worlds, cinematic rendering, C++ source access, strong multiplayer framework, heavier complexity.
- Unity: broad platform support, C# productivity, mobile/indie ecosystem, large asset store, dependency on package choices.
- Godot: open source, lightweight, strong 2D, improving 3D, good for smaller teams and custom tooling.
- Custom engine: only when engine behavior is the product, constraints are unusual, or long-term control is worth the cost.
- Web stack: good for accessible distribution and lightweight games, constrained for high-end 3D and platform integration.

## Review Checklist

- Does the engine match the core game, not just team familiarity?
- Are asset pipeline and iteration speed acceptable?
- Can the engine hit target performance on the lowest supported hardware?
- Are multiplayer, physics, animation, UI, localization, and save systems adequate?
- Are build, testing, crash reporting, patching, and live-ops paths understood?
- What lock-in, licensing, and hiring risks exist?

## Output Format

When using this skill, provide:

1. Shortlist and recommendation.
2. Key tradeoffs.
3. Risks and mitigations.
4. Prototype needed to validate the decision.
5. Skills and tooling the team must invest in.
