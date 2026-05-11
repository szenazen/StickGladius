---
name: security
description: >-
  Guides validating authn/authz, secrecy, payloads, infra touchpoints, logging, and dependency supply-chain exposure against realistic abuse.
  Use when work touches authentication, authorization, secrets, user data, external inputs, dependency changes, infra, logs, or incident response.
---

# Skill: Security

Use this skill when work touches authentication, authorization, secrets, user data, external inputs, dependency changes, infra, logs, or incident response.

## Practices

- Treat secrets and customer data as sensitive by default.
- Validate and constrain external input at trust boundaries.
- Preserve authorization checks when changing access paths.
- Avoid logging tokens, credentials, PII, or sensitive payloads.
- Prefer least privilege for permissions and service access.
- Check dependency and supply-chain implications for new packages.
- Review trust boundaries first: browser, API edge, internal service, job worker, database, queue, and third-party systems.
- Distinguish authentication from authorization. Being logged in is not permission.
- Prefer deny-by-default and explicit allow rules.

## Review Questions

- Can an untrusted user influence this path?
- Does the change bypass authn/authz, validation, rate limits, or audit trails?
- Does any output expose sensitive data?
- Are errors safe and useful without leaking internals?
- Is rollback safe if the security assumption is wrong?
- Are resource-level and tenant-level authorization checks preserved?
- Are batch operations enforcing per-item authorization?
- Are outbound URLs allowlisted when influenced by input?
- Are webhook signatures verified before processing?

## Threat Checklist

- Injection: SQL, NoSQL, command, template, LDAP, path traversal, unsafe parser or deserialization usage.
- Browser risks: XSS, CSRF with cookie auth, insecure CORS, missing CSP where appropriate, sensitive tokens in local storage.
- Secrets and data: credentials in source, tests, fixtures, logs, stack traces, analytics, screenshots, or client bundles.
- Availability and abuse: expensive endpoints without rate limits, unbounded uploads or payloads, amplification, retry storms.

## Remediation Patterns

- Parameterized queries.
- Schema validation at boundaries.
- Resource-level permission checks.
- Signed and timestamped webhook verification.
- Allowlists for outbound fetch targets.
- Secret manager integration.
- Structured logging with redaction.
- Short-lived tokens and secure cookie settings.

## Approval Gates

Stop for explicit approval before rotating secrets, changing production access, disabling protections, or handling sensitive customer data.

## Output Format

- Assets, trust boundaries, and abuse cases considered.
- Highest-severity gaps with rationale and blast radius assumption.
- Concrete mitigations, compensating controls, or validation/evidence owed.
- Approvals requested before destructive or privacy-impacting work.
