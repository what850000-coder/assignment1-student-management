# Assignment 1: Object-Oriented Student Management System

## A. Project Overview
This project is a simple Student Management System written in Java. It demonstrates core Object-Oriented Programming (OOP) concepts including:
- Classes, objects, and constructors.
- Encapsulation and data hiding using `private` access modifiers with getters and setters.
- Object composition (the `Course` class contains an array of `Student` objects).
- Working with arrays of objects and processing data using loops and conditionals.

## B. Class Descriptions
### 1. `Student` Class
- **Fields**: `name`, `id`, `major`, `gpa`, `credits`.
- **Constructor**: Accepts name, id, and major; initializes GPA to `0.0` and credits to `0`.
- **Key Methods**:
  - `addCredits(int c)`: Increases total credits.
  - `updateGPA(double newGPA)`: Updates the student's GPA.
  - `isHonors()`: Returns `true` if GPA is `3.5` or higher.
  - `toString()`: Returns formatted string representation of the student.

### 2. `Course` Class
- **Fields**: `courseName`, `instructor`, `students[]` (array of `Student` objects).
- **Constructor**: Accepts course name, instructor, and array capacity.
- **Key Methods**:
  - `addStudent(Student s, int index)`: Places a student into the array at a specific index.
  - `courseAverageGPA()`: Calculates the average GPA of all enrolled students.
  - `highestCreditStudent()`: Returns the student who has completed the most credits.
  - `toString()`: Returns course title, instructor, and capacity.

## C. Instructions to Compile and Run
Open your terminal inside the `src` directory and run:
```bash
javac *.java
java Main
```

## D. Screenshots

<img width="1307" height="773" alt="image" src="https://github.com/user-attachments/assets/f6864472-e4ef-49db-948b-3a1ec47f90bf" />


## E. Reflection Section
During this assignment, I practiced core Java OOP principles. Implementing encapsulation helped me understand how restricting direct field access ensures data integrity (for example, validating that GPA stays within valid bounds between 0.0 and 4.0).

The main challenge was handling potential null pointers when iterating through an array of objects that may not be fully populated, which I solved by adding null checks before reading student attributes. Composition between `Course` and `Student` made managing student data within courses straightforward and realistic.
