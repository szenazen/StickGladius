---
name: procedural-3d-modeling
description: >-
  Guides scripted generation of meshes, parts, rigs, shaders, scattering, and asset pipelines bridging DCC/game engines.
  Use when generating 3D models, meshes, scenes, CAD-like parts, or asset pipelines through code.
---

# Skill: Procedural 3D Modeling

Use this skill when generating 3D models, meshes, scenes, CAD-like parts, or asset pipelines through code.

## Tooling

- OpenSCAD: good for parametric CAD, constructive solid geometry, repeatable mechanical parts, and STL export.
- Blender Python: good for procedural meshes, modifiers, materials, rigging helpers, scene generation, and export automation.
- Geometry nodes: good for artist-friendly procedural systems inside Blender.
- Custom mesh generation: useful when runtime generation, simulation, or domain-specific formats are needed.

## Principles

- Define parameters, units, coordinate system, and tolerances up front.
- Separate model generation from export and validation.
- Keep topology suitable for the target: rendering, 3D printing, simulation, collision, or CAD exchange.
- Use deterministic generation so assets can be reviewed and regenerated.
- Validate geometry before committing generated assets.

## OpenSCAD Checklist

- Are dimensions parameterized and named clearly?
- Are boolean operations stable and manifold?
- Are wall thickness, clearances, and tolerances appropriate?
- Are modules reusable without hidden global assumptions?
- Is export format suitable for downstream tooling?

## Blender Python Checklist

- Are objects, collections, materials, and modifiers named consistently?
- Is mesh topology clean enough for subdivision, deformation, or baking?
- Are transforms applied deliberately?
- Are generated assets reproducible from source scripts?
- Are export settings documented?

## Output Format

When using this skill, provide:

1. Target tool and why.
2. Parameter schema.
3. Modeling approach.
4. Export and validation pipeline.
5. Known geometry risks.
