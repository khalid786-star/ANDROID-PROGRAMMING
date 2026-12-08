# 📋 Options Menu

## 🎯 Objective
To create an Options Menu with multiple items in an Android application.

## 📂 Files
- `MainActivity.java` – Creates the Options Menu and handles selections.
- `activity_main.xml` – Defines the application screen.
- `res/menu/menu.xml` – Defines the menu items.

## ⚙️ How It Works
1. Launch the application.
2. Open the three-dot Options Menu in the app bar.
3. Select Home, Settings or Exit.
4. The selected action is performed.

## ▶️ Expected Output
An Options Menu containing Home, Settings and Exit items.

## 🧠 Concepts Used
- Options Menu
- onCreateOptionsMenu()
- onOptionsItemSelected()
- MenuInflater
- MenuItem
- XML Menu Resource

## 📚 Learning Outcome
Understand how to create and handle an Android Options Menu.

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
