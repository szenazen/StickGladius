package com.example.stickgladius

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.stickgladius.data.PlayerProfileRepository
import com.example.stickgladius.domain.PlayerProfile
import com.example.stickgladius.ui.LocalPlayerProfileRepository
import com.example.stickgladius.ui.navigation.AppNav
import com.example.stickgladius.ui.screens.HubScreenBody
import com.example.stickgladius.ui.theme.StickGladiusTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val repo = PlayerProfileRepository.getInstance(this)
        setContent {
            CompositionLocalProvider(LocalPlayerProfileRepository provides repo) {
                StickGladiusTheme {
                    Surface(
                        modifier = Modifier.fillMaxSize(),
                        color = MaterialTheme.colorScheme.background
                    ) {
                        AppNav()
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HubPreviewStandalone() {
    StickGladiusTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            HubScreenBody(
                profile = PlayerProfile.DEFAULT,
                onTrain = {},
                onFight = {}
            )
        }
    }
}
