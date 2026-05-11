---
description: Security review current task diff
agent: security
subtask: true
---

Read:

- `AGENTS.md`
- `.agent/guidelines/RULES.md`
- `.agent/tasks.json`
- `.agent/logs/DECISIONS.md`
- current git diff

Security-review the current git diff for the active task.

Focus on:

- secrets
- auth/authz
- injection
- unsafe shell execution
- dependency risks
- sensitive data exposure
- insecure defaults
- logging private data

Do not edit files.

Output:

- findings
- severity
- affected files
- recommended fix
- block/allow recommendation