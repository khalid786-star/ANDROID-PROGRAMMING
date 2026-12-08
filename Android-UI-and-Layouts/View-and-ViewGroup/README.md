# 🧱 View and ViewGroup

## 🎯 Objective
To understand the relationship between View and ViewGroup in Android UI design.

## 📂 Files
- `MainActivity.java` – Updates the TextView.
- `activity_main.xml` – Defines the parent and child views.

## ⚙️ How It Works
1. LinearLayout acts as a ViewGroup.
2. TextView and Button are child Views.
3. Click Show Details.
4. The TextView displays an updated message.

## ▶️ Expected Output
Initial message:

**A ViewGroup contains child Views.**

After clicking:

**View is a child of ViewGroup.**

## 🧠 Concepts Used
`View`, `ViewGroup`, `LinearLayout`, `TextView`, `Button`.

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
