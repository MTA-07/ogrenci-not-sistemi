# Student Grade Management System

A console-based Java application designed for teachers to record, manage, and evaluate student exam grades. Built with core Object-Oriented Programming (OOP) principles and dynamic collections.

## Features

- Add new students with first name, last name, unique student ID, and 3 exam grades.
- Prevent duplicate entries by checking existing student IDs before registration.
- Automatically calculate each student's grade average and pass/fail status (passing threshold: 50).
- List all registered students with their grades, calculated averages, and pass/fail statuses.
- Find and display the student with the highest grade average.
- Search for a specific student by student ID.
- Update an existing student's exam grades and recalculate their average and status immediately.

## Project Structure

```text
ogrenci-not-sistemi/
├── src/
│   ├── Main.java       # Application entry point, interactive menu, and user workflows
│   └── Ogrenci.java    # Student model class (data fields and grade calculations)
├── .gitignore
└── README.md
```

## Code Logic & Architecture

The application separates data representation from user interaction across two classes:

### 1. `Ogrenci.java` (Data Model & Encapsulation)
- **Fields & Constructor:** Stores `ad`, `soyad`, `numara`, and a fixed-size `double[]` array for 3 exam scores as `private` fields, initialized through a parameterized constructor.
- **Dynamic Calculations:** Instead of storing the average and pass/fail status as static variables, `ortalamaHesapla()` computes the mean via a `for-each` loop and `durumGetir()` evaluates the `>= 50` condition on demand. Whenever grades are updated via `setNotlar()`, the average and status automatically stay accurate.
- **Formatted Output:** `bilgileriYazdir()` uses `System.out.printf` to print aligned, readable summaries with 2-decimal precision for averages.

### 2. `Main.java` (Application Flow & Data Management)
- **Dynamic Storage:** Uses `ArrayList<Ogrenci>` to store an arbitrary number of students in memory.
- **Menu Loop:** Runs a `while` loop paired with a `switch-case` structure to route user selections to dedicated static methods (`ogrenciEkle`, `ogrencileriListele`, `enYuksekOrtalamaBul`, `numaraIleAra`, `notGuncelle`).
- **Reusable Helper Methods:**
  - `ogrenciBul(String numara)` iterates through the list using `.equals()` for String comparison. It is shared across duplicate-ID checks, search, and grade updates to avoid code repetition.
  - `notlariAl()` centralizes collecting 3 exam grades and clears the `Scanner` newline buffer (`scanner.nextLine()`) so subsequent text inputs are not skipped.
- **Safety Checks:** Guard clauses (`ogrenciler.isEmpty()`) prevent runtime errors when listing, searching, or finding the top student on an empty list.

## Java Concepts Covered

- Variables, Arrays (`double[]`), and Strings (`.equals()`)
- Conditionals (`if-else`, `switch-case`) and Loops (`while`, `for`, `for-each`)
- Classes, Constructors, Methods, and Encapsulation (`private` fields, getters/setters)
- Collections (`ArrayList`) and Console I/O (`Scanner`, `printf`)

## How to Run

1. Clone the repository:
   ```bash
   git clone [https://github.com/MTA-07/ogrenci-not-sistemi.git](https://github.com/MTA-07/ogrenci-not-sistemi.git)
   cd ogrenci-not-sistemi
   ```

2. Compile and run the application:
   ```bash
   javac src/*.java
   java -cp src Main
   ```