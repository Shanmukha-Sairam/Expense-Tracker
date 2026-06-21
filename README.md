# 💰 Expense Tracker (Java CLI Application)

A simple yet powerful **Command-Line Expense Tracker** built in **Java** that helps you record, manage, search, and analyze your daily expenses. The application automatically saves your data to a file, making expense tracking persistent across sessions.

---

## ✨ Features

✅ Add new expenses with:

* Expense Name
* Cost
* Date

✅ View all recorded expenses

✅ Delete specific expense entries

✅ Search expenses by:

* Name
* Date
* Cost
* Date Range

✅ Calculate total expenditure

✅ Automatic file persistence

* Loads existing expense data on startup
* Creates a new file if it doesn't exist
* Saves all data automatically when exiting

---

## 📂 Data Storage

Expenses are stored in a CSV-like format:

```csv
Name,Cost,Date
Food,250,2026-06-20
Transport,100,2026-06-21
Movie,300,2026-06-22
```

The application automatically reads from and writes to the specified file.

---

## 🏗️ Project Structure

```text
Tracker.java
│
├── Expense
│   ├── cost
│   ├── Name
│   └── date
│
├── expenseTracker
│   ├── File Management
│   ├── Expense CRUD Operations
│   ├── Search Utilities
│   ├── Total Calculation
│   └── Menu System
│
└── Tracker (Main Class)
    └── Program Entry Point
```

---

## 🚀 Getting Started

### Prerequisites

* Java 8 or higher
* Terminal / Command Prompt

### Compile

```bash
javac Tracker.java
```

### Run

```bash
java Tracker
```

---

## 🎮 Usage

### Step 1

Enter the file name where expenses should be stored:

```text
expenses.txt
```

If the file exists, data is loaded automatically.

If it doesn't exist, a new file is created.

---

### Step 2

Choose an option from the menu:

```text
1. Insert an Expense
2. Display Expenses
3. Delete an Entry
4. Search
5. Total Expenditure
6. Exit
```

---

## 🔍 Search Capabilities

### Search by Name

```text
Food
```

### Search by Date

```text
2026-06-20
```

### Search by Cost

```text
500
```

### Search by Date Range

```text
Start: 2026-06-01
End:   2026-06-30
```

---

## 📸 Example Session

```text
Welcome To Expense Tracker!!!!

Enter File Name:
expenses.txt

1.Insert an expense

Expense Name:
Food

Cost:
250

Date:
2026-06-22

Expense Added Successfully!
```

---

## 🛠 Technologies Used

* Java
* Collections Framework (`ArrayList`)
* File Handling (`File`, `FileWriter`, `Scanner`)
* Java Time API (`LocalDate`)

---

## 📈 Future Improvements

* [ ] Expense categories
* [ ] Monthly reports
* [ ] Expense editing
* [ ] Sorting functionality
* [ ] CSV export/import support
* [ ] Budget tracking
* [ ] Graphical User Interface (GUI)
* [ ] Database integration

---

## 🎯 Learning Concepts Demonstrated

This project showcases:

* Object-Oriented Programming (OOP)
* Classes and Objects
* Lists and Collections
* File Handling
* Exception Handling
* Date Manipulation
* Menu-Driven Applications
* Data Persistence

---

## 🤝 Contributing

Feel free to fork the repository, improve the code, and submit a pull request.

---

## 📜 License

This project is open-source and available under the MIT License.

---

### ⭐ If you found this project useful, consider giving it a star!
