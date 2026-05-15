# Namma Yantra

Namma Yantra is a modern Android application designed for equipment rental management. It facilitates a seamless connection between equipment owners and renters, focusing on ease of use and real-time communication.

## Features

- **User Authentication**: Secure phone-based authentication using Firebase.
- **Role-Based Experience**: Tailored interfaces for both Equipment Owners and Renters.
- **Equipment Management**: Owners can manage their fleet, while renters can browse available equipment.
- **Real-time Bookings**: Streamlined booking process with status tracking.
- **Location Integration**: Google Maps integration for equipment discovery.
- **Messaging**: Built-in communication between users.
- **AI Integration**: Gemini AI integration for smart features.

## Tech Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Architecture**: MVVM (Model-View-ViewModel) + Repository Pattern
- **Backend**: Firebase (Auth, Firestore, Messaging)
- **Dependency Injection**: Version Catalogs (libs.versions.toml)
- **Networking**: Coroutines & Flow
- **Other APIs**: Google Maps SDK, Gemini AI SDK

## Project Structure

```
app/src/main/java/com/ruthu/nammayantara/
├── data/
│   ├── model/         # Data classes representing entities
│   └── repository/    # Data access logic (Firebase Firestore)
├── ui/
│   ├── screens/       # Compose screens (UI Layer)
│   ├── theme/         # Design system (Colors, Typography, Theme)
│   └── viewmodel/     # Business logic and UI state management
├── service/           # Background services (FCM)
└── utils/             # Helper classes and Constants
```

## Getting Started

1. Clone the repository.
2. Add your `google-services.json` to the `app/` directory.
3. Configure your `MAPS_API_KEY` in `local.properties`.
4. Build and run using Android Studio.

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.
