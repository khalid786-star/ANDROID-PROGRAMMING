# 📍 RelativeLayout

## 🎯 Objective
To understand how to position UI components relative to their parent or other views.

## 📂 Files
- `MainActivity.java` – Handles the button click.
- `activity_main.xml` – Defines the RelativeLayout.

## ⚙️ How It Works
1. TextView is placed near the top center.
2. Button is positioned below the TextView.
3. Clicking the button displays a Toast.

## ▶️ Expected Output
**RelativeLayout Example**

`[ Click Me ]`

The button appears below the heading.

Toast: **RelativeLayout Button Clicked**

## 🧠 Concepts Used
`RelativeLayout`, `layout_below`, `layout_centerHorizontal`, `View`.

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
