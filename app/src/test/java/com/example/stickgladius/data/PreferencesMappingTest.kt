package com.example.stickgladius.data

import androidx.datastore.preferences.core.emptyPreferences
import com.example.stickgladius.domain.PlayerProfile
import org.junit.Assert.assertEquals
import org.junit.Test

class PreferencesMappingTest {

    @Test
    fun emptyPreferencesMapsToDefaults() {
        assertEquals(PlayerProfile.DEFAULT, emptyPreferences().toPlayerProfile())
    }
}
