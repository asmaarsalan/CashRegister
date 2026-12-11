# 🧾 Cash Register – Android Application

An Android cash register application developed using **Kotlin and Jetpack Compose**, following the **MVVM architecture** with ViewModel and Repository patterns.

## 📱 Project Overview

The Cash Register application simulates a basic point-of-sale system. It allows users to process purchases, calculate totals, manage product inventory and review purchase history.

The application includes separate cashier and manager functionality, with navigation between multiple screens.

## ✨ Features

### Cashier Operations
- Display available products with their prices and stock quantities.
- Select products and enter purchase quantities using an interactive number keypad.
- Calculate purchase totals automatically.
- Validate product selection and quantity before completing a purchase.
- Display error messages when the requested quantity exceeds available stock.
- Update inventory automatically after a successful purchase.
- Reset the purchase interface for the next transaction.

### Manager Panel
- Access a separate Manager Panel from the main screen.
- View purchase history.
- Review individual purchase details, including product, quantity, price and purchase date.
- Restock products by adding quantities to existing inventory.
- Validate restocking inputs and display appropriate error messages.

### Additional Functionality
- Multiple-screen navigation using Navigation Controller.
- Support for portrait and landscape orientations.
- Reactive UI updates using ViewModel.

## 🛠️ Technologies Used

- Kotlin
- Android Studio
- Jetpack Compose
- ViewModel
- Repository Pattern
- MVVM Architecture
- Navigation Compose

## 🏗️ Architecture

The application follows the Model-View-ViewModel (MVVM) architecture.

- **Model:** Represents product and purchase data.
- **View:** Built using Jetpack Compose.
- **ViewModel:** Manages UI state and application logic.
- **Repository:** Stores and manages application data in memory.

## 🎓 Project Background

Developed as part of Android Application Development coursework to practise modern Android development, application architecture, UI state management, navigation and input validation.

## 📸 App Screenshots

| Cashier Home | Manager Panel |
|---|---|
| ![Cashier Home](Homescreen.png) | ![Manager Panel](manager%20panel.png) |

| Restock Inventory | Purchase Details |
|---|---|
| ![Restock](Restock%20screen.png) | ![Purchase Details](Purchase%20details.png) |

### Purchase History

![Purchase History](purchase%20history.png)

## 👩‍💻 Developer

**Asma Arsalan**

GitHub: https://github.com/asmaarsalan
