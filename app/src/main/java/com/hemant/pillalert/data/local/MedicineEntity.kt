package com.hemant.pillalert.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.hemant.pillalert.domain.DoseStatus

@Entity(tableName = "medicines")
data class MedicineEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val dose: String,
    val hour: Int,
    val minute: Int,
    val language: String,
    val voiceEnabled: Boolean,
    val photoPath: String?,
    val status: DoseStatus,
)
