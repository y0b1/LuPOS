# LuPOS - Point of Sale Application

## Project Overview
LuPOS is a production-ready Android POS (Point of Sale) application optimized for tablet devices. Built with Kotlin, Jetpack Compose, Room Database, and MVVM architecture.

## Tech Stack
- **Language**: Kotlin
- **UI**: Jetpack Compose with Material Design 3
- **Architecture**: MVVM (Model-View-ViewModel)
- **Database**: Room (SQLite)
- **DI**: Hilt/Dagger
- **Build**: Gradle with Kotlin DSL
- **Min SDK**: 24 (Android 7.0) / **Target SDK**: 34 (Android 14)

## Project Structure
```
app/src/main/java/com/lupos/app/
├── data/
│   ├── database/
│   │   ├── entity/       # Room entities (Product, Employee, Transaction, etc.)
│   │   ├── dao/          # Data Access Objects
│   │   └── LuPOSDatabase.kt
│   ├── repository/       # Repository layer
│   └── model/            # UI/domain models
├── di/                   # Hilt dependency injection modules
├── ui/
│   ├── theme/            # Material 3 theme (Color, Type, Theme)
│   ├── navigation/       # App navigation graph
│   ├── components/       # Reusable UI components
│   └── screens/          # Feature screens
│       ├── dashboard/    # Analytics overview
│       ├── pos/          # Point of Sale interface
│       ├── inventory/    # Product & stock management
│       ├── employees/    # Staff management
│       ├── shifts/       # Cashier shift operations
│       ├── reports/      # Detailed analytics & export
│       ├── settings/     # App configuration
│       └── auth/         # Login/authentication
├── util/                 # Utilities (Excel export, date helpers)
├── LuPOSApplication.kt  # Application class
└── MainActivity.kt       # Single activity entry point
```

## Key Conventions
- All database entities are in `data/database/entity/`
- DAOs follow naming: `{Entity}Dao.kt`
- Repositories follow naming: `{Entity}Repository.kt`
- ViewModels follow naming: `{Feature}ViewModel.kt`
- Screens follow naming: `{Feature}Screen.kt`
- Use `Long` (epoch millis) for all timestamps
- Payment methods: "Cash", "Card", "Mobile", "Online", "Split"
- Employee roles: "Admin", "Manager", "Cashier"
- Transaction statuses: "Completed", "Voided", "Refunded"

## Building
- Debug: `./gradlew assembleDebug`
- Release: `./gradlew assembleRelease`
- Keystore is at `app/keystore/lupos-release.jks`

## Database
- Room database name: `lupos_database`
- Schema exports go to `app/schemas/`
- Database is pre-seeded with sample data via `DatabaseSeeder`
