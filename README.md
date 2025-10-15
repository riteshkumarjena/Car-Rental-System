# Car-Rental-System
🚗 Car Rental System
A simple, command-line based application built in Java that simulates the core functionalities of a car rental service. Users can view available cars, rent a vehicle, and return it.

Features
View Available Cars: Lists all cars in the fleet with their model, daily rate, and availability status.

Rent a Car: Allows a user to rent an available car by providing customer details and the number of rental days.

Return a Car: Allows a user to return a previously rented car using their unique Booking ID.

Receipt Generation: Automatically calculates the total cost and displays a receipt upon successful booking.

Object-Oriented Design: Utilizes principles like inheritance (Car, Sedan, SUV) and composition (RentalService uses Car and Booking objects).

Technologies Used
Java

Project Structure
The project is organized into several classes, each with a specific responsibility:

MainApp.java: The main entry point for the application. Handles user input and the main menu loop.

RentalService.java: The core service class that manages the fleet of cars and customer bookings.

Car.java: A base class for all vehicle types.

Sedan.java, SUV.java, Hatchback.java: Concrete car classes that inherit from Car.

Customer.java: A simple class to store customer information.

Booking.java: Represents a single rental transaction, generates a booking ID, and calculates the total amount.

How to Run
You will need the Java Development Kit (JDK) installed on your machine to compile and run this project.

Organize Files: Make sure your files are in the correct structure. The system package classes should be inside a system folder.

Car-Rental-System/
├── MainApp.java
└── system/
    ├── Booking.java
    ├── Car.java
    ├── Customer.java
    ├── Hatchback.java
    ├── RentalService.java
    ├── Sedan.java
    └── SUV.java
Open a Terminal: Navigate your command prompt or terminal to the root directory (Car-Rental-System/).

Compile the Code: Compile all the Java files using the following command:

Bash

javac MainApp.java system/*.java
Run the Application: Run the compiled main class:

Bash

java MainApp
Usage Example
Once the application is running, you will be greeted with the main menu.

===== CAR RENTAL SYSTEM =====
1. View available Cars
2. Rent a Car
3. Return a Car
4. Exit
Enter Your Choice: 2

Available Cars:
1. Model: Honda City | Rate/Day: ₹2500.0 | Available: Yes
2. Model: Toyota Rumion | Rate/Day: ₹4000.0 | Available: Yes
3. Model: Maruti Dzire | Rate/Day: ₹1800.0 | Available: Yes
Enter car number to rent: 1
Enter number of days: 5
Enter Customer name: Ritesh Kumar
Enter phone Number: 9876543210
Enter Id(like Aadhhar/Pan): A1B2C3D4E5

Booking Successfull Booking ID: BK...

============ RENTAL RECIEPT ==========
Booking ID : BK...
Customer: Ritesh Kumar | phone: 9876543210 | ID: A1B2C3D4E5
Car Model : Honda City
Days      : 5
Rate/Days : ₹2500.0
--------------------------------------
Total Bill : ₹12500.0
=======================================











Tools

