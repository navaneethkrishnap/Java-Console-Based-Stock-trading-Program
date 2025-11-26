# 📦 Java-Console-Based-Stock-trading-Program

This is a **console-based stock trading simulation application** implemented in pure Java. Users can:

- Register and manage account details
- Buy and sell stocks
- View transaction history
- Manage portfolio holdings
- Check account balances

It demonstrates the use of:

- **DAO Pattern** for database access
- **Builder Pattern** for model creation
- **Transaction Management** with JDBC
- **Secure password hashing** using BCrypt
- **Clean modular architecture** separating UI, Service, DAO, and Model layers

---

## Tree hierarchy
```
StockTradingApp/
│
├─ model/
│   ├─ Users.java
│   ├─ Orders.java
│   ├─ OrderStocks.java
│   ├─ OrderDetails.java
│   ├─ Stocks.java
│   ├─ TransactionLog.java
│   ├─ Portfolio.java
│   └─ PortfolioHoldings.java
│
├─ dao/
│   ├─ UsersDAO.java
│   ├─ OrdersDAO.java
│   ├─ OrderStocksDAO.java
│   ├─ StocksDAO.java
│   ├─ PortfolioDAO.java
│   ├─ TransactionLogDAO.java
│   └─ PortfolioHoldingsDAO.java
│
├─ service/
│   ├─ Buy.java
│   ├─ Sell.java
│   └─ TradeResult.java
│
├─ Ui/
│   ├─ TradeServices.java
│   ├─ UserInterface.java
│   ├─ ChangeDetails.java
│   ├─ PortfolioUi.java
│   ├─ Transactions.java
│   ├─ StocksUI.java
│   └─ Funds.java
│
├─ util/
│   ├─ DBConnection.java
│   ├─ PasswordHasher.java
│   ├─ ConsoleScanner.java
│   └─ ModeConfig.java
│
├─ Main.java
└─ README.md

```
---
## Key Features

1. User Account Management
   - Change personal details (name, age, email, username, password)
   - View account balance

2. Trading Operations
   - Buy shares
   - Sell shares
   - User Orders and successful Transactions logged for history

3. Portfolio Management
   - View holdings
   - Track average purchase price

4. Transaction History
   - View buy-only, sell-only, or all transactions
   - View all orders (Cancelled and Executed)

5. Security
   - Passwords are hashed with BCrypt
   - Proper validation for input and database operations

---

## Technologies Used
- Java 17+
- JDBC API for database connection and queries
- PostgreSQL or MySQL(can be configured via environment variables)
- BCrypt for simple password hashing
- Console-based UI (Scanner input)

---

# 📦 StockTradingApp – Project Structure Documentation

This document explains the purpose of each package and class inside the project.

## 📁 model — Data Models (Represents Database Tables)

These classes map directly to database tables and hold application data.

- `Users.java` — Stores user information such as username, password, and account balance.
- `Orders.java` — Represents a basic buy/sell order created by a user.
- `OrderStocks.java` — Holds stock items associated with a particular order.
- `OrderDetails.java` — Not a table representation but helper class designed to hold data from `Orders.java` & `OrderStocks.java` objects to display data.
- `Stocks.java` — Represents stock data like stock ID, name, and current price.
- `TransactionLog.java` — Stores records of completed transactions for history/audit.
- `Portfolio.java` — Represents a user's unique portfolio id.
- `PortfolioHoldings.java` — Represents the individual and overall stocks a user currently owns.

---

## 📁 dao — Data Access Layer (Handles Database Operations)

DAO classes communicate with the database and perform CRUD operations.

- `UsersDAO.java` — Handles user-related DB operations (register, login, update).
- `OrdersDAO.java` — Creates and retrieves user orders and also stores failed orders.
- `OrderStocksDAO.java` — Saves and fetches individual order stock items (only successful orders are saved).
- `StocksDAO.java` — Retrieves stock list, prices, and stock metadata.
- `PortfolioDAO.java` — Manages user's unique portfolio id that is required for `PortfolioHoldingsDAO.java`.
- `TransactionLogDAO.java` — Stores successful transaction history entries.
- `PortfolioHoldingsDAO.java` — Manages stock holdings inside a user's portfolio.

---

## 📁 service — Business Logic Layer

Contains the core trading logic. UI does not directly talk to the database; it interacts through services.

- `Buy.java` — Contains the logic to execute a buy order (balance check, DB updates).
- `Sell.java` — Contains logic for sell order(check stock holdings, DB updates).
- `TradeResult.java` — designed to display results of the order to the user.

---

## 📁 Ui — Console User Interface

Handles user interactions, menus, and displaying information.

- `TradeServices.java` — Provides options related to buying/selling and order actions.
- `UserInterface.java` — Main UI controller that manages overall menu navigation.
- `ChangeDetails.java` — Allows users to update their profile/account details.
- `PortfolioUi.java` — Displays portfolio summary and holdings.
- `Transactions.java` — Displays transaction history and order logs.
- `StocksUI.java` — Displays available stocks and their current prices.
- `Funds.java` — Manages user fund operations (add funds, withdraw, check balance).

---

## 📁 util — Utility & Helper Classes

General utilities reused throughout the application.

- `DBConnection.java` — Manages connection to the PostgreSQL (or any JDBC) database.
- `PasswordHasher.java` — Provides secure password hashing and verification using BCrypt.
- `ConsoleScanner.java` — Centralized `Scanner` instance to avoid duplicates.
- `ModeConfig.java` — Global configuration file (e.g., developer mode flag).

---

## 📄 Main.java — Application Entry Point

The starting point of the application.
Initializes required components and launches the user interface.

---

## Setup Instructions

1. Clone the repository:
   ```git clone https://github.com/navaneethkrishnap/Java-Console-Based-Stock-trading-Program```

2. Set up environment variables for DB connection in your IDE:
   ```
      Note: You must set up your own PostgreSQL database and download the PostgreSQL JDBC driver (JAR file).
      Make sure to add this JAR file to your IDE as an external library.
      You may also use any other relational database of your choice, provided you update the connection settings and include the appropriate JDBC driver.
   ```

      Must set environment variables for a safe connection
   ```
      DB_URL → JDBC URL of your database
      DB_USER → Database username
      DB_PASS → Database password
   ```

      Go to your IDE (Configurations).
      Select your main class configuration.
      In the Environment Variables section add:
 ```
      DB_URL=jdbc:postgres://localhost:5432/your_database_name
      DB_USER=your_username
      DB_PASS=your_password
  ```

3. Create the database schema (tables for Users, Orders, OrderStocks, Portfolio, PortfolioHoldings, TransactionLog).
   ```
       PostgreSQL Stock Trading Database Setup Script

       SCHEMA CREATION


    -- Users Table
          CREATE TABLE IF NOT EXISTS public.users (
          user_id SERIAL PRIMARY KEY,
          username VARCHAR(50) NOT NULL,
          userpassword VARCHAR(100) NOT NULL,
          email VARCHAR(100) UNIQUE NOT NULL,
          balance NUMERIC(12,2) DEFAULT 0,
          firstname VARCHAR(30) NOT NULL DEFAULT '',
          lastname VARCHAR(40) NOT NULL DEFAULT '',
          age INT CHECK (age > 0)
          );

    -- Stocks Table
          CREATE TABLE IF NOT EXISTS public.stocks (
              stock_id SERIAL PRIMARY KEY,
              symbol VARCHAR(12) UNIQUE NOT NULL,
              company_name VARCHAR(100),
              price NUMERIC(10,2)
          );

    -- Orders Table
          CREATE TABLE IF NOT EXISTS public.orders (
              order_id SERIAL PRIMARY KEY,
              user_id INT REFERENCES users(user_id),
              order_placement_time TIMESTAMPTZ DEFAULT now(),
              order_status VARCHAR(20) CHECK (order_status IN ('PENDING','EXECUTED','CANCELLED')),
              total_amount NUMERIC(12,2)
          );

    -- Order Stocks Table
          CREATE TABLE IF NOT EXISTS public.order_stocks (
              order_id INT REFERENCES orders(order_id),
              stock_id INT REFERENCES stocks(stock_id),
              order_type VARCHAR(10) CHECK (order_type IN ('BUY','SELL')),
              quantity INT CHECK (quantity > 0),
              price_at_order NUMERIC(10,2),
              total_amount NUMERIC(12,2)
          );

    -- Portfolio Table
          CREATE TABLE IF NOT EXISTS public.portfolio (
              portfolio_id SERIAL PRIMARY KEY,
              user_id INT UNIQUE REFERENCES users(user_id)
          );

    -- Portfolio Holdings Table
          CREATE TABLE IF NOT EXISTS public.portfolio_holdings (
              portfolio_id INT NOT NULL REFERENCES portfolio(portfolio_id),
              stock_id INT NOT NULL REFERENCES stocks(stock_id),
              quantity_owned INT NOT NULL,
              average_price DOUBLE PRECISION NOT NULL,
              PRIMARY KEY (portfolio_id, stock_id)
          );

    -- Transaction Log Table
          CREATE TABLE IF NOT EXISTS public.transaction_log (
              transaction_id SERIAL PRIMARY KEY,
              user_id INT REFERENCES users(user_id),
              stock_id INT REFERENCES stocks(stock_id),
              order_id INT REFERENCES orders(order_id),
              transaction_type VARCHAR(10),
              quantity INT,
              price_at_transaction NUMERIC(10,2),
              transaction_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
              total_amount DOUBLE PRECISION GENERATED ALWAYS AS (quantity * price_at_transaction) STORED
          );
   ```

4. Compile and run the code

5. Developer mode can be enabled by setting it to boolean value `true` in `util/ModeConfig.java` class for debugging.



