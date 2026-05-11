---
name: 2d-game-techniques
description: >-
  Guides authoring and reviewing 2D gameplay, rendering, collisions, animations, cameras, overlays, and asset pipelines.
  Use when building or reviewing 2D gameplay, rendering, animation, cameras, collisions, UI overlays, or asset pipelines.
---

# Skill: 2D Game Techniques

Use this skill when building or reviewing 2D gameplay, rendering, animation, cameras, collisions, UI overlays, or asset pipelines.

## Core Areas

- Sprites, atlases, tilemaps, parallax layers, particles, and UI composition.
- Animation through spritesheets, skeletal 2D rigs, state machines, and blend rules.
- Collision through tiles, shapes, hitboxes, hurtboxes, triggers, and physics bodies.
- Cameras through follow, lookahead, shake, bounds, zoom, and split-screen constraints.
- Pixel art constraints including resolution, scaling, filtering, palette, and sub-pixel motion.

## Review Checklist

- Are sprite sizes, atlases, compression, and filtering appropriate?
- Are collisions simple enough for performance and stable gameplay?
- Are hitboxes and hurtboxes aligned with player perception?
- Are camera movements readable and comfortable?
- Are animation states explicit and debuggable?
- Are tilemap layers and collision layers separated cleanly?
- Does UI scale correctly across aspect ratios and input devices?

## Common Techniques

- Use fixed timestep or carefully controlled physics for deterministic-feeling movement.
- Separate visual sprites from gameplay collision shapes.
- Use coyote time, input buffering, and acceleration curves where responsiveness matters.
- Use object pools only when profiling shows spawn/despawn cost.
- Avoid mixing pixel-perfect art with inconsistent scaling or filtering.

## Output Format

When using this skill, provide:

1. Gameplay or rendering area.
2. Asset and collision assumptions.
3. Recommended implementation pattern.
4. Responsiveness and readability risks.
5. Test/playtest cases.
