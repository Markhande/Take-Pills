package com.hemant.pillalert

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.hemant.pillalert.ui.theme.PillAlertTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PillAlertTheme {
                PillAlertHomeScreen()
            }
        }
    }
}

data class MedicineUiModel(
    val name: String,
    val dose: String,
    val time: String,
    val status: DoseStatus
)

enum class DoseStatus {
    UPCOMING,
    TAKEN,
    MISSED
}

@Composable
fun PillAlertHomeScreen(modifier: Modifier = Modifier) {
    val medicines = listOf(
        MedicineUiModel("BP Tablet", "1 tablet", "08:00 AM", DoseStatus.UPCOMING),
        MedicineUiModel("Vitamin D", "1 capsule", "01:00 PM", DoseStatus.TAKEN),
        MedicineUiModel("Sugar Medicine", "1 tablet", "09:00 PM", DoseStatus.MISSED)
    )

    Scaffold(
        modifier = modifier.fillMaxSize(),
        floatingActionButton = {
            FloatingActionButton(onClick = { }) {
                Text("+")
            }
        }
    ) { innerPadding ->
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            item {
                HeaderSection()
            }
            item {
                QuickActionsSection()
            }
            item {
                Text(
                    text = "Today's medicines",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
            items(medicines) { medicine ->
                MedicineCard(medicine)
            }
        }
    }
}

@Composable
private fun HeaderSection() {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "Medicine Reminder",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Stay on track with your daily doses",
                style = MaterialTheme.typography.bodyLarge
            )
            Text(
                text = "Hindi voice: ON",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Composable
private fun QuickActionsSection() {
    Card(shape = RoundedCornerShape(20.dp)) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Quick actions",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                AssistChip(onClick = { }, label = { Text("Add medicine") })
                AssistChip(onClick = { }, label = { Text("History") })
                AssistChip(onClick = { }, label = { Text("Settings") })
                AssistChip(onClick = { }, label = { Text("Missed doses") })
            }
        }
    }
}

@Composable
private fun MedicineCard(medicine: MedicineUiModel) {
    Card(shape = RoundedCornerShape(16.dp)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(MaterialTheme.colorScheme.secondaryContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Text("💊")
                }
                Column(modifier = Modifier.padding(start = 12.dp)) {
                    Text(medicine.name, fontWeight = FontWeight.SemiBold)
                    Text("${medicine.dose} • ${medicine.time}")
                }
            }
            StatusBadge(medicine.status)
        }
    }
}

@Composable
private fun StatusBadge(status: DoseStatus) {
    val color = when (status) {
        DoseStatus.UPCOMING -> Color(0xFFE3F2FD)
        DoseStatus.TAKEN -> Color(0xFFE8F5E9)
        DoseStatus.MISSED -> Color(0xFFFFEBEE)
    }
    val label = when (status) {
        DoseStatus.UPCOMING -> "Upcoming"
        DoseStatus.TAKEN -> "Taken"
        DoseStatus.MISSED -> "Missed"
    }

    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(color)
            .padding(horizontal = 10.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(8.dp)
                .background(MaterialTheme.colorScheme.primary, RoundedCornerShape(10.dp))
        )
        SpacerWidth(6.dp)
        Text(text = label, style = MaterialTheme.typography.labelMedium)
    }
}

@Composable
private fun SpacerWidth(width: androidx.compose.ui.unit.Dp) {
    Box(modifier = Modifier.width(width).height(1.dp))
}

@Preview(showBackground = true)
@Composable
fun PillAlertHomeScreenPreview() {
    PillAlertTheme {
        PillAlertHomeScreen()
    }
}
