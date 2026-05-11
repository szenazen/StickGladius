package com.example.stickgladius.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.stickgladius.domain.PlayerProfile
import com.example.stickgladius.domain.PlayerStats
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

private val Context.playerProfileDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "player_profile"
)

private object PrefsKeys {
    val STR = intPreferencesKey("stat_str")
    val DEF = intPreferencesKey("stat_def")
    val SPD = intPreferencesKey("stat_spd")
    val ACC = intPreferencesKey("stat_acc")
    val DODGE = intPreferencesKey("stat_dodge")
    val GOLD = longPreferencesKey("gold")
    val FAME = longPreferencesKey("fame")
}

/** Maps DataStore [Preferences] to [PlayerProfile]; internal but visible for JVM tests in same module. */
internal fun Preferences.toPlayerProfile(): PlayerProfile {
    val stats = PlayerStats(
        strength = this[PrefsKeys.STR] ?: PlayerStats.DEFAULT.strength,
        defense = this[PrefsKeys.DEF] ?: PlayerStats.DEFAULT.defense,
        speed = this[PrefsKeys.SPD] ?: PlayerStats.DEFAULT.speed,
        accuracy = this[PrefsKeys.ACC] ?: PlayerStats.DEFAULT.accuracy,
        dodge = this[PrefsKeys.DODGE] ?: PlayerStats.DEFAULT.dodge,
    )
    return PlayerProfile(
        stats = stats,
        gold = this[PrefsKeys.GOLD] ?: PlayerProfile.DEFAULT.gold,
        fame = this[PrefsKeys.FAME] ?: PlayerProfile.DEFAULT.fame,
    )
}

/**
 * Persists one [PlayerProfile] via DataStore Preferences. App-scoped singleton.
 */
class PlayerProfileRepository private constructor(appContext: Context) {

    private val dataStore = appContext.playerProfileDataStore
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    private val _profile = MutableStateFlow(PlayerProfile.DEFAULT)
    val profile: StateFlow<PlayerProfile> = _profile.asStateFlow()

    init {
        scope.launch {
            dataStore.data
                .catch { emit(emptyPreferences()) }
                .map { it.toPlayerProfile() }
                .collect { _profile.value = it }
        }
    }

    suspend fun replaceProfile(profile: PlayerProfile) {
        dataStore.edit { prefs ->
            prefs[PrefsKeys.STR] = profile.stats.strength
            prefs[PrefsKeys.DEF] = profile.stats.defense
            prefs[PrefsKeys.SPD] = profile.stats.speed
            prefs[PrefsKeys.ACC] = profile.stats.accuracy
            prefs[PrefsKeys.DODGE] = profile.stats.dodge
            prefs[PrefsKeys.GOLD] = profile.gold
            prefs[PrefsKeys.FAME] = profile.fame
        }
    }

    fun updateProfileAsync(transform: (PlayerProfile) -> PlayerProfile) {
        scope.launch {
            val current = profile.value
            replaceProfile(transform(current))
        }
    }

    companion object {
        @Volatile
        private var instance: PlayerProfileRepository? = null

        fun getInstance(context: Context): PlayerProfileRepository {
            return instance ?: synchronized(this) {
                instance ?: PlayerProfileRepository(context.applicationContext).also { instance = it }
            }
        }
    }
}
