package com.hemant.pillalert.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface MedicineDao {
    @Query("SELECT * FROM medicines ORDER BY hour ASC, minute ASC")
    fun observeAll(): Flow<List<MedicineEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(medicineEntity: MedicineEntity): Long

    @Update
    suspend fun update(medicineEntity: MedicineEntity)

    @Query("SELECT * FROM medicines WHERE id = :id")
    suspend fun getById(id: Long): MedicineEntity?

    @Query("UPDATE medicines SET status = :status WHERE id = :medicineId")
    suspend fun updateStatus(medicineId: Long, status: String)
}
