package com.example.stickgladius.domain

/**
 * PRD §4.1 — combat stats. Names map to STR/DEF/SPD/ACC/DODGE in product copy.
 */
data class PlayerStats(
    val strength: Int,
    val defense: Int,
    val speed: Int,
    val accuracy: Int,
    val dodge: Int,
) {
    companion object {
        val DEFAULT = PlayerStats(
            strength = 10,
            defense = 10,
            speed = 10,
            accuracy = 10,
            dodge = 8,
        )
    }
}

/** Single save slot: stats plus minimal loop currency for downstream tasks (mvp-07). */
data class PlayerProfile(
    val stats: PlayerStats,
    val gold: Long,
    val fame: Long,
) {
    companion object {
        val DEFAULT = PlayerProfile(
            stats = PlayerStats.DEFAULT,
            gold = 0L,
            fame = 0L,
        )
    }
}
