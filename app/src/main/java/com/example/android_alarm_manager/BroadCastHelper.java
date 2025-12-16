package com.example.android_alarm_manager;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

import androidx.core.app.NotificationCompat;

/**
 * BroadCastHelper is a BroadcastReceiver that handles alarm triggers.
 * When an alarm is received, it shows a notification to the user.
 */
public class BroadCastHelper extends BroadcastReceiver {

    /**
     * Called when the BroadcastReceiver receives an Intent broadcast.
     * Triggers the notification display.
     *
     * @param context The Context in which the receiver is running.
     * @param intent  The Intent being received.
     */
    @Override
    public void onReceive(Context context, Intent intent) {
        showNotification(context);
    }

    /**
     * Displays a notification to the user when the alarm is triggered.
     * Creates a notification channel if it doesn't exist (required for Android 8+).
     *
     * @param context The Context used to access system services.
     */
    private void showNotification(Context context) {
        String channelId = "reminder_channel";

        // Get the NotificationManager system service
        NotificationManager notificationManager =
                (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);

        // Create a notification channel (required for Android 8+)
        NotificationChannel notificationChannel = new NotificationChannel(
                channelId,
                "Reminder Notifications",
                NotificationManager.IMPORTANCE_HIGH
        );
        notificationManager.createNotificationChannel(notificationChannel);

        // Build and display the notification
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, channelId)
                .setContentTitle("Heeey, alarm is triggered")
                .setContentText("Alarm you set 30 seconds ago is triggered")
                .setSmallIcon(R.drawable.ic_launcher_background)
                .setPriority(NotificationCompat.PRIORITY_HIGH);

        notificationManager.notify(1, builder.build());
    }
}
