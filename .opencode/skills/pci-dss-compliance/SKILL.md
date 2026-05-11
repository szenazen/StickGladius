---
name: pci-dss-compliance
description: >-
  Covers card-data scope reduction, PAN hygiene, tokenization posture, segmented networks, and compliant logging artifacts.
  Use when work touches payment cards, cardholder data, payment processors, tokenization, checkout, logs, network segmentation, or PCI evidence.
---

# Skill: PCI-DSS Compliance

Use this skill when work touches payment cards, cardholder data, payment processors, tokenization, checkout, logs, network segmentation, or PCI evidence.

## Principles

- Avoid storing, processing, or transmitting cardholder data unless strictly necessary.
- Prefer hosted payment fields, redirects, or processor tokenization to reduce PCI scope.
- Understand the cardholder data environment before changing payment flows.
- Never log PAN, CVV, track data, or sensitive authentication data.
- Treat PCI scope reduction as a design goal.

## Review Checklist

- Does the system touch PAN, CVV, expiry, cardholder name, or payment tokens?
- Is sensitive authentication data ever stored after authorization? It should not be.
- Can hosted fields or a payment provider SDK avoid card data touching your servers?
- Are logs, analytics, error reports, session replay, and support tools redacting payment data?
- Are access controls, key management, vulnerability scanning, and change controls in scope?
- Is the SAQ type or compliance responsibility understood?
- Are network segmentation and environment boundaries clear?

## Implementation Guidance

- Use provider tokens instead of card data.
- Keep payment iframes/hosted components isolated.
- Add allowlists and validation for webhook/payment callbacks.
- Verify payment webhooks with signatures and replay protections.
- Keep audit evidence for changes to payment flows.

## Output Format

When using this skill, provide:

1. Payment data touched and PCI scope.
2. Scope reduction recommendation.
3. Security controls and redaction requirements.
4. Evidence needed.
5. Validation plan with payment processor sandbox.
