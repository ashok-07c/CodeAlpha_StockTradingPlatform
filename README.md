# Stock Trading Platform

## Overview

The Stock Trading Platform is a console-based Java application that simulates a basic stock trading environment. Users can view market stocks, buy and sell shares, track portfolio performance, calculate profit/loss, and save portfolio data using file handling.

This project was developed as **Task 2** under the Java Programming Internship at CodeAlpha.

The project is designed to strengthen understanding of:

* Object-Oriented Programming (OOP)
* ArrayList
* File Handling
* Business Logic
* Java Fundamentals
* Real-world Application Development

---

# Features

✅ View Available Market Stocks
✅ Buy Stocks
✅ Sell Stocks
✅ Track Portfolio
✅ Calculate Total Investment
✅ Calculate Profit/Loss
✅ View Transaction History
✅ Save Portfolio Data to File
✅ Load Saved Portfolio Automatically

---

# Technologies Used

* Java
* OOP Concepts
* ArrayList
* File Handling
* Scanner Class

---

# Project Structure

```text
StockTradingPlatform/
│
└── src/
    │
    ├── Main.java
    ├── Stock.java
    ├── Portfolio.java
    ├── Transaction.java
    ├── Market.java
    ├── TradingService.java
    └── FileManager.java
```

---

# File Description

## Main.java

* Entry point of the application
* Displays menu
* Handles user input
* Controls application flow

## Stock.java

Represents market stock data:

* Stock Name
* Stock Price

## Portfolio.java

Stores purchased stock information:

* Stock Name
* Quantity
* Buy Price

## Transaction.java

Tracks buy and sell operations:

* Transaction Type
* Stock Name
* Quantity
* Price

## Market.java

Simulates stock market and stores available stocks.

## TradingService.java

Handles all business logic:

* Buy Stocks
* Sell Stocks
* Portfolio Management
* Profit/Loss Calculation
* Transaction History

## FileManager.java

Handles file operations:

* Save Portfolio
* Load Portfolio

---

# Functionalities

## Buy Stocks

Users can purchase shares from available market stocks.

## Sell Stocks

Users can sell owned shares from their portfolio.

## Portfolio Tracking

Displays:

* Owned Stocks
* Quantities
* Investment Details

## Profit/Loss Calculation

Calculates performance based on current market price and buy price.

## Transaction History

Displays all buy/sell transactions.

## File Handling

Portfolio data is stored in:

```text
portfolio.txt
```

Data automatically loads when program starts.

---

# Sample Menu

```text
===== STOCK TRADING PLATFORM =====

1. View Market Stocks
2. Buy Stock
3. View Portfolio
4. Sell Stock
5. View Profit/Loss
6. View Transactions
7. Save Portfolio
8. Exit
```

---

# How to Run the Project

## Step 1

Open terminal inside the `src` folder.

## Step 2

Compile all Java files.

```bash
javac *.java
```

## Step 3

Run the application.

```bash
java Main
```

---

# Sample Portfolio File

```text
TCS,5,3500.0
INFY,2,1500.0
```

---

# Concepts Learned

This project helped in understanding:

* Java OOP Concepts
* ArrayList Operations
* File Handling
* Business Logic Design
* Modular Programming
* Console Application Development
* Real-world Project Structure

---

# Future Improvements

* GUI Version using Swing or JavaFX
* Dynamic Stock Price Updates
* Database Integration
* Multiple User Accounts
* Login System
* Charts & Analytics
* Real-time Market Data APIs

---

# Internship Information

This project was developed as part of the Java Programming Internship offered by CodeAlpha.

---

# Author

Ashok Cherukuri
