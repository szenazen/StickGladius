---
name: kubernetes
description: >-
  Covers manifests, Helm, Kustomize, operators, autoscaling signals, rollout safety, multi-cluster networking, workloads debugging.
  Use when work involves Kubernetes manifests, Helm charts, Kustomize overlays, operators, cluster runtime behavior, ingress, service mesh, autoscaling, rollout safety, or production workload debugging.
disable-model-invocation: true
---

# Skill: Kubernetes

Use this skill when work involves Kubernetes manifests, Helm charts, Kustomize overlays, operators, cluster runtime behavior, ingress, service mesh, autoscaling, rollout safety, or production workload debugging.

## Goals

- Keep workload changes safe, observable, reversible, and compatible with the target cluster.
- Preserve separation between application code, deployment configuration, secrets, and environment-specific overlays.
- Avoid production-impacting mutations without explicit approval and rollback steps.

## Discovery Checklist

- Cluster provider and environment: local, dev, staging, production, managed Kubernetes, or unknown.
- Deployment tooling: raw manifests, Helm, Kustomize, Argo CD, Flux, Skaffold, Tilt, or CI/CD pipeline.
- Workload type: Deployment, StatefulSet, DaemonSet, Job, CronJob, Operator, or custom resource.
- Runtime dependencies: ConfigMaps, Secrets, ServiceAccounts, RBAC, PVCs, external services, databases, queues, and ingress.
- Release strategy: rolling update, blue/green, canary, progressive delivery, or manual rollout.
- Observability: logs, metrics, traces, dashboards, alerts, readiness/liveness probes, and SLOs.
- Multi-tenancy and policy: namespaces, quotas, limits, network policies, pod security, admission controllers, and image policies.

## Change Rules

- Never apply or delete resources in shared or production clusters without explicit approval.
- Prefer rendering and diffing manifests before applying changes.
- Validate namespace, context, and target environment before any cluster command.
- Keep secrets out of manifests, logs, task files, and summaries.
- Define rollback before changing rollout strategy, resource limits, probes, ingress, network policy, RBAC, storage, or CRDs.
- Treat CRDs, admission policies, cluster roles, storage classes, and ingress controllers as high-risk shared infrastructure.

## Review Questions

- Does the change affect startup, readiness, liveness, graceful shutdown, or disruption budgets?
- Are CPU/memory requests and limits deliberate?
- Could autoscaling create dependency pressure or cost spikes?
- Does the service remain reachable through ingress, DNS, service mesh, and network policies?
- Are config and secret changes compatible with existing pods and rollback?
- Are migrations, jobs, or one-off tasks idempotent?

## Safe Commands

Prefer read-only or render-only commands first:

- `kubectl config current-context`
- `kubectl get ...`
- `kubectl describe ...`
- `kubectl logs ...`
- `kubectl diff ...`
- `helm template ...`
- `helm diff ...`
- `kustomize build ...`

Ask before mutating commands such as `kubectl apply`, `kubectl delete`, `kubectl rollout restart`, `helm upgrade`, or `helm uninstall`.

## Output Format

When using this skill, provide:

1. Target environment and workload.
2. Current deployment path and dependencies.
3. Proposed manifest or chart change.
4. Safety checks, diff/render command, rollout plan, and rollback plan.
5. Validation steps and observability signals.
6. Approval required before any mutation.
