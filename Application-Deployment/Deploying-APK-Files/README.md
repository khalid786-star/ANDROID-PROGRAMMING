# 📦 Deploying APK Files

> Learn how to generate and install an Android APK file.

## 🎯 Objective
To understand how to build an APK file and deploy an Android application on an Android device.

## 📂 Files
| File | Description |
|---|---|
| `MainActivity.java` | Displays APK deployment information |
| `activity_main.xml` | Defines the practical interface |

## ⚙️ APK Deployment Steps

**Step 1 – Open Android Studio**

Open your Android project.

**Step 2 – Generate APK**

Navigate to:

`Build → Build Bundle(s) / APK(s) → Build APK(s)`

**Step 3 – Locate APK**

After the build completes, locate the APK inside:

`app/build/outputs/apk/debug/`

**Step 4 – Transfer APK**

Copy the APK file to an Android device.

**Step 5 – Install APK**

Open the APK on the device and allow installation from that source if Android requests permission.

## ▶️ Expected Output

The application displays:

**Deploying APK Files**

A button labelled:

`Show Deployment Information`

After clicking, the screen displays:

**APK deployment process completed.**

## 🧠 Concepts Used
- APK (Android Package Kit)
- Android Studio Build
- Debug APK
- APK Installation
- Application Deployment

## 💡 Important
A debug APK is intended for testing. For production distribution, generate a signed release APK or Android App Bundle (AAB).

---
*Android Programming Practical*

---

## 📸 Output Screenshot

Run the practical in Android Studio and add your actual emulator screenshot here.

<!-- Add your real screenshot when available. -->

---

## Common Errors & Fixes

| Common Error | Possible Solution |
|---|---|
| App does not launch | Check the Android Studio build output and fix reported errors. |
| Resource ID not found | Verify that Java R.id references match IDs defined in the XML layout. |
| XML compilation error | Check XML tag closing, attribute names and namespace declarations. |
| Changes are not visible | Rebuild the application and verify that the correct layout and activity are being used. |
| Gradle build failure | Check Gradle sync, SDK configuration and the build error message. |

**Tip:** Read the complete error message in Android Studio before changing your code. Different errors can have different causes.
