# Assignment 1: Object-Oriented Student Management System

## A. Project Overview
This console program manages students and a course. Its goal is to apply Java fundamentals and object-oriented programming in one small system.

| Class | Purpose |
|---|---|
| `Student` | Stores one student's data and protects it from invalid values |
| `Course` | Holds an array of students and calculates course statistics |
| `Main` | Driver program: creates objects and processes the student array |

How the learned topics are used:
- **Data types and variables:** `String`, `int`, `double`, `boolean`
- **Conditions:** data validation and the honors check
- **Loops and arrays:** processing `Student[]`
- **Encapsulation:** private fields with getters and setters
- **Abstraction:** callers use methods such as `courseAverageGPA()` without knowing how they work inside
- **Composition:** a `Course` has `Student` objects

## B. Class Descriptions

### Student
**Fields (all private):** `name`, `id`, `major`, `gpa`, `credits`.

**Constructor:** `Student(name, id, major)` sets `gpa = 0.0` and `credits = 0`.

| Method | Description |
|---|---|
| getters / setters | Read and change fields; setters reject invalid data |
| `addCredits(int c)` | Adds a positive number of credits |
| `updateGPA(double newGPA)` | Sets GPA in the range 0.0 to 4.0 |
| `isHonors()` | `true` if GPA is 3.5 or higher |
| `toString()` | Text representation of the student |

### Course
**Fields (all private):** `courseName`, `instructor`, `students[]`.

**Constructor:** `Course(courseName, instructor, size)` creates an array of the given size.

| Method | Description |
|---|---|
| `addStudent(Student s, int index)` | Inserts a student; rejects `null`, a wrong index or a taken position |
| `courseAverageGPA()` | Average GPA, ignoring empty positions |
| `highestCreditStudent()` | Student with the most credits (`null` if the course is empty) |
| `toString()` | Course summary |

**Composition relationship:** `Course` contains an array of `Student` references ("has-a"). The students are created outside the course and can exist without it, so in strict UML terms this form of composition is called *aggregation*.

### UML Diagram
```mermaid
classDiagram
    class Student {
        -String name
        -String id
        -String major
        -double gpa
        -int credits
        +addCredits(int c) void
        +updateGPA(double newGPA) void
        +isHonors() boolean
        +toString() String
    }
    class Course {
        -String courseName
        -String instructor
        -Student[] students
        +addStudent(Student s, int index) void
        +courseAverageGPA() double
        +highestCreditStudent() Student
        +toString() String
    }
    Course o-- "0..*" Student
```

## C. Instructions to Compile and Run
Requires JDK 11 or newer.

```bash
cd src
javac *.java
java Main
```

## D. Screenshots
![Program output](docs/screenshots/screen1.jpg)

## E. Reflection
This assignment helped me to strengthen my understanding of classes, objects, constructors and arrays of objects. I gained practical experience in setting up a Java project in IntelliJ IDEA and organising the source files correctly. One of the difficulties I encountered was placing the classes in the `src` folder, as the program could not be run until the project structure was correct.

The work also demonstrated the importance of encapsulation. Since all fields are declared private, their values can only be changed through methods that validate the input. As a result, invalid data such as a GPA of 5.0 or negative credits is rejected. Dividing the program into the `Student`, `Course` and `Main` classes made the code clearer and easier to maintain.
