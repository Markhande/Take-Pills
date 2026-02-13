package com.hemant.pillalert.data.repository

import com.hemant.pillalert.data.local.MedicineDao
import com.hemant.pillalert.data.local.MedicineEntity
import com.hemant.pillalert.domain.DoseStatus
import com.hemant.pillalert.domain.Medicine
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class OfflineMedicineRepository(
    private val medicineDao: MedicineDao,
) : MedicineRepository {

    override fun observeMedicines(): Flow<List<Medicine>> = medicineDao.observeAll().map { list ->
        list.map { it.toDomain() }
    }

    override suspend fun addMedicine(medicine: Medicine): Long = medicineDao.insert(medicine.toEntity())

    override suspend fun updateMedicine(medicine: Medicine) = medicineDao.update(medicine.toEntity())

    override suspend fun updateDoseStatus(medicineId: Long, taken: Boolean) {
        medicineDao.updateStatus(
            medicineId = medicineId,
            status = if (taken) DoseStatus.TAKEN.name else DoseStatus.MISSED.name,
        )
    }

    override suspend fun getMedicine(id: Long): Medicine? = medicineDao.getById(id)?.toDomain()
}

private fun MedicineEntity.toDomain(): Medicine = Medicine(
    id = id,
    name = name,
    dose = dose,
    hour = hour,
    minute = minute,
    language = language,
    voiceEnabled = voiceEnabled,
    photoPath = photoPath,
    status = status,
)

private fun Medicine.toEntity(): MedicineEntity = MedicineEntity(
    id = id,
    name = name,
    dose = dose,
    hour = hour,
    minute = minute,
    language = language,
    voiceEnabled = voiceEnabled,
    photoPath = photoPath,
    status = status,
)
