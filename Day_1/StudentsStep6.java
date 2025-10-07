
import java.util.ArrayList;
import java.util.Scanner;

public class StudentsStep6 {

    // Class to store student information
    static class Student {
        String name;
        int day, month, year;
        String course;

        public Student(String name, int day, int month, int year, String course) {
            this.name = name;
            this.day = day;
            this.month = month;
            this.year = year;
            this.course = course;
        }
    }

    /**
     * Converts a numeric month to its textual representation.
     *
     * @param month the month number (1–12)
     * @return the name of the month in English
     */
    public static String convertMonthToText(int month) {
        String[] months = {
            "January", "February", "March", "April", "May", "June",
            "July", "August", "September", "October", "November", "December"
        };
        if (month >= 1 && month <= 12) {
            return months[month - 1];
        } else {
            return "Invalid Month";
        }
    }

    /**
     * Requests student information from the user and returns a Student object.
     *
     * @param scanner the Scanner object for input
     * @param index the student number (for display)
     * @return a Student object with the entered data
     */
    public static Student requestStudentInfo(Scanner scanner, int index) {
        System.out.println("Enter information for student " + (index + 1) + ":");

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Birth day: ");
        int day = Integer.parseInt(scanner.nextLine());

        System.out.print("Birth month (number): ");
        int month = Integer.parseInt(scanner.nextLine());

        System.out.print("Birth year: ");
        int year = Integer.parseInt(scanner.nextLine());

        System.out.print("Course: ");
        String course = scanner.nextLine();

        return new Student(name, day, month, year, course);
    }

    /**
     * Prints the list of students with formatted birth dates and course info.
     *
     * @param students the list of Student objects
     */
    public static void printStudentInfo(ArrayList<Student> students) {
        System.out.println("\nRegistered Students:");
        for (Student s : students) {
            String monthText = convertMonthToText(s.month);
            System.out.println(s.name + " - Born on " + s.day + " " + monthText + " " + s.year + " - Course: " + s.course);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.print("How many students would you like to register?\n>>> ");
        int count = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i < count; i++) {
            Student s = requestStudentInfo(scanner, i);
            students.add(s);
        }

        printStudentInfo(students);
    }
}
