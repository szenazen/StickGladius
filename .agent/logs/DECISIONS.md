# Project Decisions

This file stores stable decisions that future agents should preserve unless explicitly changed.

## Active Decisions

### DEC-001 — One task per coding invocation

**Decision**
The coder agent implements exactly one task from `.agent/tasks.json` per invocation.

**Why**
Prevents context bloat, reduces accidental scope expansion, and makes review easier.

**Implications**
- Do not start the next task automatically.
- Summarize result and stop.
- User or orchestrator decides the next step.

---

### DEC-002 — Model role mapping

**Decision**
Use:
- product_manager: gpt-oss:20b
- docs: gpt-oss:20b
- planner: qwen3.6-27b:q4
- architect: qwen3.6-27b:q4
- coder: qwen3.6-27b:q4
- reviewer: qwen3.6-27b:q4
- security: qwen3.6-27b:q4
- architect_deep: deepseek-r1:32b, optional challenge mode

**Why**
Qwen3.6 is strongest for repo-grounded engineering work. GPT-OSS is useful for structured writing and product/docs work. DeepSeek is optional for deep architecture challenge reviews.

**Implications**
Default to Qwen3.6 for implementation and code-aware reasoning.

---

### DEC-003 — Combat visuals: FFBE-style framing + pixel art

**Decision**
- Battle UI and camera/readability targets **Final Fantasy Brave Exvius–style** presentation (portrait stage, placement of units, combat chrome).
- Combatants are **pixel-art** characters (sprites), not stickman, for the intended ship-quality look. Placeholder art is OK until the sprite pipeline lands.

**Why**
Locks implementation and asset tasks (esp. Phase 1 combat UI) to a concrete modern mobile RPG reference the team agrees on.

**Implications**
- Hub/navigation stubs do not define final art direction; **mvp-06** (and follow-on visual tasks) should plan for FFBE-inspired layout + pixel sprites.
- PRD §2.3 updated accordingly; revise tasks if placeholders stay too long without a dated art pipeline task.

---

### DEC-004 — Task branches, commits, and merge semantics

**Decision**
- Each **coder task** uses a branch **`task/<task-id>-short-slug`** from **`main`** (or repo default integration branch).
- Closing out implementation: **commit** focused change(s), **push to `origin`**, set task status **`review`** in **`tasks.json`** (`review` means **merge-ready** into **`main`**). After merge, mark task **`done`**.

**Why**
Keeps CI/review tractable and pairs git history one-to-one with the task queue.

**Implications**
- OpenCode **coder** must be allowed **`git`** commit/push/branch operations (configured in **`opencode.json`**).
- Direct pushes to **`main`** only for declared exceptions (e.g. hotfix).