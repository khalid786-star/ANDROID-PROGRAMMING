## Content Providers
Demonstrates a simple custom ContentProvider returning sample records through a MatrixCursor.

Extra file: MyContentProvider.java.

Register the provider inside the application element of AndroidManifest.xml:
<provider android:name=".MyContentProvider" android:authorities="com.example.androidpracticals.provider" android:exported="false" />

This is a basic query demonstration. Insert, update and delete are intentionally not implemented.
