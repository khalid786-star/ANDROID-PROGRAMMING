# 🎯 Explicit Intent

> An Android practical demonstrating how to create an Explicit Intent.

## 🎯 Objective
To understand how an Explicit Intent identifies a specific Activity or component in an Android application.

## 📂 Files
| File | Description |
|---|---|
| `MainActivity.java` | Creates and starts an Explicit Intent |
| `activity_main.xml` | Contains the button interface |

## ⚙️ How It Works
1. The user opens the application.
2. The user clicks **Start Explicit Intent**.
3. An Intent is created with the target Activity class.
4. A Toast message is displayed and the Activity is started.

## ▶️ Expected Output
The screen displays:

**Explicit Intent**

`[ Start Explicit Intent ]`

When clicked, a Toast message appears:

`Explicit Intent Created`

The example starts the same Activity to keep the practical self-contained.

## 🧠 Concepts Used
`Intent`, `startActivity()`, `Toast`, and button click handling.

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
