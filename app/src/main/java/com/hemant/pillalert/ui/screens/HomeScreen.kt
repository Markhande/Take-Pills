package com.hemant.pillalert.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hemant.pillalert.domain.DoseStatus
import com.hemant.pillalert.ui.viewmodel.PillAlertUiState

@Composable
fun HomeScreen(
    uiState: PillAlertUiState,
    onTakenClick: (Long) -> Unit,
    onMissedClick: (Long) -> Unit,
    onAddMedicine: () -> Unit,
    onHistory: () -> Unit,
    onSettings: () -> Unit,
    onEdit: (Long) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Today's medicines", style = MaterialTheme.typography.headlineSmall, fontSize = 30.sp)

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = onAddMedicine) { Text("Add") }
            Button(onClick = onHistory) { Text("History") }
            Button(onClick = onSettings) { Text("Settings") }
        }

        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(uiState.medicines) { medicine ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(medicine.name, style = MaterialTheme.typography.titleLarge, fontSize = 24.sp)
                        Text("Dose: ${medicine.dose}")
                        Text("Time: %02d:%02d".format(medicine.hour, medicine.minute))
                        Text("Status: ${medicine.status.name}")
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            if (medicine.status != DoseStatus.TAKEN) {
                                Button(onClick = { onTakenClick(medicine.id) }) { Text("Taken") }
                            }
                            if (medicine.status != DoseStatus.MISSED) {
                                Button(onClick = { onMissedClick(medicine.id) }) { Text("Missed") }
                            }
                            Button(onClick = { onEdit(medicine.id) }) { Text("Edit") }
                        }
                    }
                }
            }
        }
    }
}
