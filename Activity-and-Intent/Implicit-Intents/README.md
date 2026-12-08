# 📞 Implicit Intent

> An Android practical demonstrating an Implicit Intent using the phone dialer.

## 🎯 Objective
To understand how an Implicit Intent requests an action from another application without specifying its exact component.

## 📂 Files
| File | Description |
|---|---|
| `MainActivity.java` | Creates the dialer Intent |
| `activity_main.xml` | Displays the button interface |

## ⚙️ How It Works
1. Open the application.
2. Click **Open Dialer**.
3. Android processes the `ACTION_DIAL` Intent.
4. The phone dialer opens with the example number.

## ▶️ Expected Output
The application displays:

**Implicit Intent**

`[ Open Dialer ]`

After clicking the button, the phone dialer opens with:

`1234567897`

*This example opens the dialer; it does not automatically place a call.*

## 🧠 Concepts Used
`Intent.ACTION_DIAL`, `Uri.parse()`, `setData()`, and `startActivity()`.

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
