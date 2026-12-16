# Assignment 1: Student Management System

## Project Overview

This is a Java console program for Assignment 1. It keeps track of students, puts them into a course, and calculates a few basic stats like average GPA, total credits, and how many students are on the honors list.

There are three files in `src/`:
- `Student.java` - data for one student and methods to update GPA or add credits.
- `Course.java` - a course with a fixed-size array of students and methods to get the average GPA and the student with the most credits.
- `Main.java` - creates 5 students, adds them to a course, prints the results, and runs static methods on the student array.

The assignment uses basic Java topics from class (loops, `if` checks, arrays, static methods) together with OOP concepts like `private` fields, constructors, getters/setters, and composition (`Course` holds `Student` objects).

## Class Descriptions

### Student
`Student` holds five private fields: `name`, `id`, `major`, `gpa`, and `credits`.

When a new object is created with `Student(String name, String id, String major)`, the constructor saves those three values and sets `gpa` to `0.0` and `credits` to `0`.

Getters and setters are included for all fields. `updateGPA(double newGPA)` only accepts values from `0.0` to `4.0`, and `addCredits(int c)` ignores `0` or negative numbers. There is also `isHonors()` which checks if `gpa >= 3.5`, and `toString()` to print a student's info in one line.

### Course
`Course` uses composition because it stores enrolled students inside a `Student[] students` array along with `courseName` and `instructor`.

The constructor `Course(String courseName, String instructor, int size)` creates the array with the given size (or size `0` if someone passes a negative number).
- `addStudent(Student s, int index)` puts a student into the array after checking that the student is not `null` and the index is valid.
- `courseAverageGPA()` goes through the array, skips empty `null` slots, and returns the average GPA.
- `highestCreditStudent()` finds and returns the student with the highest credits.
- `toString()` prints the course name, instructor, how many seats are taken, and the average GPA.

## How to Compile and Run

From the root folder of the project, run:

```bash
cd src
javac *.java
java Main
```

## Screenshots

![Program output](docs/screenshots/output.png)

## Reflection

At first it felt a bit weird splitting a small program into three separate classes instead of writing everything inside `Main`. Once I wrote `Course`, it made more sense because I could just call `students[i].getGpa()` and `students[i].getCredits()` without worrying about how `Student` stores them internally.

The main bug I ran into was `NullPointerException` when the `students` array wasn't completely full, so I had to add `!= null` checks in the loops and static methods. Keeping fields `private` and checking values inside `updateGPA` and `addCredits` also turned out to be useful, since invalid numbers like a negative credit count or a GPA over 4.0 get caught in one place.