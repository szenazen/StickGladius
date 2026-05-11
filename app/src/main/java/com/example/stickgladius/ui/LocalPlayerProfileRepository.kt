package com.example.stickgladius.ui

import androidx.compose.runtime.staticCompositionLocalOf
import com.example.stickgladius.data.PlayerProfileRepository

val LocalPlayerProfileRepository = staticCompositionLocalOf<PlayerProfileRepository> {
    error("PlayerProfileRepository not provided")
}
