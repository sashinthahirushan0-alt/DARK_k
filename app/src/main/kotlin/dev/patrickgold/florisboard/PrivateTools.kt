package dev.patrickgold.florisboard

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun PrivateToolsScreen() {
    val tools = listOf(
        "Lock Text",
        "Private Notes",
        "Hide / Reveal",
        "Secure Text Vault",
        "Private Saved Text",
        "Spoiler Text",
        "Temporary Text",
        "Text Encrypt",
        "Text Decrypt",
        "Password Generator"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            "🔐 Private Tools",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(tools) { tool ->
                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(tool)
                        Text("›")
                    }
                }
            }
        }
    }
}
