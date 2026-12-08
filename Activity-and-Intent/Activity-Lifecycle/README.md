# 📱 Activity Lifecycle

> A simple Android practical demonstrating the lifecycle of an Activity.

## 🎯 Objective
To understand the different lifecycle methods called during the creation, display, pause, stop and destruction of an Android Activity.

## 📂 Files
| File | Description |
|---|---|
| `MainActivity.java` | Contains Activity lifecycle methods |
| `activity_main.xml` | Displays the practical screen |

## ⚙️ Lifecycle Methods
- `onCreate()` – Called when the Activity is created.
- `onStart()` – Called when the Activity becomes visible.
- `onResume()` – Called when the Activity becomes active.
- `onPause()` – Called when the Activity loses focus.
- `onStop()` – Called when the Activity is no longer visible.
- `onDestroy()` – Called before the Activity is destroyed.

## ▶️ Expected Output
The application displays:

**Activity Lifecycle**

Check Android Studio's Logcat to observe lifecycle messages such as:
```text
onCreate called
onStart called
onResume called
```

Additional lifecycle messages appear when the Activity is paused, stopped or destroyed.

## 🧠 Concepts Used
`AppCompatActivity`, lifecycle methods, `Bundle`, and `Log.d()`.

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
