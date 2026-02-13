package com.hemant.pillalert.data.repository

import com.hemant.pillalert.domain.Medicine
import kotlinx.coroutines.flow.Flow

interface MedicineRepository {
    fun observeMedicines(): Flow<List<Medicine>>
    suspend fun addMedicine(medicine: Medicine): Long
    suspend fun updateMedicine(medicine: Medicine)
    suspend fun updateDoseStatus(medicineId: Long, taken: Boolean)
    suspend fun getMedicine(id: Long): Medicine?
}
