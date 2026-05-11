---
name: data-engineering
description: >-
  Covers ingestion, transformation, orchestration, warehouses, lakes, streaming, lineage, contracts, and data quality safeguards.
  Use when work involves ingestion, ETL/ELT, pipelines, orchestration, warehouses, lakes, streaming, dbt, Airflow, Spark, data contracts, lineage, or data quality.
---

# Skill: Data Engineering

Use this skill when work involves ingestion, ETL/ELT, pipelines, orchestration, warehouses, lakes, streaming, dbt, Airflow, Spark, data contracts, lineage, or data quality.

## Goals

- Build data flows that are reliable, observable, documented, and privacy-aware.
- Make freshness, lineage, ownership, and quality expectations explicit.
- Avoid breaking downstream dashboards, models, reports, and consumers.

## Discovery Checklist

- Source systems, owners, and extraction method.
- Destination: warehouse, lake, operational database, search index, feature store, or dashboard layer.
- Pipeline mode: batch, streaming, CDC, event-driven, manual, or unknown.
- Orchestration: cron, Airflow, Dagster, Prefect, dbt, managed service, CI, or application jobs.
- Transformations, schema evolution, data contracts, and lineage.
- Freshness expectations, backfill needs, retention, and replay strategy.
- Data quality checks, reconciliation, alerting, and incident ownership.
- Privacy, PII, data residency, retention, and access controls.

## Design Rules

- Prefer idempotent, replayable pipelines.
- Define schema ownership and compatibility rules before changing contracts.
- Add quality checks near critical transformations and published datasets.
- Keep raw, staged, transformed, and serving layers clearly separated where appropriate.
- Document downstream consumers before deleting fields, changing semantics, or altering freshness.

## Output Format

When using this skill, provide:

1. Data flow and source-of-truth map.
2. Schema, freshness, and quality expectations.
3. Pipeline design or change plan.
4. Backfill, replay, and rollback strategy.
5. Privacy/security constraints.
6. Validation and observability plan.
