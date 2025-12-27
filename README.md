# Navio - Android Navigation Demo App

<div align="center">
  <img src="doc/Screenshot 2025-12-25 105259.png" alt="Navio App Icon" width="200"/>
  
  **Aplikasi Demonstrasi Navigasi Android**
  
  Praktikum Mobile Programming - App Navigation  
  (Explicit Intents, Intent Extras, Back Stack, Fragments)
</div>

---

## 📱 Tentang Aplikasi

**Navio** adalah aplikasi demonstrasi navigasi Android yang dibuat untuk praktikum Mobile Programming. Aplikasi ini menunjukkan berbagai konsep navigasi di Android menggunakan **Jetpack Compose Navigation** dengan arsitektur modern dan clean code.

### Fitur Utama

✅ **Explicit Intent Demo** - Navigasi antar Activity  
✅ **Intent Extras** - Passing data dengan arguments  
✅ **Back Stack Management** - Pengelolaan navigation stack  
✅ **Fragment Navigation** - Bottom nav dengan multiple fragments  

---

## 🏗️ Arsitektur Project

### Struktur Folder

```
app/src/main/java/id/antasari/p4appnavigation_230104040055/
├── MainActivity.kt           # Entry point aplikasi
├── nav/
│   ├── Routes.kt            # Routing constants
│   └── NavGraph.kt          # Navigation configuration
├── screens/
│   ├── HomeScreen.kt        # Landing screen
│   ├── ActivityA_B.kt       # Explicit intent demo
│   ├── ActivityC_D.kt       # Data passing demo
│   ├── BackStackScreens.kt  # Back stack demo (3 steps)
│   └── HubScreens.kt        # Fragment nav (Dashboard, Messages, Profile)
└── ui/theme/
    ├── Color.kt             # Theme colors
    ├── Theme.kt             # App theme
    └── Type.kt              # Typography
```

### Tech Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Navigation**: Compose Navigation
- **Architecture**: Single Activity Architecture
- **Design Pattern**: MVVM-ready structure
- **Minimum SDK**: 24 (Android 7.0)
- **Target SDK**: 36

---

## 📸 Screenshots

### 1. Home Screen - Navigasi Studio
<img src="doc/Screenshot 2025-12-25 105259.png" alt="Home Screen" width="300"/>

Landing page dengan 4 pilihan demo navigasi yang berbeda.

---

### 2. Explicit Intent Demo

<table>
<tr>
<td><img src="doc/Screenshot 2025-12-25 105311.png" alt="Activity A" width="300"/></td>
<td><img src="doc/Screenshot 2025-12-25 105339.png" alt="Activity B" width="300"/></td>
</tr>
<tr>
<td align="center"><b>Activity A</b><br/>Penjelasan explicit intent</td>
<td align="center"><b>Activity B</b><br/>Destination activity</td>
</tr>
</table>

Demonstrasi cara launch activity baru menggunakan explicit intent dengan `startActivity()`.

---

### 3. Data Passing dengan Intent Extras

<table>
<tr>
<td><img src="doc/Screenshot 2025-12-25 105607.png" alt="Activity C - Input" width="300"/></td>
<td><img src="doc/Screenshot 2025-12-25 105635.png" alt="Activity D - Display" width="300"/></td>
</tr>
<tr>
<td align="center"><b>Activity C</b><br/>Form input data</td>
<td align="center"><b>Activity D</b><br/>Display data received</td>
</tr>
</table>

Menunjukkan cara mengirim dan menerima data antar screens menggunakan navigation arguments.

---

### 4. Back Stack Management

<table>
<tr>
<td><img src="doc/Screenshot 2025-12-25 105715.png" alt="Step 1" width="250"/></td>
<td><img src="doc/Screenshot 2025-12-25 105741.png" alt="Step 2" width="250"/></td>
<td><img src="doc/Screenshot 2025-12-25 105753.png" alt="Step 3" width="250"/></td>
</tr>
<tr>
<td align="center"><b>Step 1 of 3</b><br/>Stack depth: 2</td>
<td align="center"><b>Step 2 of 3</b><br/>Stack depth: 3</td>
<td align="center"><b>Step 3 of 3</b><br/>Stack depth: 4</td>
</tr>
</table>

Demonstrasi visual bagaimana Android mengelola back stack saat navigasi antar screens.

---

### 5. Fragment Navigation dengan Bottom Bar

<table>
<tr>
<td><img src="doc/Screenshot 2025-12-25 105824.png" alt="Dashboard" width="250"/></td>
<td><img src="doc/Screenshot 2025-12-25 105906.png" alt="Messages" width="250"/></td>
<td><img src="doc/Screenshot 2025-12-25 105932.png" alt="Profile" width="250"/></td>
</tr>
<tr>
<td align="center"><b>Dashboard</b><br/>Welcome screen</td>
<td align="center"><b>Messages</b><br/>Message list</td>
<td align="center"><b>Profile</b><br/>User profile</td>
</tr>
</table>

<img src="doc/Screenshot 2025-12-25 110121.png" alt="Message Detail" width="300"/>

**Message Detail** - Detail screen yang dibuka dari message list.

---

## 🚀 Cara Menjalankan

### Prerequisites

- **Android Studio**: Hedgehog (2023.1.1) atau lebih baru
- **JDK**: Version 17 (required)
- **Android SDK**: API Level 36
- **Gradle**: 8.10

### Langkah-langkah

1. **Clone atau Download Project**
   ```bash
   git clone <repository-url>
   cd p4appnavigation_230104040055
   ```

2. **Buka di Android Studio**
   - File → Open
   - Pilih folder project

3. **Configure JDK 17**
   - File → Settings → Build, Execution, Deployment → Build Tools → Gradle
   - Gradle JDK → pilih JDK 17 (download jika belum ada)

4. **Sync Project**
   - File → Sync Project with Gradle Files
   - Tunggu sampai sync selesai

5. **Run Aplikasi**
   - Pilih device/emulator
   - Klik Run ▶️ atau tekan `Shift+F10`

---

## 🎨 Design Highlights

- **Color Scheme**: Purple theme (`#7C5FBD`)
- **UI Components**: Material Design 3
- **Layout**: Card-based dengan rounded corners
- **Typography**: Modern, clean, dan readable
- **Icons**: Material Icons Extended
- **Spacing**: Consistent 16dp padding system

---

## 📚 Konsep yang Dipelajari

### 1. Compose Navigation
- Single Activity Architecture
- Type-safe navigation arguments
- Back stack management dengan `NavController`
- Deep linking support

### 2. Screen Organization
- Modular screen components
- Reusable UI elements
- Shared composables
- Clean separation of concerns

### 3. Navigation Patterns
- **Explicit Navigation**: `navController.navigate(route)`
- **Data Passing**: Navigation arguments dengan type safety
- **Back Stack**: `popUpTo`, `launchSingleTop`
- **Bottom Navigation**: Fragment-style navigation dalam Compose

### 4. Modern Android Development
- Jetpack Compose UI
- Material Design 3
- Kotlin best practices
- MVVM-ready architecture

---

## 🛠️ Dependencies

```kotlin
// Core
androidx.core:core-ktx:1.13.1
androidx.lifecycle:lifecycle-runtime-ktx:2.8.7

// Compose
androidx.compose.material3
androidx.compose.ui
androidx.activity:activity-compose:1.9.3

// Navigation
androidx.navigation:navigation-compose:2.7.6

// Icons
androidx.compose.material:material-icons-extended:1.5.4
```

---

## 👨‍💻 Developer

**Nama**: Muhayat  
**Role**: Mobile Programming Lecturer  
**Institution**: Antasari University

---

## 📄 License

Project ini dibuat untuk keperluan praktikum dan edukasi.

---

## 🙏 Acknowledgments

- Material Design 3 untuk design system
- Jetpack Compose team untuk modern UI toolkit
- Android Developer Documentation

---

<div align="center">
  <b>Made with ❤️ for Mobile Programming Course</b>
  <br/>
  <i>Navio - Navigate with Style!</i>
</div>
