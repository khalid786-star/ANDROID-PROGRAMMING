# 🎨 Android Resources

## 🎯 Objective
To understand how to create and use string resources in an Android application.

## 📂 Files
- `MainActivity.java` – Reads a string resource.
- `activity_main.xml` – Displays the text.
- `res/values/strings.xml` – Stores the string resource.

## ⚙️ How It Works
1. The application loads the Activity.
2. Java accesses the string using `getString()`.
3. The resource text appears on the screen.

## ▶️ Expected Output
**Android Resources**

Welcome to Android Programming!

## 🧠 Concepts Used
String resources, `strings.xml`, `getString()`, `R.string`.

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
