# 🏧 ATM Simulation System (Java)

Project Description

The **ATM Simulation System** is a console-based Java application that mimics the basic functionalities of a real Automated Teller Machine (ATM). It allows users to securely log in and perform banking operations such as checking balance, depositing money, withdrawing funds, transferring money, and viewing transaction history.

 Features

* 🔐 User Authentication (User ID & PIN)
* 💰 Check Account Balance
* 📥 Deposit Money
* 📤 Withdraw Money
* 🔄 Transfer Money between accounts
* 📜 Transaction History tracking
* 🔁 Real-time balance updates after every transaction


 Project Structure

```
ATM Simulation System
│
├── Main.java
├── ATM.java
├── ATMOperations.java
└── UserAccount.java
```


## 🛠️ Technologies Used

* Java (Core Java)
* OOP Concepts (Classes, Objects, Encapsulation)
* Java Collections (ArrayList)
* Console-based Interface

---

## ▶️ How to Run the Project

1. Clone or Download the Project
2. Open in VS Code or any IDE
3. Compile the Java Files

```bash
javac *.java
```

4. Run the Application

```bash
java Main
```

---

## 🔑 Default Login Credentials

| User   | User ID | PIN  | Balance |
| ------ | ------- | ---- | ------- |
| User 1 | user123 | 1234 | ₹10000  |
| User 2 | user456 | 5678 | ₹5000   |

👉 Use **user123 / 1234** to login
👉 User 2 is used for transfer functionality

---

## Functionalities Explained

### 🔐 Login

User must enter valid User ID and PIN to access the system.

### 💰 Balance Inquiry

Displays the current account balance.

### 📥 Deposit

Allows user to add money to their account.

### 📤 Withdraw

Allows user to withdraw money (if sufficient balance exists).

### 🔄 Transfer

Transfers money from one account to another.

### 📜 Transaction History

Displays all transactions performed during the session.

---

## ⚠️ Notes

* This is a **console-based simulation**, not connected to a real bank.
* Data is **not stored permanently** (resets every time you run the program).
* Ensure all `.java` files are in the same folder before compiling.

---

## 🔮 Future Enhancements

* GUI using Java Swing or JavaFX
* Database integration (MySQL)
* Multiple user login system
* Mini statement with date & time
* PIN change functionality

---

## 👩‍💻 Author

Developed as a Java mini project for learning and practice.

---

## 📄 License

This project is for educational purposes only.
