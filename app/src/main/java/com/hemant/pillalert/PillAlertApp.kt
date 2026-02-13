package com.hemant.pillalert

import android.app.Application
import androidx.room.Room
import com.hemant.pillalert.data.local.AppDatabase
import com.hemant.pillalert.data.repository.MedicineRepository
import com.hemant.pillalert.data.repository.OfflineMedicineRepository
import com.hemant.pillalert.reminder.ReminderScheduler

class PillAlertApp : Application() {
    lateinit var appContainer: AppContainer

    override fun onCreate() {
        super.onCreate()
        appContainer = DefaultAppContainer(this)
    }
}

interface AppContainer {
    val medicineRepository: MedicineRepository
    val reminderScheduler: ReminderScheduler
}

class DefaultAppContainer(application: Application) : AppContainer {
    private val database = Room.databaseBuilder(
        application,
        AppDatabase::class.java,
        "pill_alert.db",
    ).build()

    override val medicineRepository: MedicineRepository by lazy {
        OfflineMedicineRepository(database.medicineDao())
    }

    override val reminderScheduler: ReminderScheduler by lazy {
        ReminderScheduler(application)
    }
}
