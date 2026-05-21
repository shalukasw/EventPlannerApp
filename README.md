# Event Planner App

## Overview
Event Planner App is an Android mobile application developed for SIT708 Task 4.1. The app allows users to create, view, update, and delete personal events such as work meetings, social activities, travel plans, study tasks, and appointments.

## Main Features
- Add a new event with title, category, location, date, and time
- View all upcoming events in a dashboard
- Events are automatically sorted by date and time
- Edit existing event details
- Delete events no longer required
- Local data persistence using Room Database
- Bottom Navigation Bar for switching between Event List and Add Event screens
- Fragment-based navigation using Jetpack Navigation Component
- Input validation for title and date
- Prevents users from selecting past dates
- Snackbar feedback for validation errors and delete confirmation

## Technologies Used
- Kotlin
- Android Studio
- Room Persistence Library
- KSP for Room annotation processing
- Jetpack Navigation Component
- Fragments
- LiveData
- ViewModel
- RecyclerView
- Material Components

## Project Structure
```text
app/src/main/java/com/example/eventplannerapp/
├── data
│   ├── Event.kt
│   ├── EventDao.kt
│   ├── EventDatabase.kt
│   └── EventRepository.kt
├── ui
│   ├── adapter
│   │   └── EventAdapter.kt
│   ├── fragment
│   │   ├── EventListFragment.kt
│   │   └── AddEventFragment.kt
│   └── viewmodel
│       └── EventViewModel.kt
└── MainActivity.kt
```

## How to Run
1. Open Android Studio.
2. Select **File > Open**.
3. Open the extracted project folder.
4. Let Gradle sync complete.
5. Run the app using an Android emulator or device.

## Notes
This project uses KSP instead of KAPT to support newer Android Studio and JDK 21 environments.
