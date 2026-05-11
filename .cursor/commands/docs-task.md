---
description: Update documentation and memory for current task
agent: docs
subtask: true
---

Read:

- `AGENTS.md`
- `.agent/guidelines/RULES.md`
- `.agent/tasks.json`
- `.agent/logs/DECISIONS.md`
- `.agent/logs/LOG.md`
- current git diff

Update relevant documentation and memory.

Prefer:

- README updates
- ADRs under `.agent/adr/`
- setup notes
- developer usage examples
- `.agent/logs/LOG.md`

Rules:

- Do not invent behavior.
- Document only what is present in the repository, PRD, task file, decisions, or current diff.
- Update `.agent/logs/DECISIONS.md` only if a stable decision was made.
- Do not paste raw transcript.
- Do not include secrets.