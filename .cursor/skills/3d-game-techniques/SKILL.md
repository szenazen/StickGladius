---
name: 3d-game-techniques
description: >-
  Guides authoring and reviewing 3D gameplay, rendering, animation, physics, cameras, lighting, and asset workflows.
  Use when building or reviewing 3D gameplay, rendering, animation, physics, cameras, lighting, or asset workflows.
---

# Skill: 3D Game Techniques

Use this skill when building or reviewing 3D gameplay, rendering, animation, physics, cameras, lighting, or asset workflows.

## Core Areas

- Meshes, materials, shaders, textures, UVs, normals, tangents, LODs, and collision meshes.
- Lighting, shadows, reflection probes, global illumination, post-processing, and exposure.
- Animation through rigs, blend trees, IK, root motion, additive layers, and state machines.
- 3D physics through rigid bodies, character controllers, raycasts, sweeps, triggers, and constraints.
- Cameras through orbit, follow, shoulder, first-person, cinematic, occlusion handling, and motion comfort.

## Review Checklist

- Are meshes and collision shapes separate and appropriately simplified?
- Are materials and shaders within target platform budgets?
- Are LODs, culling, and streaming configured for scale?
- Are animation transitions stable and readable?
- Is movement authored through a clear character controller or physics model?
- Are camera controls comfortable and resilient to occlusion?
- Are lighting choices compatible with performance and art direction?

## Common Techniques

- Use proxy collision instead of complex render meshes.
- Keep shader variants under control.
- Use LODs and impostors for distance.
- Use IK for contact polish, not as a replacement for good animation sources.
- Treat camera collision and motion smoothing as first-class gameplay systems.

## Output Format

When using this skill, provide:

1. 3D system under review.
2. Asset, animation, physics, and camera assumptions.
3. Performance risks.
4. Recommended implementation pattern.
5. Validation cases on target hardware.
