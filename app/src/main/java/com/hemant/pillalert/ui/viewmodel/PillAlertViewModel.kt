package com.hemant.pillalert.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.hemant.pillalert.data.repository.MedicineRepository
import com.hemant.pillalert.domain.Medicine
import com.hemant.pillalert.reminder.ReminderScheduler
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class AppSettings(
    val language: String = "en",
    val voiceEnabled: Boolean = true,
)

data class PillAlertUiState(
    val medicines: List<Medicine> = emptyList(),
    val settings: AppSettings = AppSettings(),
)

class PillAlertViewModel(
    private val medicineRepository: MedicineRepository,
    private val reminderScheduler: ReminderScheduler,
) : ViewModel() {

    private val _uiState = MutableStateFlow(PillAlertUiState())
    val uiState: PillAlertUiState
        get() = _uiState.value

    init {
        viewModelScope.launch {
            medicineRepository.observeMedicines().collect { medicines ->
                _uiState.update { it.copy(medicines = medicines) }
            }
        }
    }

    fun addMedicine(medicine: Medicine) {
        viewModelScope.launch {
            val medicineWithSettings = medicine.copy(
                language = _uiState.value.settings.language,
                voiceEnabled = _uiState.value.settings.voiceEnabled,
            )
            val id = medicineRepository.addMedicine(medicineWithSettings)
            reminderScheduler.scheduleMedicineReminder(medicineWithSettings.copy(id = id))
        }
    }

    fun updateMedicine(medicine: Medicine) {
        viewModelScope.launch {
            medicineRepository.updateMedicine(medicine)
            reminderScheduler.scheduleMedicineReminder(medicine)
        }
    }

    fun markAsTaken(medicineId: Long) {
        viewModelScope.launch {
            medicineRepository.updateDoseStatus(medicineId, taken = true)
        }
    }

    fun markAsMissed(medicineId: Long) {
        viewModelScope.launch {
            medicineRepository.updateDoseStatus(medicineId, taken = false)
        }
    }

    fun updateSettings(settings: AppSettings) {
        _uiState.update { it.copy(settings = settings) }
    }

    companion object {
        fun factory(
            medicineRepository: MedicineRepository,
            reminderScheduler: ReminderScheduler,
        ): ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return PillAlertViewModel(medicineRepository, reminderScheduler) as T
            }
        }
    }
}
