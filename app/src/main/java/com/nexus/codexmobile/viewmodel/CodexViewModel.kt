package com.nexus.codexmobile.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

enum class ConnectionMode(val label: String) {
    TERMUX_LOCAL("Termux CLI"),
    OPENAI_API("API Key"),
    REMOTE_HOST("Remote SSH/WS")
}

data class ChatMessage(
    val role: String,
    val text: String
)

class CodexViewModel : ViewModel() {
    var connectionMode by mutableStateOf(ConnectionMode.TERMUX_LOCAL)
    var apiKey by mutableStateOf("")
    var remoteUrl by mutableStateOf("ws://127.0.0.1:8765")
    var chatGptLoggedIn by mutableStateOf(false)

    val messages = mutableStateListOf(
        ChatMessage("system", "Codex Mobile Client ready. Select Termux CLI, API Key, or Remote mode in Config.")
    )

    val terminalLogs = mutableStateListOf(
        "$ pkg update -y && pkg install -y nodejs-lts git",
        "$ npm install -g @openai/codex",
        "Ready to launch Termux bootstrap."
    )

    fun sendPrompt(prompt: String) {
        if (prompt.isBlank()) return
        messages.add(ChatMessage("user", prompt))
        val reply = when (connectionMode) {
            ConnectionMode.TERMUX_LOCAL -> "[Termux Codex CLI] Queued: $prompt"
            ConnectionMode.OPENAI_API -> if (apiKey.isBlank()) "Set your API Key in Config first." else "[API] Sending to Codex: $prompt"
            ConnectionMode.REMOTE_HOST -> "[Remote $remoteUrl] Dispatched: $prompt"
        }
        messages.add(ChatMessage("assistant", reply))
    }

    fun runTermuxBootstrap() {
        terminalLogs.add("$ codex --version")
        terminalLogs.add("Dispatching bootstrap intent to Termux...")
    }
}
