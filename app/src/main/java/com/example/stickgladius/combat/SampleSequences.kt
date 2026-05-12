package com.example.stickgladius.combat

/**
 * MVP sample content backing PRD §4.2.3 example pacing (fast → delayed → heavy finisher pattern).
 * Swap / extend here until JSON/datagen pipeline exists.
 */
object SampleSequences {

    /** Short aggressive chain for player-side MVP tuning. */
    val playerQuickSlashChain: AttackSequence = AttackSequence(
        id = "player_quick_slash_chain",
        displayName = "Quick Slash Chain",
        hits = listOf(
            Hit(
                orderIndex = 0,
                timingOffsetMs = 0L,
                speedTier = 3,
                presentationType = HitPresentationType.Slash,
                baseDamage = 6,
                telegraphId = "tele_player_slash_a",
            ),
            Hit(
                orderIndex = 1,
                timingOffsetMs = 320L,
                speedTier = 3,
                presentationType = HitPresentationType.Slash,
                baseDamage = 8,
                telegraphId = "tele_player_slash_b",
            ),
        ),
    )

    /** Multi-hit enemy combo mirroring PRD narrative (fast slash → delayed thrust → heavy finisher). */
    val enemyParisRiposteTriple: AttackSequence = AttackSequence(
        id = "enemy_paris_riposte_triple",
        displayName = "Riposte Triple",
        hits = listOf(
            Hit(
                orderIndex = 0,
                timingOffsetMs = 0L,
                speedTier = 4,
                presentationType = HitPresentationType.Slash,
                baseDamage = 7,
                telegraphId = "tele_enemy_fast_slash",
            ),
            Hit(
                orderIndex = 1,
                timingOffsetMs = 520L,
                speedTier = 2,
                presentationType = HitPresentationType.Thrust,
                baseDamage = 10,
                telegraphId = "tele_enemy_delay_thrust",
            ),
            Hit(
                orderIndex = 2,
                timingOffsetMs = 1100L,
                speedTier = 1,
                presentationType = HitPresentationType.HeavyFinisher,
                baseDamage = 18,
                telegraphId = "tele_enemy_heavy_finisher",
            ),
        ),
    )
}
