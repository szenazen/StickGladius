---
description: Implement the next task from tasks.json
agent: coder
subtask: true
---

Read:

- `AGENTS.md`
- `.agent/guidelines/RULES.md`
- `.agent/tasks.json`
- `.agent/logs/DECISIONS.md`
- recent relevant entries in `.agent/logs/LOG.md`

Pick the highest-priority task with status `todo` whose dependencies are `done`.

Implement only that task.

Rules:

- Mark the task as `in_progress` before editing if allowed.
- Use Git branch **`task/<task-id>-short-slug`** from **`main`** for this task only; push that branch (**not `main`**) for routine work.
- Make the smallest safe code change.
- Follow existing project patterns.
- Add or update tests when appropriate.
- Run the most relevant validation command.
- Do not start another task.
- At the end, update the task result.
- Set status to `review` if implementation is ready for review (meaning **merge-ready**); include **atomic commit(s)** + **`git push origin <branch>`** before or when moving to review.
- Set status to `blocked` if validation fails or context is missing.
- Add a short memory entry to `.agent/logs/LOG.md`.