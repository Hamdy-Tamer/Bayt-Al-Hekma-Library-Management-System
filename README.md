# Bayt Al Hekma Library Management System

A Java console application for **Bayt Al Hekma**, a small community library that lends books, magazines, and DVDs to students and teachers. Staff can see which items are available, who has borrowed what, whether a member may borrow another item, and the late fee when an item comes back.

The project is built with object-oriented programming: inheritance, abstraction, polymorphism, and encapsulation. Every action either completes fully or explains why it could not and **leaves all stored information unchanged**.

## Features

- Add books, magazines, and DVDs, each with its own catalogue ID
- Register students and teachers, each with a borrowing limit
- Borrow and return items, with the item tracking its current borrower by membership ID
- Late fee calculation based on the item type
- Display all items and all members at any time
- Input validation: letters in numeric fields, blank text, invalid grades, and unknown menu options never crash the program

## Requirements

- Java 17 or later
- No database, GUI, or external libraries

## Project Structure

```
.
├── Main.java            # Console menu (staff interface)
├── Library.java         # Storage and borrowing/returning rules
├── items/
│   ├── LibraryItem.java # Abstract parent of all items
│   ├── Book.java
│   ├── Magazine.java
│   └── DVD.java
├── people/
│   ├── Member.java      # Parent of all members
│   ├── Student.java
│   └── Teacher.java
├── README.md
└── TESTS.md
```

## How to Build and Run

From the project root:

```bash
javac Main.java Library.java items/*.java people/*.java
java Main
```

## Menu

| Option | Operation |
|--------|-----------|
| 1 | Add item (Book, Magazine, or DVD) |
| 2 | Register member (Student or Teacher) |
| 3 | Display items |
| 4 | Display members |
| 5 | Borrow item |
| 6 | Return item |
| 0 | Exit |

The menu is shown again after every action until option 0 is chosen.

## Classes

| Class | Role |
|-------|------|
| `LibraryItem` | Abstract parent. Stores ID, title, type name, daily late fee, and borrower ID (`0` = available). Provides `isAvailable()`, `borrowBy()`, `returnBy()`, `calculateLateFee()`, and `getSummary()`. |
| `Book` | Extra field: author. Late fee EGP 0.50 per day. |
| `Magazine` | Extra field: issue number. Late fee EGP 0.25 per day. |
| `DVD` | Extra field: duration in minutes. Late fee EGP 1.00 per day. |
| `Member` | Parent of all members. Stores ID, name, type name, borrowing limit, and held count. Provides `canBorrow()`, `addBorrowed()`, `removeBorrowed()`, and `getSummary()`. |
| `Student` | Extra field: grade (1 to 12). May hold up to **3** items. |
| `Teacher` | Extra field: department. May hold up to **5** items. |
| `Library` | Holds two arrays (10 items, 10 members) and enforces every rule that involves both an item and a member. |
| `Main` | Reads staff input, validates it, and calls `Library`. Contains no borrowing rules. |

## Rules

- IDs must be positive and unique within items and within members.
- Each array holds at most 10 records.
- An item can be held by only one member at a time.
- A member cannot borrow once their held count reaches their limit (Student 3, Teacher 5).
- A return is accepted only if the member currently holds that item and the late days are not negative.
- A member's held count always matches the number of items showing that member's ID as borrower.
- A failed action prints a reason and changes nothing.

## Late Fees

`fee = days late × daily rate`

| Item | Rate per day | Example |
|------|--------------|---------|
| Book | EGP 0.50 | 6 days late = EGP 3.00 |
| Magazine | EGP 0.25 | 4 days late = EGP 1.00 |
| DVD | EGP 1.00 | 10 days late = EGP 10.00 |

Returning on time costs EGP 0.00. The program only displays the fee; it does not track debts or payments.

## Example Walkthrough

1. Register Student **Sara** (ID 101, grade 9) and Teacher **Omar** (ID 102, department Science).
2. Add Book **201**, Magazine **202**, and DVD **203**.
3. Sara borrows Book 201. The book shows borrower 101 and Sara shows `1/3`.
4. Omar tries to return Book 201. It is refused and both records stay unchanged.
5. Sara returns Book 201 six days late. The book becomes available, Sara shows `0/3`, and the program displays `EGP 3.00`.

## Design Notes

- **Encapsulation:** an item's ID and borrower ID, and a member's ID and held count, are private with read-only getters. Only the owning class changes its own state.
- **Where the rules live:** `Library` enforces the rules that involve both an item and a member. Each item and member guards only its own state.
- **Inheritance and polymorphism:** `getSummary()` is written once in the parent and calls the child's `getExtraDetail()`, so every item and member type is displayed the same way.
- **Validation:** `Main` checks input before creating objects, and constructors reject invalid values as a second line of defence.
