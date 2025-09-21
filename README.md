# TripEase - Travel App

A Kotlin-based Android travel application with Firebase integration for discovering destinations, planning trips, and managing travel experiences.

## Features

- **Home**: Welcome screen with destination discovery
- **Search**: Find and explore travel destinations
- **My Trips**: Manage planned and completed trips
- **Profile**: User authentication and profile management

## Tech Stack

- **Language**: Kotlin
- **UI**: Material Design Components
- **Architecture**: MVVM with LiveData
- **Navigation**: Navigation Component
- **Backend**: Firebase (Authentication, Firestore, Storage)
- **Build System**: Gradle

## Project Structure

```
app/
├── src/main/
│   ├── java/com/tripease/app/
│   │   ├── MainActivity.kt
│   │   └── ui/
│   │       ├── home/
│   │       ├── search/
│   │       ├── trips/
│   │       └── profile/
│   ├── res/
│   │   ├── layout/
│   │   ├── menu/
│   │   ├── navigation/
│   │   ├── values/
│   │   └── drawable/
│   └── AndroidManifest.xml
└── build.gradle
```

## Setup Instructions

### 1. Firebase Configuration

**IMPORTANT**: You need to set up your own Firebase project:

1. Go to [Firebase Console](https://console.firebase.google.com/)
2. Create a new project named "TripEase" (or your preferred name)
3. Add an Android app with package name: `com.tripease.app`
4. Download the `google-services.json` file
5. Replace the placeholder `google-services.json` in the `app/` directory

### 2. Enable Firebase Services

In your Firebase project, enable:
- **Authentication** (Email/Password, Google Sign-In)
- **Cloud Firestore** (for storing trip data)
- **Cloud Storage** (for images and files)
- **Analytics** (optional)

### 3. Build and Run

1. Open the project in Android Studio
2. Sync the project with Gradle files
3. Connect an Android device or start an emulator
4. Run the app

## Dependencies

- AndroidX Core, AppCompat, Material Design
- Navigation Component
- Lifecycle (ViewModel, LiveData)
- Firebase BOM, Auth, Firestore, Storage, Analytics

## Permissions

The app requests the following permissions:
- Internet access
- Network state
- Location (fine and coarse)
- Camera
- Storage (read/write)

## Next Steps

This is a basic template. You can now:
1. Implement authentication flows
2. Add destination search functionality
3. Create trip planning features
4. Integrate maps and location services
5. Add image upload capabilities
6. Implement offline support

## Development Notes

- Minimum SDK: 24 (Android 7.0)
- Target SDK: 34 (Android 14)
- Kotlin version: 1.9.10
- Gradle version: 8.0

---

**Remember to replace the placeholder Firebase configuration with your actual project settings before running the app.**