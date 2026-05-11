---
description: Review current task diff
agent: reviewer
subtask: true
---

Read:

- `AGENTS.md`
- `.agent/guidelines/RULES.md`
- `.agent/tasks.json`
- `.agent/logs/DECISIONS.md`
- current git diff

Review the current git diff for the active task.

Focus on:

- correctness
- missing tests
- edge cases
- regression risk
- consistency with existing patterns
- unnecessary complexity
- branch naming, push presence, merge readiness vs **AGENTS.md** / DEC-004 (**`review`** ⇒ merge-ready)

Do not edit files.

Output:

- findings
- severity
- affected files
- recommended fixes
- approve/request-changes recommendation