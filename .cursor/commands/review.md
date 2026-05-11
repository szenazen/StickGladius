---
description: Review the current diff
agent: reviewer
---

Review the current git diff against `.agent/guidelines/RULES.md` (review checklist) where applicable.

Focus on:
- Bugs
- Missing edge cases
- Regression risk
- Test coverage
- Over-engineering
- Consistency with existing project patterns
- **Branch / integration (per AGENTS.md, DEC-004):** task work on **`task/<id>-...`**, commits reference task id, pushed for review; **`review`** in **`tasks.json`** should mean safe to merge to **`main`** if code review passes.

Do not edit files.