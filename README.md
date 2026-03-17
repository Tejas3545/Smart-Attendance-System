# 📱 Smart Attendance System

A feature-rich, modern Android application designed for seamless and automated attendance management. Built with a focus on speed, security, and a premium user experience using Material Design 3.

## 👨‍💻 Author
**Tejas Solanki**

---

## 🚀 Key Features

### 🔐 Advanced Authentication
- **Multi-Channel Login:** Support for Phone Number (OTP-based), Google Sign-In, and Institute Email integration.
- **Secure Access:** Robust entry point ensuring only authorized students can access the dashboard.

### 📊 Interactive Dashboard
- **Attendance Overview:** Real-time visualization of overall attendance percentage.
- **Status Indicators:** Dynamic feedback on student standing (e.g., "Good Standing").
- **Recent Activity:** A quick-glance log of recent entry and exit events.

### 🤳 Smart Attendance Marking
- **Face Scanning:** AI-ready interface for biometric face recognition.
- **Biometric Integration:** Support for fingerprint and secure device-level sensors.

### 👤 Dynamic Profile Management
- **Real-Time Updates:** Edit profile details (Name, ID, Email, Phone) with instant UI synchronization.
- **Persistent Storage:** Uses `SharedPreferences` to ensure user data is saved locally and survives app restarts.

### 📜 Attendance History
- **Visual Logs:** A dedicated history section with color-coded status (Present/Absent) for easy tracking of past records.

---

## 🛠 Tech Stack & Architecture

- **Language:** Java (Modernized with Lambda expressions)
- **UI Framework:** Android XML with Material Design 3 (MD3)
- **Architecture:** Single-Activity with Fragment-based Navigation for smooth transitions.
- **Storage:** `SharedPreferences` for real-time data persistence.
- **Backend:** Integrated with Firebase Authentication.
- **Components:** `ConstraintLayout`, `RecyclerView`, `BottomNavigationView`, `CardView`, and `NestedScrollView`.

---

## 📸 Screenshots & UI
The app features a "Clean & Dark" inspired aesthetic:
- **Soft Gradients:** Premium blue gradients for key data cards.
- **Responsive Layouts:** Optimized for all screen sizes using scrolling containers to prevent UI glitches.
- **Interactive Feedback:** Ripple effects and toast notifications for all user actions.

---

## ⚙️ How to Run

1. **Clone the Project:**
   ```bash
   git clone https://github.com/your-username/SmartAttendanceSystem.git
   ```
2. **Open in Android Studio:**
   - Requires Android Studio Ladybug (or later).
   - JDK 17 recommended.
3. **Firebase Setup:**
   - Create a project on the [Firebase Console](https://console.firebase.google.com/).
   - Add an Android App with package name `com.example.smartattendanesystem`.
   - Download `google-services.json` and place it in the `app/` directory.
4. **Build & Run:**
   - Sync Gradle files.
   - Run on a physical device or emulator (API 24+).

---

## 📄 License
This project is developed for educational purposes as part of the Smart Attendance initiative.

*Copyright © 2024 - Tejas Solanki*
