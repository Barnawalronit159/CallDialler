# 📱 Call Dialer App (Android - Kotlin)

A simple and clean **Call Dialer UI application** built using **Kotlin and Jetpack Compose**, demonstrating call flow handling, UI design, and state management without real telephony integration.

---

## 🚀 Features

### 🔢 Dial Pad
- Numeric keypad (0–9, *, #)
- Dynamic number input display
- Backspace/delete functionality
- Call button to initiate outgoing call

### 📤 Outgoing Call
- Displays dialed number
- Shows "Calling..." status
- Automatically transitions to active call

### 📥 Incoming Call (Simulated)
- Trigger incoming call manually
- Accept or reject call
- Smooth state transitions

### 📲 Active Call Screen
- Live call timer (MM:SS format)
- Mute toggle (UI only)
- Speaker toggle (UI only)
- End call option

---

## 🧠 Architecture & Approach

- **MVVM Architecture**
- **State-driven UI using StateFlow**
- **Sealed Class for Call State Management**

### Call Flow:
Idle → Calling → Ringing → Active → Ended

UI updates dynamically based on current state, ensuring clean and predictable behavior.

---

## 🛠 Tech Stack

- Kotlin  
- Jetpack Compose  
- StateFlow (Coroutines)  
- Material 3  

---

## 📁 Project Structure

```bash
calldialer/
│
├── screens/              # UI screens (DialPad, Incoming, Active, etc.)
│   ├── DialPadScreen.kt
│   ├── IncomingCallScreen.kt
│   ├── OutgoingCallScreen.kt
│   ├── ActiveCallScreen.kt
│   └── MainScreen.kt
│
├── viewmodel/            # State management
│   └── CallViewModel.kt
│
├── state/                # App state
│   └── CallState.kt
│
├── components/           # Reusable UI components
│   ├── DialButton.kt
│   └── CallControlButton.kt
│
├── ui/                   # Theme & styling
│
└── MainActivity.kt
```
---

## ⚙️ How It Works

- All UI is controlled via a single source of truth: `CallState`
- `CallViewModel` manages all transitions and logic
- Screens react automatically to state changes (no manual navigation handling)

---

## 🧪 Notes

- This app does **not use real calling APIs**
- Incoming calls are **simulated for demonstration purposes**
- Focus is on **UI, architecture, and state handling**

---

## 📦 Output

- Fully functional UI-based call flow app  
- Clean and maintainable code structure  
- Suitable for learning and demonstration  

---

## 🙌 Author

**Ronit Barnawal**

---

## ⭐ If you like this project

Give it a star ⭐
