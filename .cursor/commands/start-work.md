---
description: Start or continue the full agent workflow from a user idea or task
agent: orchestrator
---

Start or continue work from this request:

$ARGUMENTS

Workflow:

1. Read `AGENTS.md` and `.agent/guidelines/RULES.md`.
2. Read `.agent/tasks.json` if it exists.
3. Read `.agent/logs/DECISIONS.md` if it exists.
4. Read recent relevant entries in `.agent/logs/LOG.md` if it exists.

Then decide the next best action:

- If the request is a new product idea and no PRD exists, invoke `product_manager`.
- If a PRD exists but no implementation tasks exist, invoke `planner`.
- If tasks exist and the next task has architecture risk, invoke `architect` (or `architect_deep` for contentious or irreversible bets).
- If a task is ready for implementation, invoke `coder`.
- If there is an implementation diff, invoke `reviewer`.
- If the diff touches auth, permissions, dependencies, shell, file access, network, secrets, payments, or user data, invoke `security`.
- If documentation or memory should be updated, invoke `docs`.

Rules:

- Prefer one coherent phase per invocation.
- Do not implement multiple tasks in one pass.
- Do not run destructive commands.
- Keep `.agent/tasks.json` and `.agent/logs/LOG.md` updated when file edits are allowed.
- End with: current phase, files changed, next recommended command or agent.