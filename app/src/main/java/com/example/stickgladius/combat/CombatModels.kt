package com.example.stickgladius.combat

/**
 * PRD §4.2.13 — **Kotlin-authored data**, not bundled JSON (JSON loader deferred until tooling settles).
 * All structs use immutable snapshots suitable for logging/debug overlays or future kotlinx.serialization.
 */
enum class HitPresentationType {
    Slash,
    Thrust,
    HeavyFinisher,
    Generic,
}

/**
 * One swing/step inside an [AttackSequence].
 *
 * @property orderIndex Authoring order (stable tie-break when two hits share the same timing offset).
 * @property timingOffsetMs Milliseconds from the **start** of this combo / phase — feeds choreography & defensive windows (mvp-06).
 * @property speedTier Abstract pacing tier for animations/WINDOW sizing (higher = snappier in MVP tuning).
 * @property presentationType PRD “hit type” for UX/VFX routing (stub IDs via [telegraphId]).
 * @property baseDamage Flat MVP damage before stats mitigation (engine applies DEF etc. later).
 * @property telegraphId Stable key for UI/audio placeholders (maps to pixel/FX assets later).
 */
data class Hit(
    val orderIndex: Int,
    val timingOffsetMs: Long,
    val speedTier: Int,
    val presentationType: HitPresentationType,
    val baseDamage: Int,
    val telegraphId: String,
)

/**
 * Ordered bundle of [Hit]s (combo). Engine/UI iterate via [hitsInResolveOrder] for deterministic timelines.
 */
data class AttackSequence(
    val id: String,
    val displayName: String,
    val hits: List<Hit>,
) {
    init {
        require(hits.isNotEmpty()) { "AttackSequence \"$id\" needs at least one Hit." }
    }

    /**
     * Deterministic resolve pipeline: ascending [Hit.timingOffsetMs], then [Hit.orderIndex].
     */
    fun hitsInResolveOrder(): List<Hit> =
        hits.withIndex()
            .sortedWith(
                compareBy<IndexedValue<Hit>> { it.value.timingOffsetMs }
                    .thenBy { it.value.orderIndex },
            )
            .map { it.value }
}

/** Compact single-line trace for logs / agent debugging (no PII). */
fun AttackSequence.debugTimeline(): String =
    hitsInResolveOrder().joinToString(prefix = "$id | ", separator = " → ") {
        "${it.telegraphId}@${it.timingOffsetMs}ms"
    }
