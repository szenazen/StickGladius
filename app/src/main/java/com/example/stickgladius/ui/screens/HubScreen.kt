package com.example.stickgladius.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.stickgladius.domain.PlayerProfile
import com.example.stickgladius.domain.PlayerStats
import com.example.stickgladius.ui.LocalPlayerProfileRepository
import com.example.stickgladius.ui.theme.StickGladiusTheme

@Composable
fun HubScreen(
    onTrain: () -> Unit,
    onFight: () -> Unit,
    modifier: Modifier = Modifier
) {
    val repo = LocalPlayerProfileRepository.current
    val profile by repo.profile.collectAsStateWithLifecycle()
    HubScreenBody(
        profile = profile,
        onTrain = onTrain,
        onFight = onFight,
        modifier = modifier
    )
}

@Composable
fun HubScreenBody(
    profile: PlayerProfile,
    onTrain: () -> Unit,
    onFight: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Duelist of Paris",
            style = MaterialTheme.typography.headlineMedium,
            textAlign = TextAlign.Center
        )
        Text(
            text = "Train · Fight · Rise",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 8.dp, bottom = 16.dp),
            textAlign = TextAlign.Center
        )
        StatsBanner(stats = profile.stats, gold = profile.gold, fame = profile.fame)
        Button(
            onClick = onTrain,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 24.dp, bottom = 8.dp)
        ) {
            Text("Train")
        }
        Button(
            onClick = onFight,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
        ) {
            Text("Fight")
        }
    }
}

@Composable
private fun StatsBanner(stats: PlayerStats, gold: Long, fame: Long) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Text(
            text = "STR ${stats.strength}  DEF ${stats.defense}  SPD ${stats.speed}  ACC ${stats.accuracy}  DOD ${stats.dodge}",
            style = MaterialTheme.typography.labelMedium,
            modifier = Modifier.padding(12.dp),
            textAlign = TextAlign.Center
        )
        Text(
            text = "Gold $gold  ·  Fame $fame",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
            textAlign = TextAlign.Center
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun HubScreenPreview() {
    StickGladiusTheme {
        HubScreenBody(
            profile = PlayerProfile.DEFAULT,
            onTrain = {},
            onFight = {}
        )
    }
}
