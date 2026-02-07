# LuPOS - Point of Sale System

A production-ready Android POS (Point of Sale) application optimized for tablet devices, designed for Philippine businesses.

## Features

### Point of Sale
- Touch-friendly product grid with category filtering
- Shopping cart with quantity adjustment
- Multi-payment support (Cash, Card, Mobile, Online)
- Automatic change calculation for cash payments
- Receipt generation with VAT breakdown
- Transaction history with search

### Inventory Management
- Product catalog with categories and SKU tracking
- Raw materials and finished goods separation
- Stock level tracking with low-stock alerts
- Stock adjustment with audit trail
- Supplier database management
- Recipe/BOM support for ingredient deduction

### Employee Management
- Employee database with role-based access (Admin, Manager, Cashier)
- PIN-based authentication
- Time clock system (Clock In/Out)
- Attendance tracking and reporting

### Shift Management
- Cashier shift start/end with opening cash
- X-Reading: Real-time mid-shift sales snapshot
- Z-Reading: End-of-day register reconciliation with variance reporting
- Cash expense recording with categories
- Shift history and reporting

### Analytics & Reporting
- Real-time dashboard with key metrics
- Sales reports by date range (daily/weekly/monthly/yearly)
- Payment method breakdown with visual indicators
- Top-selling products analysis
- Export to XLSX (Excel) format

### Settings
- Business information configuration
- VAT rate setting (default 12% Philippine VAT)
- Receipt customization
- Dark/Light theme toggle
- Database backup
- Currency: Philippine Peso (PHP)

## Tech Stack

| Component | Technology |
|-----------|-----------|
| Language | Kotlin |
| UI | Jetpack Compose + Material Design 3 |
| Architecture | MVVM |
| Database | Room (SQLite) |
| DI | Hilt/Dagger |
| Build | Gradle Kotlin DSL |
| Excel Export | Apache POI |
| Min SDK | 24 (Android 7.0) |
| Target SDK | 34 (Android 14) |

## Project Structure

```
app/src/main/java/com/lupos/app/
├── data/
│   ├── database/
│   │   ├── entity/     # Room entities (10 tables)
│   │   ├── dao/        # Data Access Objects
│   │   ├── LuPOSDatabase.kt
│   │   └── DatabaseSeeder.kt
│   ├── repository/     # Repository layer
│   └── model/          # Domain models
├── di/                 # Hilt DI modules
├── ui/
│   ├── theme/          # Material 3 theme
│   ├── navigation/     # Navigation Rail
│   ├── components/     # Shared components
│   └── screens/        # Feature screens (7 modules)
└── util/               # Utilities
```

## Building

### Prerequisites
- Android Studio Hedgehog (2023.1.1) or newer
- JDK 17
- Android SDK 34

### Debug Build
```bash
./gradlew assembleDebug
```

### Release Build (Signed APK)
```bash
./gradlew assembleRelease
```

The signed APK will be at: `app/build/outputs/apk/release/app-release.apk`

### Keystore
The release keystore is at `app/keystore/lupos-release.jks`
- Alias: `lupos`
- Store Password: `LuPOS2024!`
- Key Password: `LuPOS2024!`

> **Important:** Change these credentials before production deployment.

## Default Login PINs

| Role | PIN | Name |
|------|-----|------|
| Admin | 1234 | Admin User |
| Manager | 5678 | Maria Santos |
| Cashier | 1111 | Juan Dela Cruz |
| Cashier | 2222 | Ana Reyes |
| Cashier | 3333 | Pedro Garcia |

## Database Schema

10 tables: Products, Employees, Transactions, TransactionItems, Attendance, Shifts, Suppliers, PurchaseOrders, PurchaseOrderItems, Recipes, Expenses

## Currency

All monetary values use **Philippine Peso (PHP)** with the **₱** symbol. VAT is set to **12%** (standard Philippine VAT) by default and is calculated as inclusive VAT.

## Tablet Optimization

- Navigation Rail for tablet-friendly side navigation
- Two-pane layouts (POS screen: products + cart)
- Touch-friendly buttons (minimum 48dp touch targets)
- Responsive grids adapting to screen size
- Landscape and portrait support

## License

Proprietary - All rights reserved.