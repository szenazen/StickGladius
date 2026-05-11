---
description: Update project memory after a task
agent: docs
subtask: true
---

Update the project memory after the current task.

Read:
- `AGENTS.md`
- `.agent/guidelines/RULES.md`
- .agent/tasks.json
- .agent/logs/LOG.md
- .agent/logs/DECISIONS.md
- current git diff

Update:
- .agent/logs/LOG.md with a concise chronological entry
- .agent/logs/DECISIONS.md only if a stable product, architecture, workflow, or model decision was made
- .agent/tasks.json only if the task status/result needs updating

Rules:
- Do not paste raw transcript.
- Do not include secrets.
- Keep entries factual and short.
- Preserve existing decisions unless explicitly superseded.