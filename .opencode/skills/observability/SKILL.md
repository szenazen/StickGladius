---
name: observability
description: >-
  Covers monitoring, alerting, dashboards, logs, traces, metrics, correlations, instrumentation planning, noisy signal reduction.
  Use for monitoring, alerts, logs, traces, metrics, dashboards, and operational verification.
disable-model-invocation: true
---

# Skill: Observability

Use this skill for monitoring, alerts, logs, traces, metrics, dashboards, and operational verification.

## Practices

- Start from the user impact and time window.
- Prefer existing dashboards, alert definitions, and runbooks.
- Capture exact queries or dashboard links when they are safe to share.
- Distinguish symptoms from root causes.
- Add observability only where it helps detect or debug real failures.
- Keep log output concise and free of sensitive data.
- Tie performance work to measured bottlenecks and user-visible latency, throughput, or cost.
- Use logs, metrics, and traces together rather than relying on one signal.
- Prefer structured logs with correlation IDs for cross-service or async flows.

## Checks

- Is the success path observable?
- Are failure modes detectable?
- Can an on-call engineer correlate logs, traces, metrics, and deploys?
- Does the alert include action guidance?
- Does the dashboard reflect the acceptance criteria or SLO?
- What is the hot path?
- Where are the network and storage round trips?
- Is there N+1 behavior?
- Are caches appropriate and invalidated safely?
- Are payloads too large?
- Are timeouts deliberate?
- Are key business and reliability metrics emitted?

## Recommendations

- Define SLIs and SLO-aware instrumentation for critical paths.
- Emit latency histograms, error rates, and saturation metrics where useful.
- Add traces across service boundaries.
- Use selective caching with clear invalidation ownership.
- Consider load-test or benchmark plans for high-risk performance changes.

## Anti-Patterns

- Adding caching before measuring.
- High-cardinality metrics without operational value.
- Logging sensitive data.
- Relying on logs alone for latency diagnosis.
- Missing correlation or trace identifiers across async flows.

## Output Format

- User-impact framing, timeframe, dashboards/links or queries consulted (sanitized).
- Symptom vs hypothesized cause; correlations across logs, traces, metrics, deploys.
- Alerts or SLI/SLO touchpoints validated; gaps needing instrumentation owners.
- Conclusions plus explicit unknowns before next operational step or handoff.
