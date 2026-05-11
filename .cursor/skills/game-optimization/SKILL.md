---
name: game-optimization
description: >-
  Covers diagnosing and improving frame pacing, latency, memory, GPU, loading, builds, and platform-specific performance knobs.
  Use when improving or reviewing frame rate, latency, memory, GPU cost, asset loading, build size, or platform performance.
---

# Skill: Game Optimization

Use this skill when improving or reviewing frame rate, latency, memory, GPU cost, asset loading, build size, or platform performance.

## Principles

- Optimize measured bottlenecks, not guesses.
- Establish target frame budget before changing code or assets.
- Profile on representative hardware, especially the lowest supported tier.
- Treat CPU, GPU, memory, I/O, and network as separate budgets.
- Preserve visual and gameplay intent while reducing cost.

## Frame Budget

- 60 FPS: about 16.6 ms per frame.
- 30 FPS: about 33.3 ms per frame.
- VR/high-refresh targets require stricter and more stable budgets.

Break budgets down by game thread, render thread, GPU, physics, animation, AI, networking, streaming, and UI where the engine supports it.

## Review Checklist

- Is the bottleneck CPU, GPU, memory, I/O, networking, or synchronization?
- Are draw calls, material variants, shader complexity, particles, shadows, post-processing, or overdraw excessive?
- Are assets using appropriate texture size, compression, LODs, mipmaps, and streaming settings?
- Is physics or collision complexity proportional to gameplay needs?
- Are expensive updates running every frame unnecessarily?
- Is memory fragmentation, garbage collection, or allocator churn visible?
- Are load times and hitches caused by synchronous asset loading?

## Techniques

- Use LODs, culling, batching, instancing, occlusion, and streaming.
- Reduce shader complexity and overdraw before lowering art quality broadly.
- Move non-critical work off the hot path.
- Cache stable calculations with clear invalidation.
- Pool high-churn objects only when profiling shows allocation pressure.
- Use platform-specific quality tiers.

## Output Format

When using this skill, provide:

1. Target platform and performance goal.
2. Measured bottleneck and evidence.
3. Highest-impact fixes in priority order.
4. Visual/gameplay tradeoffs.
5. Validation plan on target hardware.
