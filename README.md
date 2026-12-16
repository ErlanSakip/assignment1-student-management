# Assignment 1: Object-Oriented Student Management System

**Author:** Yerlan Sakipkereyev
**Language:** Java

## A. Project Overview

This project is a small console program that manages students and a course. It has three classes:

| Class | Purpose |
|-------|---------|
| `Student` | Stores information about one student (name, ID, major, GPA, credits) |
| `Course` | Stores a course name, instructor and an array of `Student` objects |
| `Main` | Driver program that creates objects, changes their data and prints results |

The goal of the assignment was to practice the basics of Java and OOP. The project uses:

- **Data types and variables** – `String`, `int`, `double`, `boolean`
- **Conditions** – checking for invalid GPA, negative credits, wrong array index, honors status
- **Loops** – `for` and for-each loops to go through arrays of students
- **Arrays** – an array of 6 `Student` objects in `Main`, and a `Student[]` inside `Course`
- **Classes, objects, constructors and methods**
- **Encapsulation** – all fields are `private` and only changed through getters/setters
- **Composition** – a `Course` contains `Student` objects
- **Static methods** – `getTopStudent`, `countHonors`, `totalCredits`

## B. Class Descriptions

### Student

**Fields (all private):**

- `name` – full name
- `id` – student ID
- `major` – academic program
- `gpa` – current GPA (0.0 – 4.0)
- `credits` – total earned credits

**Constructor:** `Student(String name, String id, String major)` – sets the name, ID and major. GPA starts at `0.0` and credits start at `0`.

**Methods:**

- Getters and setters for every field. Setters check the values – an empty name/ID/major, a GPA outside 0.0–4.0, or negative credits throw an `IllegalArgumentException`.
- `addCredits(int c)` – adds credits to the total (only positive numbers are accepted).
- `updateGPA(double newGPA)` – sets a new GPA (uses the same check as `setGpa`).
- `isHonors()` – returns `true` if GPA ≥ 3.5.
- `toString()` – returns all student information in one line.

### Course

**Fields (all private):**

- `courseName` – name of the course
- `instructor` – instructor name
- `students[]` – array of `Student` objects

**Constructor:** `Course(String courseName, String instructor, int size)` – creates the course and an empty array of the given size.

**Methods:**

- `addStudent(Student s, int index)` – puts a student into the array at the given position. It prints an error and returns `false` if the index is out of range, the position is already taken, or the student is `null`.
- `courseAverageGPA()` – average GPA of all enrolled students (empty slots are skipped).
- `highestCreditStudent()` – returns the student with the most credits.
- `toString()` – course summary with every position in the array.
- Extra: `getEnrolledCount()`, `getCapacity()`, and `getStudents()` which returns a copy of the array, so the real array can't be changed from outside.

**Composition:** `Course` *has* students – the `Student` objects are stored inside the course's array. The course uses only the public methods of `Student` (`getGpa()`, `getCredits()`, `toString()`), it never touches private fields directly.

### Main

1. Creates an array of 6 students and prints them.
2. Updates their GPAs and credits and prints them again.
3. Shows error handling (GPA 4.7, negative credits, empty name).
4. Creates a course with 5 places, adds students, tries wrong inserts, prints the course, the highest-credit student and the average GPA.
5. Runs the array processing methods:
   - `Student getTopStudent(Student[] arr)` – student with the highest GPA
   - `int countHonors(Student[] arr)` – number of honors students
   - `int totalCredits(Student[] arr)` – sum of all credits

## C. Instructions to Compile and Run

Requirements: JDK 8 or newer.

```bash
git clone https://github.com/ErlanSakip/assignment1-student-management.git
cd assignment1-student-management/src
javac *.java
java Main
```

## D. Screenshots

**Creating students, updating GPA/credits and error handling:**

![Output part 1](docs/screenshots/output_part1.svg)

**Course, highest-credit student, average GPA and array processing:**

![Output part 2](docs/screenshots/output_part2.svg)

Results from the run:

- Course average GPA: **3.43**
- Highest credit student in the course: **Nurlan Zhakupov** (76 credits)
- Top student by GPA: **Aigerim Tulegen** (3.88)
- Honors students: **3**
- Total credits of all 6 students: **321**

## E. Reflection

During this assignment I practiced how to design classes and connect them together. I understood better how constructors set the starting state of an object, why fields should be private, and how getters and setters control what values can get into an object. Working with an array of objects inside another class helped me understand composition – the `Course` doesn't need to know how `Student` stores its data, it just calls its methods. I also used static methods to process the array, which showed the difference between methods that belong to an object and methods that belong to the class.

The main challenges were handling invalid data and empty positions in the array. At first, `courseAverageGPA()` divided by the array length, which gave a wrong result when some places were empty, so I changed it to count only real students. I also had to decide what to do with a wrong index – I chose to print an error and return `false` instead of crashing the program. The biggest benefit of encapsulation I saw is that a student can never get a GPA like 4.7 or negative credits, because every change goes through a method that checks it. This makes the code safer and easier to change later, since the rest of the program depends only on the public methods.
