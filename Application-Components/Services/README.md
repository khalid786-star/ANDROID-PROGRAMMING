## Services
Demonstrates starting and stopping a basic Android Service.

Extra file: MyService.java.

Register the service inside the application element of AndroidManifest.xml: <service android:name=".MyService" android:exported="false" />.

This short-lived demonstration is for learning service lifecycle callbacks. Modern Android restricts background services; use a foreground service with its required notification and permissions for eligible long-running tasks.
