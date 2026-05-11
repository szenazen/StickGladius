---
description: Convert PRD into implementation tasks
agent: planner
subtask: true
---

Read:

- `AGENTS.md`
- `.agent/guidelines/RULES.md`
- `.agent/prd/PRD.md`
- `.agent/logs/DECISIONS.md`
- `.agent/logs/LOG.md`
- existing `.agent/tasks.json` if present

Create or update:

- `.agent/tasks.json`
- `.agent/plans/IMPLEMENTATION_PLAN.md`

Break the work into small tasks.

Task rules:

- Each task must fit one coding pass.
- Each task must have:
  - id
  - title
  - status
  - priority
  - agent
  - description
  - acceptance_criteria
  - dependencies
  - files
  - validation
  - notes
  - result
- Use statuses: `todo`, `in_progress`, `blocked`, `review`, `done`.
- Do not implement code.
- Add a short memory entry to `.agent/logs/LOG.md`.