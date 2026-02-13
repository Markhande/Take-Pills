package com.hemant.pillalert.reminder

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.speech.tts.TextToSpeech
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import com.hemant.pillalert.R
import java.util.Locale

class ReminderReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        val medicineName = intent.getStringExtra(EXTRA_MEDICINE_NAME).orEmpty()
        val medicineDose = intent.getStringExtra(EXTRA_MEDICINE_DOSE).orEmpty()
        val language = intent.getStringExtra(EXTRA_LANGUAGE) ?: "en"
        val voiceEnabled = intent.getBooleanExtra(EXTRA_VOICE_ENABLED, true)

        showNotification(context, medicineName, medicineDose)

        if (voiceEnabled) {
            speakReminder(context, medicineName, language)
        }
    }

    private fun showNotification(context: Context, medicineName: String, medicineDose: String) {
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                "Medicine Reminders",
                NotificationManager.IMPORTANCE_HIGH,
            )
            manager.createNotificationChannel(channel)
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            ActivityCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS)
            != PackageManager.PERMISSION_GRANTED
        ) {
            return
        }

        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.mipmap.ic_launcher)
            .setContentTitle("Dose reminder")
            .setContentText("Time to take $medicineName ($medicineDose)")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .build()

        manager.notify(medicineName.hashCode(), notification)
    }

    private fun speakReminder(context: Context, medicineName: String, language: String) {
        lateinit var tts: TextToSpeech
        tts = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val locale = if (language == "hi") Locale("hi", "IN") else Locale.ENGLISH
                tts.language = locale
                val text = if (language == "hi") {
                    "$medicineName lene ka time ho gaya hai"
                } else {
                    "It is time to take $medicineName"
                }
                tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, "pill-alert-reminder")
            }
        }
    }

    companion object {
        const val CHANNEL_ID = "medicine_reminders"
        const val EXTRA_MEDICINE_ID = "extra_medicine_id"
        const val EXTRA_MEDICINE_NAME = "extra_medicine_name"
        const val EXTRA_MEDICINE_DOSE = "extra_medicine_dose"
        const val EXTRA_LANGUAGE = "extra_language"
        const val EXTRA_VOICE_ENABLED = "extra_voice_enabled"
    }
}
