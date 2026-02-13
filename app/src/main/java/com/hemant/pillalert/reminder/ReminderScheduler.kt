package com.hemant.pillalert.reminder

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import com.hemant.pillalert.domain.Medicine
import java.util.Calendar

class ReminderScheduler(
    private val context: Context,
) {
    private val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager

    fun scheduleMedicineReminder(medicine: Medicine) {
        val triggerAtMillis = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, medicine.hour)
            set(Calendar.MINUTE, medicine.minute)
            set(Calendar.SECOND, 0)
            if (timeInMillis <= System.currentTimeMillis()) {
                add(Calendar.DAY_OF_YEAR, 1)
            }
        }.timeInMillis

        alarmManager.setExactAndAllowWhileIdle(
            AlarmManager.RTC_WAKEUP,
            triggerAtMillis,
            buildPendingIntent(medicine),
        )
    }

    fun cancelMedicineReminder(medicineId: Long) {
        alarmManager.cancel(buildPendingIntent(medicineId = medicineId))
    }

    private fun buildPendingIntent(medicine: Medicine): PendingIntent {
        val intent = Intent(context, ReminderReceiver::class.java).apply {
            putExtra(ReminderReceiver.EXTRA_MEDICINE_ID, medicine.id)
            putExtra(ReminderReceiver.EXTRA_MEDICINE_NAME, medicine.name)
            putExtra(ReminderReceiver.EXTRA_MEDICINE_DOSE, medicine.dose)
            putExtra(ReminderReceiver.EXTRA_LANGUAGE, medicine.language)
            putExtra(ReminderReceiver.EXTRA_VOICE_ENABLED, medicine.voiceEnabled)
        }

        return PendingIntent.getBroadcast(
            context,
            medicine.id.toInt(),
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )
    }

    private fun buildPendingIntent(medicineId: Long): PendingIntent {
        val intent = Intent(context, ReminderReceiver::class.java)
        return PendingIntent.getBroadcast(
            context,
            medicineId.toInt(),
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )
    }
}
