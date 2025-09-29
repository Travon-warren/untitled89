/**
 * Student class with inner GradeBook class
 * Demonstrates how inner classes can access outer class private fields
 */
public class Student {
    // Private fields for the Student class
    private String name;
    private int studentID;
    private double GPA;

    // Constructor that takes name and studentID parameters
    public Student(String name, int studentID) {
        this.name = name;
        this.studentID = studentID;
        this.GPA = 0.0;
    }

    // Method to display student information
    public void displayInfo() {
        System.out.println("Student Name: " + name);
        System.out.println("Student ID: " + studentID);
        System.out.println("Current GPA: " + GPA);
    }

    // Method to create a new GradeBook instance
    public GradeBook createGradeBook() {
        return new GradeBook();
    }

    /**
     * Inner GradeBook class - can access all outer Student class members
     * This demonstrates the power of inner classes for tight coupling
     */
    class GradeBook {
        // Private fields for the GradeBook class
        private double[] grades;  // Array to store up to 5 grades
        private int gradeCount;   // Track how many grades have been added

        // Constructor for GradeBook
        public GradeBook() {
            grades = new double[5];
            gradeCount = 0;
        }

        // Method to add a grade
        public void addGrade(double grade) {
            if (gradeCount < 5) {
                grades[gradeCount] = grade;
                gradeCount++;
                System.out.println("Grade added successfully.");
            } else {
                System.out.println("GradeBook is full! Cannot add more grades.");
            }
        }

        // Method to calculate GPA
        public void calculateGPA() {
            if (gradeCount == 0) {
                System.out.println("No grades available to calculate GPA.");
                return;
            }

            double sum = 0.0;
            for (int i = 0; i < gradeCount; i++) {
                sum += grades[i];
            }
            double calculatedAverage = sum / gradeCount;
            Student.this.GPA = calculatedAverage;
            System.out.println("GPA calculated and updated to: " + Student.this.GPA);
        }

        // Method to display grades
        public void displayGrades() {
            System.out.println("Grades for student: " + Student.this.name);
            if (gradeCount == 0) {
                System.out.println("No grades have been added.");
            } else {
                for (int i = 0; i < gradeCount; i++) {
                    System.out.println("Grade " + (i + 1) + ": " + grades[i]);
                }
            }
            System.out.println("Current GPA: " + Student.this.GPA);
        }
    }
}
