
# ⏰ Android AlarmManager & BroadcastReceiver Demo

A simple Android demo project that demonstrates how to schedule **exact alarms** using `AlarmManager` and handle them with a `BroadcastReceiver` to show notifications—even when the app is in the background or idle.

This project is written in **Java** and follows modern Android power-management and permission rules (Android 13+ compatible).

---

## 📌 Features

* ⏱ Exact alarm trigger after a fixed delay (30 seconds)
* 📡 Alarm handled via `BroadcastReceiver`
* 🔔 Notification display when alarm fires
* 🛡 Notification permission handling (Android 13+)
* ⚡ Uses `setExactAndAllowWhileIdle()` for reliability
* 🧱 Notification Channel support (Android 8+)
* 🎨 MaterialButton UI + Edge-to-Edge layout

---

## 🧠 How It Works

### 1️⃣ Setting the Alarm

When the button is pressed, an exact alarm is scheduled using `AlarmManager`.

```java
alarmManager.setExactAndAllowWhileIdle(
        AlarmManager.RTC_WAKEUP,
        System.currentTimeMillis() + (30 * 1000),
        pendingIntent
);
```

This ensures:

* The alarm fires on time
* Works during Doze / idle mode
* Wakes the device if necessary

---

### 2️⃣ Receiving the Alarm

The alarm triggers a `BroadcastReceiver`.

```java
public class BroadCastHelper extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        showNotification(context);
    }
}
```

The receiver runs **even if the app is killed**.

---

### 3️⃣ Showing the Notification

A notification is shown using a proper **NotificationChannel** (required for Android 8+).

```java
NotificationChannel channel = new NotificationChannel(
        "reminder_channel",
        "Reminder Notifications",
        NotificationManager.IMPORTANCE_HIGH
);
```

---

## 🔐 Permissions

### Required

```xml
<uses-permission android:name="android.permission.POST_NOTIFICATIONS" />
```

### Android 13+

* Runtime notification permission is required
* App automatically opens notification settings if permission is missing

⚠️ **Exact alarm permission is NOT required** for short-term alarms like this.

---

## 📱 Compatibility Notes

* `setExactAndAllowWhileIdle()` works without special permissions
* Suitable for **reminders, alarms, timers**
* Not recommended for frequent repeating tasks
* For periodic tasks → use **WorkManager**

---

## 🧩 Tech Stack

* **Language:** Java
* **Alarm System:** AlarmManager
* **Receiver:** BroadcastReceiver
* **UI:** XML + Material Components
* **Min SDK:** 21+
* **Target SDK:** 34+

---

## 📂 Project Structure

```
app/
 ├── MainActivity.java
 ├── BroadCastHelper.java
 ├── res/
 │   ├── layout/
 │   └── drawable/
 └── AndroidManifest.xml
```

---

## 🚀 Getting Started

1. Clone the repository

   ```bash
   git clone https://github.com/your-username/android-alarm-manager-demo.git
   ```
2. Open with **Android Studio**
3. Run on a real device (recommended)
4. Grant notification permission
5. Press the button → wait 30 seconds → notification fires 🔔

---

## ⚠️ When to Use AlarmManager

✅ Use AlarmManager when:

* You need **exact timing**
* You need **device wake-up**
* You are building alarms / reminders

❌ Avoid for:

* Frequent background tasks
* Periodic sync jobs

---

## 📜 License

MIT License
Free to use, modify, and distribute.

---

## ⭐ Support

If this project helped you:

* Star the repository ⭐
* Fork and experiment
* Submit improvements

---
