
import java.util.*;

class StudentResultManagement {

    static Scanner sc = new Scanner(System.in);

    static Student[] students = new Student[100];

    static int studentCount = 0;

    public static void main(String[] args) {

        int choice = 0;

        try {

            do {

                System.out.println("\n======================================");
                System.out.println("      STUDENT RESULT MANAGEMENT");
                System.out.println("======================================");

                System.out.println("1. Add Student Result");
                System.out.println("2. Calculate Percentage");
                System.out.println("3. Check Pass or Fail");
                System.out.println("4. Display All Students");
                System.out.println("5. Search Student");
                System.out.println("6. Exit");

                System.out.println("======================================");

                choice = readInt("Enter your choice: ");

                switch(choice) {

                    case 1:
                        addStudent();
                        break;

                    case 2:
                        calculatePercentage();
                        break;

                    case 3:
                        checkResult();
                        break;

                    case 4:
                        displayAllStudents();
                        break;

                    case 5:
                        searchStudent();
                        break;

                    case 6:
                        System.out.println("Thank you for using the application!");
                        break;

                    default:
                        System.out.println("Invalid choice! Try again.");

                }

            } while(choice != 6);

        }
        finally {

            sc.close();

            System.out.println("Application closed successfully.");

        }
    }


    // Read integer input safely

    static int readInt(String message) {

        while(true) {

            try {

                System.out.print(message);

                String input = sc.nextLine();

                return Integer.parseInt(input);

            }
            catch(NumberFormatException e) {

                System.out.println("Error: Please enter a valid integer!");

            }
            catch(Exception e) {

                System.out.println("Unexpected input error!");

            }
        }
    }


    // Add student details

    static void addStudent() {

        try {

            if(studentCount >= students.length) {

                System.out.println("Student storage is full!");
                return;

            }

            System.out.println("\n------ ADD STUDENT ------");

            System.out.print("Enter student name: ");
            String name = sc.nextLine().trim();

            if(name.isEmpty()) {

                System.out.println("Student name cannot be empty!");
                return;

            }

            int rollNo = readInt("Enter roll number: ");

            if(rollNo <= 0) {

                System.out.println("Roll number must be positive!");
                return;

            }

            checkDuplicateRollNo(rollNo);

            int[] marks = new int[5];

            String[] subjects = {
                "Java",
                "Python",
                "SQL",
                "Computer Networks",
                "Operating Systems"
            };

            System.out.println("\nEnter Subject Marks:");

            // Nested try-catch

            for(int i = 0; i < 5; i++) {

                while(true) {

                    try {

                        marks[i] = readInt(
                            "Enter " + subjects[i] + " marks: "
                        );

                        checkMarks(marks[i]);

                        break;

                    }
                    catch(InvalidMarksException e) {

                        System.out.println(e.getMessage());

                    }

                }

            }

            students[studentCount] =
                new Student(name, rollNo, marks);

            studentCount++;

            System.out.println("\nStudent added successfully!");

        }
        catch(DuplicateRollNumberException e) {

            System.out.println("Error: " + e.getMessage());

        }
        catch(Exception e) {

            System.out.println("Error: " + e.getMessage());

        }
        finally {

            System.out.println("Add student operation completed.");

        }
    }


    // Validate marks using throw and throws

    static void checkMarks(int marks)
            throws InvalidMarksException {

        if(marks < 0 || marks > 100) {

            throw new InvalidMarksException(
                "Marks must be between 0 and 100!"
            );

        }

    }


    // Check duplicate roll number

    static void checkDuplicateRollNo(int rollNo)
            throws DuplicateRollNumberException {

        for(int i = 0; i < studentCount; i++) {

            if(students[i].rollNo == rollNo) {

                throw new DuplicateRollNumberException(
                    "Roll number already exists!"
                );

            }

        }

    }


    // Calculate percentage

    static void calculatePercentage() {

        if(studentCount == 0) {

            System.out.println("No student records available!");
            return;

        }

        int rollNo = readInt("Enter roll number: ");

        Student s = findStudent(rollNo);

        if(s == null) {

            System.out.println("Student not found!");
            return;

        }

        int total = 0;

        for(int mark : s.marks) {

            total += mark;

        }

        double percentage = total / 5.0;

        System.out.println("\n------ RESULT ------");

        System.out.println("Student Name: " + s.name);
        System.out.println("Roll Number: " + s.rollNo);
        System.out.println("Total Marks: " + total + "/500");
        System.out.println("Percentage: " + percentage + "%");

    }


    // Check pass or fail

    static void checkResult() {

        if(studentCount == 0) {

            System.out.println("No student records available!");
            return;

        }

        int rollNo = readInt("Enter roll number: ");

        Student s = findStudent(rollNo);

        if(s == null) {

            System.out.println("Student not found!");
            return;

        }

        boolean pass = true;

        for(int mark : s.marks) {

            if(mark < 35) {

                pass = false;
                break;

            }

        }

        if(pass) {

            System.out.println("Result: PASS");

        }
        else {

            System.out.println("Result: FAIL");

        }

    }


    // Display all student records

    static void displayAllStudents() {

        if(studentCount == 0) {

            System.out.println("No student records available!");
            return;

        }

        System.out.println("\n------ ALL STUDENTS ------");

        for(int i = 0; i < studentCount; i++) {

            displayStudent(students[i]);

        }

    }


    // Search student by roll number

    static void searchStudent() {

        int rollNo = readInt("Enter roll number to search: ");

        Student s = findStudent(rollNo);

        if(s == null) {

            System.out.println("Student not found!");

        }
        else {

            displayStudent(s);

        }

    }


    // Find student

    static Student findStudent(int rollNo) {

        for(int i = 0; i < studentCount; i++) {

            if(students[i].rollNo == rollNo) {

                return students[i];

            }

        }

        return null;

    }


    // Display individual student details

    static void displayStudent(Student s) {

        int total = 0;

        boolean pass = true;

        System.out.println("\n------------------------------");

        System.out.println("Student Name: " + s.name);
        System.out.println("Roll Number: " + s.rollNo);

        String[] subjects = {
            "Java",
            "Python",
            "SQL",
            "Computer Networks",
            "Operating Systems"
        };

        for(int i = 0; i < 5; i++) {

            System.out.println(
                subjects[i] + ": " + s.marks[i]
            );

            total += s.marks[i];

            if(s.marks[i] < 35) {

                pass = false;

            }

        }

        double percentage = total / 5.0;

        System.out.println("Total: " + total + "/500");

        System.out.println("Percentage: " + percentage + "%");

        System.out.println("Result: " + (pass ? "PASS" : "FAIL"));

        System.out.println("------------------------------");

    }

}


// Student class

class Student {

    String name;

    int rollNo;

    int[] marks;

    Student(String name, int rollNo, int[] marks) {

        this.name = name;

        this.rollNo = rollNo;

        this.marks = marks;

    }

}


// Custom exception for invalid marks

class InvalidMarksException extends Exception {

    InvalidMarksException(String message) {

        super(message);

    }

}


// Custom exception for duplicate roll numbers

class DuplicateRollNumberException extends Exception {

    DuplicateRollNumberException(String message) {

        super(message);

    }

}
