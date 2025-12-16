package com.example.android_alarm_manager;

import android.Manifest;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.google.android.material.button.MaterialButton;

/**
 * MainActivity demonstrates setting an alarm using AlarmManager
 * and checking notification permissions on Android 13+ devices.
 * It also uses edge-to-edge layout and a MaterialButton for interaction.
 */
public class MainActivity extends AppCompatActivity {

    /**
     * MaterialButton used to trigger setting an alarm.
     */
    private MaterialButton materialButton;

    /**
     * Called when the activity is first created.
     * Initializes UI, checks notification permissions, and sets button click behavior.
     *
     * @param savedInstanceState If the activity is being re-initialized after previously being shut down,
     *                           this Bundle contains the data it most recently supplied. Otherwise, it is null.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Enable edge-to-edge layout
        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_main);

        // Initialize the MaterialButton
        materialButton = findViewById(R.id.materialButton);

        // Check and request notification permission if needed
        checkNotificationPermission();

        // Set a click listener using a lambda expression
        materialButton.setOnClickListener(v -> setAlarm());
    }

    /**
     * Sets an alarm that triggers a broadcast after a delay.
     * Uses setExactAndAllowWhileIdle to ensure the alarm triggers even in low power modes.
     */
    private void setAlarm() {
        Intent intent = new Intent(this, BroadCastHelper.class);
        PendingIntent pendingIntent = PendingIntent.getBroadcast(
                this,
                123, // Constant request code
                intent,
                PendingIntent.FLAG_IMMUTABLE
        );

        AlarmManager alarmManager = (AlarmManager) getSystemService(ALARM_SERVICE);

        /*
         * There are many types of alarms you can set, such as set(), setExact(), etc.
         * The main difference is how precisely and reliably they are triggered.
         * setExactAndAllowWhileIdle ensures the alarm is triggered on time,
         * even if the device is in low power mode.
         */
        alarmManager.setExactAndAllowWhileIdle(
                AlarmManager.RTC_WAKEUP, // Other types of triggers are also available
                System.currentTimeMillis() + (30 * 1000), // Alarm after 30 seconds
                pendingIntent
        );

        /*
         * To cancel the alarm:
         * alarmManager.cancel(pendingIntent);
         *
         * To cancel all user alarms:
         * alarmManager.cancelAll();
         */
    }

    /**
     * Checks notification permission for Android 13+ devices.
     * If permission is not granted, opens the notification settings.
     */
    private void checkNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) { // Android 13+
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                    != PackageManager.PERMISSION_GRANTED) {
                openAppNotificationSettings();
            }
        }
    }

    /**
     * Opens the notification settings for this app so the user can grant permissions.
     */
    private void openAppNotificationSettings() {
        Intent intent = new Intent();
        intent.setAction(Settings.ACTION_APP_NOTIFICATION_SETTINGS);
        intent.putExtra(Settings.EXTRA_APP_PACKAGE, getPackageName());
        startActivity(intent);
    }
}
