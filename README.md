# 🏦 Banking Console App
 
A command-line Bank Account Management System built in Java, demonstrating core Object-Oriented Programming principles including inheritance, encapsulation, and polymorphism — with robust exception handling and input validation.
 
---
 
## ✨ Features
 
- Open **Savings** or **Checking** accounts
- Deposit and withdraw funds
- Automatic **interest calculation**
- Savings account **withdrawal limit** (max 3 per cycle)
- Checking account **overdraft support**
- Full **transaction history** per account
- Graceful error handling with custom exceptions
- Input validation on all user entries
 
---
 
## 🗂️ Project Structure
 
```
banking-console-app/
│
├── BankApp.java                          # Entry point — main menu
│
├── models/
│   ├── Account.java                      # Abstract base class
│   ├── SavingsAccount.java               # Extends Account
│   └── CheckingAccount.java              # Extends Account
│
├── exceptions/
│   ├── InsufficientFundsException.java   # Custom checked exception
│   └── InvalidAccountException.java      # Custom checked exception
│
├── manager/
│   └── AccountManager.java               # Manages all accounts
│
└── utils/
    └── InputValidator.java               # Handles all user input safely
```
 
---
 
## 🚀 How to Run
 
**Prerequisites:** Java 11 or higher
 
```bash
# 1. Clone the repository
git clone https://github.com/Techvian/banking-console-app.git
 
# 2. Navigate into the project
cd banking-console-app
 
# 3. Create output folder
mkdir -p out
 
# 4. Compile
javac -d out exceptions/*.java models/*.java manager/*.java utils/*.java BankApp.java
 
# 5. Run
java -cp out BankApp
```
 
---
 
## 🖥️ Demo
 
```
  ╔══════════════════════════════════════════╗
  ║     JAVA BANK MANAGEMENT SYSTEM          ║
  ║     Demonstrating Core OOP Principles    ║
  ╚══════════════════════════════════════════╝
 
  ──────────────────────────────────────────
  1.  Open new account
  2.  Deposit funds
  3.  Withdraw funds
  4.  View account details
  5.  View all accounts
  6.  Apply interest
  7.  Exit
  ──────────────────────────────────────────
```
 
---
 
## 🧠 OOP Concepts Demonstrated
 
| Concept | Where |
|---|---|
| **Abstraction** | `Account.java` — abstract class with abstract methods |
| **Inheritance** | `SavingsAccount` and `CheckingAccount` extend `Account` |
| **Encapsulation** | Private fields with controlled access via getters |
| **Polymorphism** | Overridden `withdraw()` and `calculateInterest()` per account type |
 
---
 
## ⚠️ Exception Handling
 
| Exception | Triggered When |
|---|---|
| `InsufficientFundsException` | Withdrawal exceeds available balance |
| `InvalidAccountException` | Account number not found |
| `IllegalArgumentException` | Negative or zero amount entered |
| `IllegalStateException` | Savings withdrawal limit exceeded |
 
---
 
## 🛠️ Built With
 
- **Java** — Core language
- **OOP** — Classes, Inheritance, Encapsulation, Polymorphism
- **Java Collections** — `HashMap`, `ArrayList`
- **java.time** — Transaction timestamps
 
---
 
## 📄 License
 
This project is licensed under the [MIT License](LICENSE).
 