import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {

    // Student Class
    static class Student {
        String name;
        double marks;

        Student(String name, double marks) {
            this.name = name;
            this.marks = marks;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.println("=================================");
        System.out.println("      STUDENT GRADE TRACKER");
        System.out.println("=================================");

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        double total = 0;
        double highest = Double.MIN_VALUE;
        double lowest = Double.MAX_VALUE;
        String highestStudent = "";
        String lowestStudent = "";

        for (int i = 1; i <= n; i++) {

            System.out.println("\nStudent " + i);

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            double marks;

            while (true) {
                System.out.print("Enter Marks (0-100): ");
                marks = sc.nextDouble();
                sc.nextLine();

                if (marks >= 0 && marks <= 100)
                    break;

                System.out.println("Invalid Marks! Enter between 0 and 100.");
            }

            students.add(new Student(name, marks));

            total += marks;

            if (marks > highest) {
                highest = marks;
                highestStudent = name;
            }

            if (marks < lowest) {
                lowest = marks;
                lowestStudent = name;
            }
        }

        double average = total / n;

        System.out.println("\n=================================");
        System.out.println("          STUDENT REPORT");
        System.out.println("=================================");

        System.out.printf("%-20s %-10s %-10s\n", "Name", "Marks", "Grade");

        for (Student s : students) {
            System.out.printf("%-20s %-10.2f %-10s\n",
                    s.name, s.marks, calculateGrade(s.marks));
        }

        System.out.println("---------------------------------");
        System.out.printf("Average Marks : %.2f\n", average);
        System.out.printf("Highest Marks : %.2f (%s)\n", highest, highestStudent);
        System.out.printf("Lowest Marks  : %.2f (%s)\n", lowest, lowestStudent);

        System.out.println("=================================");
        System.out.println("Program Completed Successfully.");

        sc.close();
    }

    // Grade Calculator
    public static String calculateGrade(double marks) {

        if (marks >= 90)
            return "A+";
        else if (marks >= 80)
            return "A";
        else if (marks >= 70)
            return "B";
        else if (marks >= 60)
            return "C";
        else if (marks >= 50)
            return "D";
        else
            return "F";
    }
}