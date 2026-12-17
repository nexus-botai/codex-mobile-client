package com.nexus.codexmobile.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.nexus.codexmobile.viewmodel.CodexViewModel

@Composable
fun ChatScreen(vm: CodexViewModel) {
    var input by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().padding(12.dp)) {
        Text(
            text = "Codex (${vm.connectionMode.label})",
            style = MaterialTheme.typography.titleMedium
        )
        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn(modifier = Modifier.weight(1f).fillMaxWidth()) {
            items(vm.messages) { msg ->
                Card(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                ) {
                    Column(modifier = Modifier.padding(10.dp)) {
                        Text(msg.role.uppercase(), style = MaterialTheme.typography.labelSmall)
                        Text(msg.text, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(
                value = input,
                onValueChange = { input = it },
                modifier = Modifier.weight(1f),
                placeholder = { Text("Ask Codex...") },
                singleLine = true
            )
            Button(onClick = {
                vm.sendPrompt(input)
                input = ""
            }) {
                Text("Send")
            }
        }
    }
}
