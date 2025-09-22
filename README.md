# Transportation Service System

This is a Java-based application simulating a transportation service system, supporting various vehicle types, user management, travel initiation, cargo loading, insurance handling, and monthly reporting. The system models interactions between users, vehicles, and services, including financial transactions and accident handling.

## Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Prerequisites](#prerequisites)
- [Installation](#installation)
- [Usage](#usage)
- [File Structure](#file-structure)

## Overview

The Transportation Service System is designed to manage a fleet of vehicles, including passenger cars, motorcycles, and trucks, to facilitate passenger transfers and cargo transport. It includes features for tracking user travels, calculating costs, handling insurance claims, and generating monthly reports. The system uses object-oriented principles with inheritance and polymorphism to manage different vehicle types and their functionalities.

## Features

- **Vehicle Management**: Supports multiple vehicle types (`PassengerCar`, `MotorWithChest`, `MotorWithoutChest`, `CityTruck`, `OutCityTruck`, `PickupTruck`) with specific load capacities and functionalities.
- **User Management**: Tracks users with their location, phone number, and travel history. Identifies high-travel users for discounts.
- **Travel Initiation**: Initiates travel for users, calculates costs based on distance, and applies discounts for frequent travelers.
- **Cargo Loading**: Manages cargo loading with weight and price validation for supported vehicles.
- **Insurance Handling**: Processes accident claims and insurance payouts for insured vehicles within a one-year validity period.
- **Financial Transactions**: Manages deposits and payments through a `BankAccount` class for users and the system.
- **Monthly Reporting**: Generates reports summarizing total travels, passenger travels, load travels, and high-travel users for a specified month.
- **Closest Car Finder**: Finds the nearest available vehicle to a user based on Euclidean distance.

## Prerequisites

- Java Development Kit (JDK) 8 or higher
- A Java IDE (e.g., IntelliJ IDEA, Eclipse) or a text editor with command-line compilation tools
- Git (for cloning the repository)

## Installation

1. **Clone the Repository**:

   ```bash
   git clone https://github.com/<your-username>/<your-repo-name>.git
   cd <your-repo-name>
   ```

2. **Compile the Code**:
   Ensure all Java files are in the same directory, then compile them:

   ```bash
   javac *.java
   ```

3. **Run the Application**:
   Execute the main class:
   ```bash
   java Main
   ```

## Usage

The `Main.java` file contains a sample execution flow to demonstrate the system's functionality. Key operations include:

- Creating users and vehicles.
- Adding available vehicles to the service.
- Finding the closest vehicle to a user.
- Loading cargo into vehicles.
- Initiating passenger or cargo travels.
- Handling insurance claims for accidents.
- Generating monthly reports.
- Checking the system bank account balance.

To customize, modify the `Main.java` file or create new test scenarios by instantiating objects and calling methods from the `Service` class.

Example output (from `Main.java`):

```
Closest car to abbas: Toyota
Load successfully loaded into Honda
abbas is traveling in Toyota
Travel initiated in Toyota for abbas
Travel cost for abbas: 14142.135623730952
abbas travels in
2023,7,11 11:12
Travel initiated in Honda for akbar
Travel cost for akbar: 14142.135623730952
akbar travels in
2023,7,20 11:12
Monthly Report for July
Number of Travels: 2
Number of Travels with Load: 1
Number of Passenger Travels: 1
Number of High Travel Users: 0
System Bank Account Balance: 25456.844092789283
```

## File Structure

```
transportation-service/
├── BankAccount.java        # Manages financial transactions
├── Car.java                # Abstract class for vehicles
├── CityTruck.java          # City truck vehicle type
├── DateTime.java           # Date and time management
├── Insurance.java          # Insurance handling for vehicles
├── Load.java               # Cargo management
├── Main.java               # Main application entry point
├── MotorWithChest.java     # Motorcycle with chest vehicle type
├── MotorWithoutChest.java  # Motorcycle without chest vehicle type
├── OutCityTruck.java       # Intercity truck vehicle type
├── PassengerCar.java       # Passenger car vehicle type
├── PickupTruck.java        # Pickup truck vehicle type
├── Service.java            # Core service logic
├── Travel.java             # Travel management
├── User.java               # User management
└── README.md               # Project documentation
```
