# 🖱️ Context Menu

## 🎯 Objective
To create a Context Menu that appears when the user long-presses a view.

## 📂 Files
- `MainActivity.java` – Registers the view and handles menu selection.
- `activity_main.xml` – Defines the TextView used for the long press.
- `res/menu/menu.xml` – Defines the Context Menu items.

## ⚙️ How It Works
1. Launch the application.
2. Long-press the displayed text.
3. The Context Menu appears.
4. Select Edit or Delete.
5. The displayed text changes according to the selected option.

## ▶️ Expected Output
A Context Menu with Edit and Delete options appears after a long press.

## 🧠 Concepts Used
- Context Menu
- registerForContextMenu()
- onCreateContextMenu()
- onContextItemSelected()
- MenuInflater

## 📚 Learning Outcome
Understand how to create and handle a Context Menu for an Android view.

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
