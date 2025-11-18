// Student Grade Calculator - StudentGradeCalculator.java
// This program calculates the total marks, average, and final grade for a student based on three subjects.
// It adheres strictly to procedural programming principles: sequence, selection, and iteration.

import java.util.Scanner;

public class StudentGradeCalculator {

    // Function to validate if a mark is within the valid range (0-100)
    // Uses a while loop for iteration (input validation)
    public static int getValidMark(Scanner scanner, String subjectName) {
        int mark = -1;
        // Iteration: while loop for input validation
        while (mark < 0 || mark > 100) {
            System.out.print("Enter mark for " + subjectName + " (0-100): ");
            // Sequence: reading input
            if (scanner.hasNextInt()) {
                mark = scanner.nextInt();
                if (mark < 0 || mark > 100) {
                    System.out.println("Invalid mark. Please enter a value between 0 and 100.");
                }
            } else {
                System.out.println("Invalid input. Please enter a whole number.");
                scanner.next(); // consume the invalid input
            }
        }
        return mark;
    }

    // Function to determine the final grade based on the average mark
    // Uses selection: if-else if-else
    public static char calculateGrade(double average) {
        // Selection: if-else if-else structure
        if (average >= 80) {
            return 'A';
        } else if (average >= 70) {
            return 'B';
        } else if (average >= 60) {
            return 'C';
        } else if (average >= 50) {
            return 'D';
        } else {
            return 'F';
        }
    }

    public static void main(String[] args) {
        // Sequence: variable declaration and initialization
        Scanner scanner = new Scanner(System.in);
        String studentName;
        String studentID;
        String courseName;
        int mark1, mark2, mark3;
        int totalMarks;
        double averageMark;
        char finalGrade;

        System.out.println("--- Student Grade Calculator Program ---");

        // Sequence: input collection
        System.out.print("Enter Student Name: ");
        studentName = scanner.nextLine();

        System.out.print("Enter Student ID: ");
        studentID = scanner.nextLine();

        System.out.print("Enter Course Name: ");
        courseName = scanner.nextLine();

        System.out.println("\n--- Enter Subject Marks (0-100) ---");

        // Sequence and Iteration (via function call)
        mark1 = getValidMark(scanner, "Subject 1");
        mark2 = getValidMark(scanner, "Subject 2");
        mark3 = getValidMark(scanner, "Subject 3");

        // Sequence: calculation
        totalMarks = mark1 + mark2 + mark3;
        averageMark = (double) totalMarks / 3;
        
        // Sequence and Selection (via function call)
        finalGrade = calculateGrade(averageMark);

        // Sequence: output summary
        System.out.println("\n--- Final Summary Report ---");
        System.out.println("Student Name: " + studentName);
        System.out.println("Student ID: " + studentID);
        System.out.println("Course: " + courseName);
        System.out.println("---------------------------------");
        System.out.printf("Subject 1 Mark: %d\n", mark1);
        System.out.printf("Subject 2 Mark: %d\n", mark2);
        System.out.printf("Subject 3 Mark: %d\n", mark3);
        System.out.println("---------------------------------");
        System.out.printf("Total Marks: %d\n", totalMarks);
        System.out.printf("Average Mark: %.2f\n", averageMark);
        System.out.printf("Final Grade: %c\n", finalGrade);
        System.out.println("---------------------------------");

        scanner.close();
    }
}
