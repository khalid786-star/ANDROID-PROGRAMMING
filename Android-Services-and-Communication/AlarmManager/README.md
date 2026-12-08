# AlarmManager

Aim: To set an alarm using Android AlarmManager.

Press Set Alarm. A notification message is displayed by the receiver after the alarm is triggered.

Add this receiver inside the application tag in AndroidManifest.xml:

<receiver
    android:name=".MyReceiver"
    android:exported="false" />
