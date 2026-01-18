package es.fpsumma.dam2.utilidadesandroid.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShareContent(
    onBack: () -> Unit,
    onShareText: (String, String) -> Unit
) {
    val subject = remember { mutableStateOf("Saludos") }
    val text = remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Compartir")
                },
                navigationIcon = {

                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }

                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Compartir (Demo)", style = MaterialTheme.typography.headlineSmall)

            OutlinedTextField(
                value = subject.value,
                onValueChange = { subject.value = it },
                label = { Text("Texto a compartir") }
            )
            OutlinedTextField(
                value = text.value,
                onValueChange = { text.value = it },
                label = { Text("Texto a compartir") }
            )

            Button(onClick = { onShareText(subject.value, text.value) }) {
                Text("Compartir texto")
            }

        }
    }
}