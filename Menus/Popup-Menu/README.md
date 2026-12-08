# 📌 Popup Menu

## 🎯 Objective
To create a Popup Menu that appears when a button is clicked.

## 📂 Files
- `MainActivity.java` – Creates and handles the Popup Menu.
- `activity_main.xml` – Defines the button and output TextView.
- `res/menu/menu.xml` – Defines the Popup Menu items.

## ⚙️ How It Works
1. Launch the application.
2. Click Open Popup Menu.
3. A Popup Menu appears near the button.
4. Select Profile or Help.
5. The selected option is displayed on the screen.

## ▶️ Expected Output
A Popup Menu containing Profile and Help options.

## 🧠 Concepts Used
- PopupMenu
- MenuInflater
- setOnMenuItemClickListener()
- show()
- MenuItem

## 📚 Learning Outcome
Understand how to create and handle Popup Menus in Android applications.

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
