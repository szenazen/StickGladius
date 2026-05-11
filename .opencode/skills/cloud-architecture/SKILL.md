---
name: cloud-architecture
description: >-
  Guides selecting and reviewing managed cloud primitives, IAM, networking, environments, migrations, resilience, and cost posture.
  Use when designing or reviewing cloud platform choices, managed services, networking, identity, storage, compute, cost, resilience, regions, environments, or cloud migration.
---

# Skill: Cloud Architecture

Use this skill when designing or reviewing cloud platform choices, managed services, networking, identity, storage, compute, cost, resilience, regions, environments, or cloud migration.

## Goals

- Choose cloud architecture that fits product needs, operational maturity, security posture, and cost constraints.
- Prefer managed services when they reduce undifferentiated operational work without hiding critical failure modes.
- Make tradeoffs explicit across reliability, security, scalability, latency, compliance, maintainability, and cost.

## Discovery Checklist

- Cloud provider and account/project/subscription structure.
- Environment strategy: dev, staging, production, ephemeral, preview, sandbox.
- Compute model: containers, Kubernetes, serverless, VMs, managed app platform, jobs, or batch.
- Data services: relational, document, key-value, search, object storage, warehouse, streams, and backups.
- Networking: VPC/VNet, subnets, ingress/egress, private endpoints, NAT, DNS, CDN, WAF, service mesh, and VPN/peering.
- Identity and access: IAM, workload identity, service accounts, SSO, secrets, key management, and least privilege.
- Resilience: region/AZ strategy, RTO/RPO, backups, failover, autoscaling, rate limits, and disaster recovery.
- Observability and operations: logs, metrics, traces, alerts, runbooks, SLOs, incident response, and cost monitoring.
- Compliance: data residency, encryption, audit logs, retention, GDPR, PCI-DSS, ITGC, SOC 2, HIPAA, or project-specific requirements.

## Architecture Rules

- Start from business and operational requirements, not cloud-service preference.
- Design for least privilege, private-by-default networking, encryption in transit and at rest, and auditable changes.
- Prefer boring, well-supported managed services unless the product needs custom control.
- Avoid multi-cloud unless there is a clear regulatory, resilience, procurement, or strategic reason.
- Treat identity, networking, data stores, public endpoints, and production account structure as high-risk decisions.
- Include migration, rollback, cost, and operational ownership in architecture decisions.

## Review Questions

- What are the availability, latency, throughput, and data durability requirements?
- What is the expected growth path and scaling bottleneck?
- What are the highest-cost resources and cost guardrails?
- Which components are public, private, or internal-only?
- What happens during regional failure, dependency outage, credential rotation, and deploy rollback?
- Who owns operations, alerts, capacity, backups, and incident response?

## Output Format

When using this skill, provide:

1. Recommended cloud architecture with key managed services.
2. Main tradeoffs and rejected options.
3. Security, networking, identity, and data boundary notes.
4. Reliability and disaster recovery posture.
5. Cost and operational ownership considerations.
6. Migration, rollout, rollback, and validation plan.
