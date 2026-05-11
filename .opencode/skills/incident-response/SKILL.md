---
name: incident-response
description: >-
  Covers triage, stabilization, hypotheses, approvals, mitigation owners, remediation, workbook updates, communications cadence.
  Use for alerts, outages, customer-impacting bugs, support escalations, and post-incident follow-up.
disable-model-invocation: true
---

# Skill: Incident Response

Use this skill for alerts, outages, customer-impacting bugs, support escalations, and post-incident follow-up.

## Practices

- Establish severity, impact, time window, affected users, and current status.
- Stabilize first, then investigate root cause.
- Keep facts, hypotheses, and decisions separate.
- Preserve useful evidence and timestamps.
- Define owner, mitigation, fix, and follow-up tasks.
- Update `.agent/memory/SUPPORT_WORKBOOK.md` with reusable learnings.

## Incident Loop

1. Triage impact.
2. Identify safe mitigations.
3. Gather evidence.
4. Test hypotheses.
5. Apply approved mitigation or route to owner.
6. Verify recovery.
7. Record learnings and follow-ups.

## Safety

Do not perform production mutations, access sensitive customer data, or change alerting behavior without approval and a rollback path.

## Output Format

- Severity/impact framing, authoritative timestamps, factual timeline vs hypotheses.
- Mitigations deployed or rejected with owners; reproduction or evidence refs.
- Customer/comms-ready status line plus follow-ups with explicit next owner.
