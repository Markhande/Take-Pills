package com.hemant.pillalert.ui.screens

import androidx.compose.runtime.Composable
import com.hemant.pillalert.domain.Medicine

@Composable
fun EditMedicineScreen(
    medicine: Medicine?,
    onSave: (Medicine) -> Unit,
    onBack: () -> Unit,
) {
    if (medicine != null) {
        AddMedicineScreen(
            onSave = { edited -> onSave(edited.copy(id = medicine.id)) },
            onBack = onBack,
        )
    } else {
        onBack()
    }
}
