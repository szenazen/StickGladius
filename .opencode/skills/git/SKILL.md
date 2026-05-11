---
name: git
description: >-
  Covers branching, syncing, committing, reviewing, parallel worktrees, hotspots, collaborative versus solo safeguards.
  Use when reviewing diffs, preparing commits, checking history, synchronizing branches, opening PRs, or understanding repository state.
---

# Skill: Git

Use this skill when reviewing diffs, preparing commits, checking history, synchronizing branches, opening PRs, or understanding repository state.

## Practices

- Inspect status before assuming ownership of changes.
- Treat existing uncommitted changes as user work unless proven otherwise.
- Do not revert unrelated changes.
- Use recent commit messages to match project style when committing is explicitly requested.
- Keep commits focused and descriptive.
- Do not push unless explicitly requested.
- Prefer `git fetch` before deciding whether a branch is stale.
- Do not run `git pull`, `git merge`, or `git rebase` when there are uncommitted changes unless the user explicitly approves the operation and strategy.
- Never commit directly to `main` or `master` in collaborative mode.
- In collaborative mode, use a feature branch and a PR or equivalent review artifact before merging to the base branch.
- In solo mode, direct commits to the current branch are allowed only when explicitly requested by the user.
- Use git worktrees for parallel agents so each task has isolated files and branch state.
- Assign file ownership before parallel work starts.
- Treat hotspot files as single-writer files during parallel work.

## Freshness Check

Use this sequence before substantial implementation or PR work:

1. Run `git status --short --branch`.
2. Run `git remote -v` if the remote is unknown.
3. Run `git fetch --all --prune` when network access is acceptable.
4. Compare the current branch against its upstream or target base branch.
5. If the branch is behind, ask before pulling, merging, or rebasing.
6. If there are uncommitted changes, protect them before any sync operation.

If there is no git repository, record that and continue using filesystem state.

## Branching Modes

### Solo Mode

- Work on the current branch unless the task is risky, large, or experimental.
- Create a branch when isolation would make rollback or review easier.
- Commit only when the user explicitly asks.

### Collaborative Mode

- Confirm or infer the base branch, usually `main` or `master`.
- Create or use a feature branch for implementation.
- Keep the branch current with the base branch using an approved strategy.
- Require review before merge.
- Do not merge, push, deploy, or delete branches without explicit approval.

## Parallel Agent Worktrees

Use worktrees when running multiple agents at once or when an isolated checkout makes review safer.

Recommended sequence:

1. Decompose tasks so each agent owns a non-overlapping file scope.
2. Define shared contracts first on the base branch when branches depend on common interfaces.
3. Create one branch and worktree per task.
4. Keep each branch small enough for focused review.
5. Merge dependency branches first.
6. Test after each merge, not only after all merges.
7. Keep local parallel WIP around 3-5 agents until review throughput is proven.

Hotspot files usually include package manifests, lockfiles, shared type definitions, central route registries, global configuration, migrations, generated registries, and CI files. Assign one writer for each hotspot and make other agents queue requested changes for review.

Safe commands:

- `git worktree list`
- `git worktree add ../<repo>-<task> -b <branch> <base_branch>`

Ask before removing worktrees or branches. Ask before enabling repository-level git settings such as `git rerere`.

Abort or re-scope when:

- An agent needs to edit files outside its assigned file scope.
- Two parallel tasks need the same file.
- A branch fails the same validation two or more times without progress.
- A task is too vague to keep the diff small and reviewable.

## Safe Review Commands

- `git status --short --branch`
- `git diff`
- `git diff --staged`
- `git log --oneline -n 10`
- `git branch --show-current`
- `git remote -v`
- `git fetch --all --prune`
- `git rev-list --left-right --count HEAD...@{upstream}`
- `git worktree list`

## Safety

Never run destructive git commands such as hard reset, force push, or checkout over user changes without explicit approval.

## Output Format

- Current branch/upstream gist, cleanliness of working tree, and blocking risks noted.
- Operations proposed or skipped (why) plus PR/commit posture when collaborative.
- Worktree assignments or hotspots when coordinating parallel agents.
