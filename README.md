This project is a Java-based Student Record Management System designed to demonstrate core object-oriented programming concepts such as inheritance, abstraction, interfaces, exception handling, file handling, multithreading, and the Java Collections Framework. The system is fully console-based and allows users to add, search, delete, view, update, and sort student records. It uses persistent storage through a text file so that records remain available even after restarting the application. All Java files are placed in a single folder, and no packages are used, ensuring easy execution in VS Code or any standard Java environment.

Class and Method Overview

1. Person.java

The Person class is an abstract base class representing a generic person. It contains two protected attributes: name and email. These fields are inherited by the Student class. This class includes two constructors—one default and one parameterized. It also defines an abstract method displayInfo(), which forces all subclasses to provide their own implementation for displaying personal information. Additionally, getter methods are included for retrieving the name and email.

2. Student.java

The Student class extends the Person class and represents an individual student within the system. In addition to the inherited fields, this class defines attributes: rollNo, course, marks, and grade. It includes methods to input student details from user input, calculate grades based on marks, and display complete details about the student. A toString() method is implemented to convert a student’s data into a comma-separated string for saving to a file. The static method fromString() converts a saved line of text back into a Student object. The class overrides displayInfo() from Person and provides getter methods for roll number and marks.

3. RecordActions.java

RecordActions is an interface that defines the core operations required for managing student records. These methods include: adding a student, deleting a student, searching for a student, updating a student’s details, and viewing all students. The StudentManager class implements this interface.

4. StudentNotFoundException.java

This class defines a custom exception that extends Java’s built-in Exception class. It is used to handle cases where a requested student cannot be found, such as during search or delete operations. It contains a constructor that accepts a custom error message.

5. Loader.java

The Loader class implements the Runnable interface and is used to simulate a loading animation during operations such as adding, deleting, or updating records. When executed, its run() method prints a message followed by three dots with half-second intervals, creating a realistic loading effect.

6. StudentManager.java

The StudentManager class is the core logic handler of the application. It manages all student records using both a List and a Map. The List (studentList) stores student objects in the order they were added, while the Map (studentMap) stores students using their roll number as the key, allowing fast validation and lookup.

This class loads existing student data from a file at startup through the loadFromFile() method. The addStudent() method validates duplicate roll numbers and uses the Loader thread to simulate processing time. The deleteStudent() method removes a student by name after verifying that the student exists. The searchStudent() method searches for a student by name and throws a custom exception if not found. The updateStudent() method replaces an existing student’s data. The viewAllStudents() method uses iteration to display all records cleanly. The sortByMarks() method sorts students in descending order based on marks using a custom comparator. Finally, the saveToFile() method writes all records to a text file for long-term storage.

7. Main.java

The Main class provides the menu-driven user interface. It continuously prompts the user to choose actions such as adding a student, viewing all students, searching, deleting, sorting, or saving and exiting. It interacts with the StudentManager class for all backend operations. This class serves as the program’s entry point and is the file you run to start the entire application.

Features Implemented

The system allows adding new students with full input validation. It prevents duplicate roll numbers and ensures all data entered is properly formatted. The user can search for a student by name, and if the student exists, their details are displayed. The user can delete a student by name, and the system confirms the deletion. All student records can be viewed at any time using a clean printed list. Sorting is supported through a marks-based descending order sort. Records are automatically loaded from a file at startup, and the “Save and Exit” option writes all records to a file named students.txt. Multithreading is used to simulate loading behavior, making the program feel more interactive and realistic