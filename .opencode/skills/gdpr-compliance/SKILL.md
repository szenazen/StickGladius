---
name: gdpr-compliance
description: >-
  Covers personal-data handling, DPIA-aligned thinking, lawful basis, processors, retention, transfers, DSAR tooling, analytics, vendors.
  Use when work touches personal data for EU/EEA users, privacy rights, consent, retention, profiling, analytics, vendors, or data transfers.
disable-model-invocation: true
---

# Skill: GDPR Compliance

Use this skill when work touches personal data for EU/EEA users, privacy rights, consent, retention, profiling, analytics, vendors, or data transfers.

## Principles

- Identify personal data, special category data, controller/processor role, and lawful basis.
- Minimize data collection, access, retention, and sharing.
- Build privacy rights into product and operations.
- Keep privacy notices, consent flows, and processing records consistent with actual behavior.
- Treat cross-border transfers and vendor processing as design constraints.

## Review Checklist

- What personal data is collected, generated, inferred, stored, or shared?
- What is the lawful basis for each processing purpose?
- Is consent specific, informed, freely given, and revocable where consent is used?
- Can users exercise access, deletion, rectification, portability, objection, and restriction rights?
- Is retention limited and enforced?
- Are processors, sub-processors, and data transfer mechanisms documented?
- Is a DPIA needed for high-risk processing, profiling, or sensitive data?
- Are logs, analytics, backups, and support tools covered?

## Implementation Guidance

- Separate purposes in data models and consent records.
- Avoid using consent as a catch-all when another lawful basis is actually relied on.
- Make deletion and retention behavior explicit across primary stores, search indexes, caches, logs, and backups.
- Prefer pseudonymization or aggregation for analytics.
- Keep audit trails for privacy requests without retaining unnecessary personal data.

## Output Format

When using this skill, provide:

1. Data categories and processing purposes.
2. Lawful basis and consent implications.
3. Rights, retention, and deletion behavior.
4. Vendor and transfer considerations.
5. DPIA or documentation gaps.
