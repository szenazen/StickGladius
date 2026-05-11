---
name: dependency-analysis
description: >-
  Covers scanning existing systems for internal modules, upstream/downstreams, APIs, IaC coupling, approvals, and integration risk.
  Use when bootstrapping the harness into an existing repository, enterprise codebase, microservice, modular monolith, shared library, or system with upstream/downstream dependencies.
---

# Skill: Dependency Analysis

Use this skill when bootstrapping the harness into an existing repository, enterprise codebase, microservice, modular monolith, shared library, or system with upstream/downstream dependencies.

## Goals

- Understand whether the project is greenfield, existing, legacy, or part of a larger system.
- Map dependencies before proposing architecture or implementation changes.
- Avoid breaking consumers, shared contracts, CI pipelines, deployment paths, or operational ownership.
- Identify where local changes require cross-service coordination, contract tests, rollout plans, or approvals.

## Intake Checklist

Start with a lightweight inventory. Do not read everything by default.

- Project stage: greenfield, existing active service, legacy service, modular monolith, shared package, internal tool, or unknown.
- System topology: standalone, microservice, modular monolith, monorepo package, frontend, backend, worker, library, infrastructure module, or data pipeline.
- Runtime and package manager.
- Entry points, service boundaries, modules, routes, jobs, consumers, and scheduled tasks.
- Internal dependencies: packages, modules, shared libraries, generated clients, common config, feature flags, and shared schemas.
- External dependencies: databases, queues, caches, APIs, object stores, auth providers, payment providers, observability systems, and SaaS integrations.
- Contract surfaces: public APIs, events, webhooks, database schemas, files, SDKs, CLI commands, and UI routes.
- Ownership: code owners, deploy owners, service owners, domain owners, and approval gates when discoverable.
- Deployment and runtime coupling: CI jobs, release pipeline, environment variables, secrets, migrations, and rollback path.

## Microservices

For microservice systems, identify:

- Upstream callers and downstream services.
- Sync vs async communication.
- API specs, event schemas, message topics, and versioning policy.
- Consumer-driven or provider contract tests.
- Idempotency, retries, timeouts, circuit breakers, and backpressure behavior.
- Data ownership and whether another service depends on this service's persistence model.
- Rollout order when changing a shared contract.

Avoid changing service contracts without a compatibility plan.

## Modular Monoliths

For modular monoliths, identify:

- Module boundaries and forbidden imports.
- Shared domain models, shared database tables, and cross-module transactions.
- Internal APIs, events, or service objects used between modules.
- Hotspot modules that many features touch.
- Whether a change strengthens or weakens modular boundaries.

Avoid creating new cross-module coupling to finish a local task quickly.

## Dependency Change Rules

Before adding, upgrading, removing, or replacing a dependency:

1. Check whether the repository already has an approved equivalent.
2. Confirm license, security posture, maintenance activity, and package size when relevant.
3. Identify transitive dependency risk and lockfile impact.
4. Confirm compatibility with runtime, framework, and deployment constraints.
5. Ask before adding dependencies unless project rules explicitly allow it.
6. Record the rationale and validation path in `.agent/state/DECISIONS.md` for durable changes.

## Output Format

When using this skill, provide:

1. Project classification: greenfield/existing and topology.
2. Dependency map: internal, external, and contract surfaces.
3. Known owners or approval gates.
4. Risks and compatibility constraints.
5. Recommended next steps and what can be safely inferred.
6. Open questions only where the answer changes scope, architecture, compliance, cost, or delivery risk.
