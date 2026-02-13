package com.hemant.pillalert.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.hemant.pillalert.domain.Medicine

@Composable
fun HistoryScreen(
    medicines: List<Medicine>,
    onBack: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("History (Taken / Missed)")
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(medicines) {
                Text("${it.name}: ${it.status}")
            }
        }
        Button(onClick = onBack) { Text("Back") }
    }
}
