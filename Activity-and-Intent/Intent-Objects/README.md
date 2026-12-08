# 🌐 Intent Objects

> An Android practical demonstrating how to create and use an Intent object to open a website.

## 🎯 Objective
To understand how to create an Intent object, set an action and provide data using a URI.

## 📂 Files
| File | Description |
|---|---|
| `MainActivity.java` | Creates and configures the Intent object |
| `activity_main.xml` | Displays the button interface |

## ⚙️ How It Works
1. Open the application.
2. Click **Open Website**.
3. An Intent object is created with `ACTION_VIEW`.
4. A website URL is provided using `Uri.parse()`.
5. Android opens the website using an available application.

## ▶️ Expected Output
The application displays:

**Intent Objects**

`[ Open Website ]`

After clicking the button, Google opens in the available browser.

## 🧠 Concepts Used
`Intent`, `ACTION_VIEW`, `Uri.parse()`, `setData()`, and `startActivity()`.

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
