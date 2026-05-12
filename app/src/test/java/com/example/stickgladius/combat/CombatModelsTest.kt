package com.example.stickgladius.combat

import org.junit.Assert.assertEquals
import org.junit.Test

class CombatModelsTest {

    @Test
    fun hitsInResolveOrder_sortsByTimingThenOrderIndex() {
        val seq = AttackSequence(
            id = "ordering_test",
            displayName = "Ordering Test",
            hits = listOf(
                Hit(2, 100L, 1, HitPresentationType.Generic, 1, "third"),
                Hit(0, 0L, 1, HitPresentationType.Generic, 1, "first"),
                Hit(1, 100L, 1, HitPresentationType.Generic, 1, "second"),
            ),
        )
        val labels = seq.hitsInResolveOrder().map { it.telegraphId }
        assertEquals(listOf("first", "second", "third"), labels)
    }

    @Test
    fun sampleEnemyCombo_preservesExpectedTimelineOrder() {
        val seq = SampleSequences.enemyParisRiposteTriple
        assertEquals(3, seq.hits.size)
        val offsets = seq.hitsInResolveOrder().map { it.timingOffsetMs }
        assertEquals(listOf(0L, 520L, 1100L), offsets)
    }

    @Test
    fun samplePlayerCombo_hasTwoHits() {
        assertEquals(2, SampleSequences.playerQuickSlashChain.hits.size)
    }
}
