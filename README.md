# Pet Care Management System

A desktop **Pet Care Management System** built in **Java** and **Java Swing** following Object-Oriented Programming (OOP) principles and a clean layered package architecture (`main`, `model`, `service`, `ui`).

---

## Student & Course Information

- **Project Title:** Pet Care Management System
- **Student Name:** Nahida Zaman Tisha
- **Student ID:** [ENTER YOUR STUDENT ID]
- **University:** Daffodil International University
- **Department:** Software Engineering
- **Course Title:** Object Oriented Programming Lab
- **Course Code:** [ENTER COURSE CODE]
- **Semester:** [ENTER SEMESTER]
- **Section:** [ENTER SECTION]
- **Submitted To:** [ENTER TEACHER'S NAME]
- **Submission Type:** Lab Final Project
- **GitHub Repository:** https://github.com/codexbytisha/Pet-Care-Management-System

---

## Project Overview

The **Pet Care Management System** replaces manual paper/spreadsheet clinic records with an organized, interactive Java Swing desktop application. It enables clinic staff to register pet owners, manage pet profiles linked to valid owners, schedule and track veterinary appointments, and maintain vaccination records with due-date validation.

---

## Key Features

- **Live Summary Dashboard:** Displays real-time totals for Owners, Pets, Appointments, and Vaccination Records alongside recent appointments and vaccination tables.
- **Owner Management:** Add, search, update, and delete pet owners with duplicate ID prevention and email/phone format validation.
- **Pet Management:** Register pets linked to valid Owner IDs, search, update, and delete records with numeric age validation.
- **Appointment Management:** Schedule veterinary appointments (default status: `Pending`), validate pet/owner existence, date (`YYYY-MM-DD`) and time formats, and update statuses (`Pending`, `Completed`, `Cancelled`).
- **Vaccination Management:** Record pet vaccinations and next due dates with validation ensuring the pet exists and the due date is not before the vaccination date.
- **Interactive UI:** Left navigation sidebar, custom vector icons, color-coded status badges, row-click form population, confirmation dialogs on deletion, and `JOptionPane` feedback.

---

## Technologies Used

- **Language:** Java (Core Java / Java SE)
- **GUI Framework:** Java Swing & AWT (`JFrame`, `JPanel`, `JTable`, `DefaultTableModel`, `JComboBox`, `JOptionPane`)
- **Layouts:** `BorderLayout`, `GridLayout`, `FlowLayout`, `BoxLayout`, `CardLayout`
- **Data Storage:** In-memory `java.util.ArrayList`
- **Event Handling:** `ActionListener` with Lambda Expressions & `ListSelectionListener`
- **IDE Compatibility:** Eclipse IDE & IntelliJ IDEA

---

## Project Structure

```text
Pet_Care_Management_System_Submission/
│
├── PetCareManagementSystem/
│   └── src/
│       ├── main/
│       │   └── Main.java
│       ├── model/
│       │   ├── Person.java
│       │   ├── Owner.java
│       │   ├── Pet.java
│       │   ├── Appointment.java
│       │   └── Vaccination.java
│       ├── service/
│       │   ├── OwnerService.java
│       │   ├── PetService.java
│       │   ├── AppointmentService.java
│       │   └── VaccinationService.java
│       └── ui/
│           └── PetCareManagementGUI.java
│
├── screenshots/
├── documentation/
├── README.md
└── .gitignore
```

---

## OOP Concepts Demonstrated

1. **Encapsulation:** All model fields (`name`, `phone`, `email`, `petId`, `status`, etc.) are `private` with public getters and setters.
2. **Abstraction:** `Person` is an `abstract` class defining common attributes and the abstract method `displayDetails()`.
3. **Inheritance:** `Owner` extends `Person` and initializes parent fields via `super(...)`.
4. **Polymorphism & Method Overriding:** `Owner` overrides `displayDetails()` using `@Override`.
5. **Constructors:** Parameterized constructors initialize every model object cleanly (including `Appointment` defaulting status to `"Pending"`).
6. **Collections (`ArrayList`):** Each service class manages records dynamically in memory using `ArrayList<T>`.

---

## Setup and Execution Instructions

### Option 1: Run in Eclipse IDE
1. Open **Eclipse IDE**.
2. Go to **File → Open Projects from File System...** (or **Import → General → Existing Projects into Workspace**).
3. Select the `PetCareManagementSystem` folder and click **Finish**.
4. Right-click `src/main/Main.java` → **Run As → Java Application**.

### Option 2: Run in IntelliJ IDEA
1. Open **IntelliJ IDEA** → **File → Open...** → select `PetCareManagementSystem`.
2. Ensure `src` is marked as **Sources Root** and a JDK is configured.
3. Open `src/main/Main.java` and click **Run 'Main.main()'**.

### Option 3: Compile & Run via Terminal / Command Prompt
```bash
cd PetCareManagementSystem
mkdir bin
javac -d bin src/model/*.java src/service/*.java src/ui/*.java src/main/*.java
java -cp bin main.Main
```

---

## Application Screenshots

| Dashboard | Owner Management |
| :---: | :---: |
| ![Dashboard](screenshots/dashboard.png) | ![Owner Management](screenshots/owner-management.png) |

| Pet Management | Appointment Management |
| :---: | :---: |
| ![Pet Management](screenshots/pet-management.png) | ![Appointment Management](screenshots/appointment-management.png) |

| Vaccination Management | Successful Record Insertion |
| :---: | :---: |
| ![Vaccination Management](screenshots/vaccination-management.png) | ![Add Record Success](screenshots/add-record-success.png) |

| Search Functionality |
| :---: |
| ![Search Result](screenshots/search-result.png) |
