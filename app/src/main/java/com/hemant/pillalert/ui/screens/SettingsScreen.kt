package com.hemant.pillalert.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.hemant.pillalert.ui.viewmodel.AppSettings

@Composable
fun SettingsScreen(
    settings: AppSettings,
    onUpdateSettings: (AppSettings) -> Unit,
    onBack: () -> Unit,
) {
    val language = remember { mutableStateOf(settings.language) }
    val voiceEnabled = remember { mutableStateOf(settings.voiceEnabled) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Settings")
        Button(onClick = { language.value = if (language.value == "en") "hi" else "en" }) {
            Text(if (language.value == "en") "Switch to Hindi" else "Switch to English")
        }
        Text("Voice reminders")
        Switch(
            checked = voiceEnabled.value,
            onCheckedChange = { voiceEnabled.value = it },
        )
        Button(onClick = { onUpdateSettings(AppSettings(language.value, voiceEnabled.value)) }) {
            Text("Save Settings")
        }
        Button(onClick = onBack) { Text("Back") }
    }
}
