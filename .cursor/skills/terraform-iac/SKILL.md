---
name: terraform-iac
description: >-
  Covers Terraform, OpenTofu, or adjacent IaC stacks, modules, state handling, upgrades, approvals, rollout, drift safety gates.
  Use when work involves Terraform, OpenTofu, Pulumi, CloudFormation, CDK, Bicep, Helm-as-IaC, infrastructure modules, state files, provider upgrades, or environment provisioning.
disable-model-invocation: true
---

# Skill: Terraform And IaC

Use this skill when work involves Terraform, OpenTofu, Pulumi, CloudFormation, CDK, Bicep, Helm-as-IaC, infrastructure modules, state files, provider upgrades, or environment provisioning.

## Goals

- Treat infrastructure changes as high-blast-radius changes by default.
- Protect state, secrets, production resources, and shared modules.
- Prefer small, reviewed, plan-backed changes with clear rollback or remediation paths.

## Discovery Checklist

- IaC tool and version: Terraform, OpenTofu, Pulumi, CloudFormation, CDK, Bicep, or unknown.
- State backend, workspace, and environment mapping.
- Module structure and ownership.
- Providers, versions, lockfiles, and provider aliases.
- Secret handling and variable sources.
- CI plan/apply workflow and approval gates.
- Drift detection, import history, and manually managed resources.

## Change Rules

- Never run `apply`, `destroy`, imports, state moves, or state edits without explicit approval.
- Never commit state files, secrets, generated plans containing secrets, or provider credentials.
- Run formatting and validation before proposing a plan.
- Prefer `plan` output reviewed by a human before any mutation.
- Treat shared modules, provider upgrades, backend config, IAM, networking, databases, Kubernetes clusters, and production resources as high risk.
- For module changes, identify all consumers and versioning/rollout strategy.

## Terraform/OpenTofu Checklist

- Format: `terraform fmt` or `tofu fmt`.
- Validate: `terraform validate` or `tofu validate`.
- Inspect: `terraform plan` or `tofu plan` for the correct workspace and variables.
- Review replacement resources, IAM changes, networking exposure, data loss, and downtime.
- Confirm state backend, workspace, and target account/project/subscription before planning.

## Design Questions

- Is the resource lifecycle safe across create, update, replacement, and destroy?
- Are names, tags, labels, and ownership metadata consistent?
- Does the change create public exposure, privilege escalation, or lateral movement risk?
- Are dependencies explicit enough to avoid race conditions?
- Can the change be rolled back, or does rollback require a forward fix?
- Is drift expected, and should it be reconciled or documented?

## Output Format

When using this skill, provide:

1. IaC tool, environment, state/backend, and module scope.
2. Proposed change and affected resources.
3. Plan/validation commands to run.
4. Risk review: replacements, IAM, networking, data, downtime, cost.
5. Rollback or remediation path.
6. Approval required before mutation.
