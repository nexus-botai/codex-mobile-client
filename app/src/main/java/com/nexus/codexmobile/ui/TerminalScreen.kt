package com.nexus.codexmobile.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import com.nexus.codexmobile.viewmodel.CodexViewModel

@Composable
fun TerminalScreen(vm: CodexViewModel) {
    Column(modifier = Modifier.fillMaxSize().padding(12.dp)) {
        Text("Termux & Codex CLI", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = { vm.runTermuxBootstrap() }, modifier = Modifier.fillMaxWidth()) {
            Text("Install / Launch Codex CLI in Termux")
        }
        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn(modifier = Modifier.weight(1f).fillMaxWidth()) {
            items(vm.terminalLogs) { line ->
                Text(
                    text = line,
                    fontFamily = FontFamily.Monospace,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(vertical = 2.dp)
                )
            }
        }
    }
}
