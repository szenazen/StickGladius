---
description: Challenge-style deep architecture review (high-impact or ambiguous design)
agent: architect_deep
subtask: true
---

Conduct a skeptical, second-pass architecture review for:

$ARGUMENTS

Read if they exist:

- `AGENTS.md`
- `.agent/guidelines/RULES.md`
- `.agent/prd/PRD.md`
- `.agent/tasks.json`
- `.agent/logs/DECISIONS.md`

Do not assume the current plan is sound. Identify hidden risks, tighter alternatives, rollout/rollback issues, security boundaries, compatibility, and where the simplest design suffices.

Do not edit files unless the user asks you to incorporate recommendations into a PRD/task file.
