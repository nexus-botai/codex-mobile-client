package com.nexus.codexmobile.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.nexus.codexmobile.viewmodel.CodexViewModel
import com.nexus.codexmobile.viewmodel.ConnectionMode

@Composable
fun SettingsScreen(vm: CodexViewModel) {
    Column(
        modifier = Modifier.fillMaxSize().padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Connection Mode", style = MaterialTheme.typography.titleMedium)

        ConnectionMode.entries.forEach { mode ->
            Row(modifier = Modifier.fillMaxWidth()) {
                RadioButton(
                    selected = vm.connectionMode == mode,
                    onClick = { vm.connectionMode = mode }
                )
                Text(mode.label, modifier = Modifier.padding(top = 12.dp))
            }
        }

        Button(onClick = { vm.chatGptLoggedIn = !vm.chatGptLoggedIn }) {
            Text(if (vm.chatGptLoggedIn) "ChatGPT Account: Connected" else "Sign in with ChatGPT")
        }

        OutlinedTextField(
            value = vm.apiKey,
            onValueChange = { vm.apiKey = it },
            label = { Text("OpenAI / Codex API Key") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        OutlinedTextField(
            value = vm.remoteUrl,
            onValueChange = { vm.remoteUrl = it },
            label = { Text("Remote WebSocket / SSH URL") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
    }
}
