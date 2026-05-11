---
description: Implement a planned task
agent: coder
---

Implement this task safely:

$ARGUMENTS

Read first when relevant:
- `AGENTS.md`
- `.agent/guidelines/RULES.md`
- `.agent/tasks.json` (if implementing a queued task)

Rules:
- Read relevant files first.
- Work on **`task/<task-id>-slug`** from **`main`** for queued tasks when using `tasks.json`.
- Make the smallest useful change.
- Follow existing project patterns.
- Add or update tests when appropriate.
- Run the most relevant validation command.
- When ready for review: atomic **commit**(s), **`git push origin <branch>`**, update task **`review`** (= merge-ready).
- Summarize branch, validation, changed files, and task status (`review` or `blocked`).