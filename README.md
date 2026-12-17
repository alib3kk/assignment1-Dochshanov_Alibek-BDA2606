# Assignment 1: Object-Oriented Student Management System

## Project Overview
:)
This Java console program implements a student management system for Assignment 1. The goal is to store student records, group students inside a course, and calculate summary stats (average GPA, top GPA student, honors count, and total credits).

There are three source files in `src/`:
- `Student.java` - stores data for one student and checks updates to GPA, credits, and text fields.
- `Course.java` - holds a fixed-size array of `Student` objects and computes course stats.
- `Main.java` - creates 5 students, updates their GPAs and credits, adds them to a course, runs static array methods, and tests invalid input handling.

The program puts together Java basics (data types, `if` checks, `for` loops, arrays, static methods) and OOP concepts (`private` fields, constructors, getters/setters, and composition where `Course` contains `Student` objects).

## Class Descriptions

### Student
`Student` has five private fields: `String name`, `String id`, `String major`, `double gpa`, and `int credits`.

The constructor `Student(String name, String id, String major)` saves the student's info (using default values if a string is `null` or blank) and sets `gpa = 0.0` and `credits = 0`.

All five fields have getters and setters (`getName`/`setName`, `getId`/`setId`, `getMajor`/`setMajor`, `getGpa`/`setGpa`, `getCredits`/`setCredits`), rejecting blank strings and negative credits. Other methods:
- `addCredits(int c)` - adds positive credit values to `credits` and rejects zero or negative numbers.
- `updateGPA(double newGPA)` - sets `gpa` only if the value is between `0.0` and `4.0`.
- `isHonors()` - returns `true` if `gpa >= 3.5`.
- `toString()` - returns a single-line text summary of the student.

### Course
`Course` uses composition ("has-a" relationship): it stores enrolled students inside a private `Student[] students` array together with `String courseName` and `String instructor`.

The constructor `Course(String courseName, String instructor, int size)` sets the course name and instructor (with defaults for blank input) and creates `new Student[size]` (or size `0` if `size < 0`). Methods:
- `addStudent(Student s, int index)` - inserts a student into the array after checking `s != null` and array bounds.
- `courseAverageGPA()` - returns the average GPA across non-null students, or `0.0` if nobody is enrolled.
- `highestCreditStudent()` - returns the enrolled student with the highest credits, or `null` if the course is empty.
- `toString()` - prints the course name, instructor, `enrolled/capacity` count, and average GPA.

### Main
`Main.java` runs the demo and contains three static methods for processing a `Student[]` array:
- `getTopStudent(Student[] arr)` - returns the student with the highest GPA.
- `countHonors(Student[] arr)` - counts students where `isHonors()` is `true`.
- `totalCredits(Student[] arr)` - returns the sum of credits across all students in the array.

## Instructions to Compile and Run

From the root folder of the project:

```bash
cd src
javac *.java
java Main
```

## Screenshots

Console output showing all 5 students, course summary (5/6 seats taken), static array results, and validation checks:

![Program output](docs/screenshots/output.png)

## Reflection

Splitting the code into `Student`, `Course`, and `Main` makes it much easier to work with than keeping separate arrays of names, GPAs, and credits in one class. Making fields `private` and putting checks inside `updateGPA`, `addCredits`, and the setters means bad values like a GPA of `4.5` or `-5` credits are stopped inside `Student` before they can break calculations in `Course`.

The main problem to handle was empty slots in the `Student[]` array. In `Main`, the course size is `6` while only `5` students are added, so index `5` stays `null`. Checking `!= null` inside `courseAverageGPA()`, `highestCreditStudent()`, `toString()`, and the static methods in `Main` prevents a `NullPointerException`, and the index bounds check in `addStudent()` prevents `ArrayIndexOutOfBoundsException` on bad indices.
