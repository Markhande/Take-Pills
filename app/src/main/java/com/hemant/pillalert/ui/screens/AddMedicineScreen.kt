package com.hemant.pillalert.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.hemant.pillalert.domain.Medicine

@Composable
fun AddMedicineScreen(
    onSave: (Medicine) -> Unit,
    onBack: () -> Unit,
) {
    var name by remember { mutableStateOf("") }
    var dose by remember { mutableStateOf("") }
    var hourText by remember { mutableStateOf("8") }
    var minuteText by remember { mutableStateOf("0") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Add Medicine")
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Medicine name") },
        )
        OutlinedTextField(
            value = dose,
            onValueChange = { dose = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Dose") },
        )
        OutlinedTextField(
            value = hourText,
            onValueChange = { hourText = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Hour (0-23)") },
        )
        OutlinedTextField(
            value = minuteText,
            onValueChange = { minuteText = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Minute") },
        )
        Button(
            onClick = {
                onSave(
                    Medicine(
                        name = name,
                        dose = dose,
                        hour = (hourText.toIntOrNull() ?: 8).coerceIn(0, 23),
                        minute = (minuteText.toIntOrNull() ?: 0).coerceIn(0, 59),
                    ),
                )
            },
        ) {
            Text("Save")
        }
        Button(onClick = onBack) { Text("Back") }
    }
}
