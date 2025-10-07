package Day_2;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentsStep7 {
    
    static class Student {
        String firstName;
        String lastName;
        int day, month, year;
        String course;

        public Student(String firstName, String lastName, int day, int month, int year, String course) {
            this.firstName = firstName;
            this.lastName = lastName;
            this.day = day;
            this.month = month;
            this.year = year;
            this.course = course;
        }

        public String getFullName() {
            return firstName + " " + lastName;
        }
    }

    public static String convertMonthToText(int month) {
        String[] months = {
            "January", "February", "March", "April", "May", "June",
            "July", "August", "September", "October", "November", "December"
        };
        return (month >= 1 && month <= 12) ? months[month - 1] : "Invalid Month";
    }

    public static Student requestStudentInfo(Scanner scanner, int index) {
        System.out.println("Enter information for student " + (index + 1) + ":");

        System.out.print("First name: ");
        String firstName = scanner.nextLine();

        System.out.print("Last name: ");
        String lastName = scanner.nextLine();

        System.out.print("Birthday - Day: ");
        int day = Integer.parseInt(scanner.nextLine());

        System.out.print("Birthday - Month (number): ");
        int month = Integer.parseInt(scanner.nextLine());

        System.out.print("Birthday - Year: ");
        int year = Integer.parseInt(scanner.nextLine());

        System.out.print("Course registered: ");
        String course = scanner.nextLine();

        return new Student(firstName, lastName, day, month, year, course);
    }

    public static void printStudentInfo(ArrayList<Student> students) {
        System.out.println("\nRegistered Students:");
        for (Student s : students) {
            String monthText = convertMonthToText(s.month);
            System.out.println(s.firstName + " " + s.lastName +
                " born the " + s.day + " of " + monthText + " " + s.year +
                ". Registered to " + s.course);
        }
    }

    public static void searchStudent(ArrayList<Student> students, Scanner scanner) {
        System.out.print("Enter the student name:\n>>> ");
        String nameToSearch = scanner.nextLine().trim();

        boolean found = false;
        for (Student s : students) {
            if (s.getFullName().equalsIgnoreCase(nameToSearch)) {
                String monthText = convertMonthToText(s.month);
                System.out.println("\nStudent:");
                System.out.println(s.firstName + " " + s.lastName +
                    " born the " + s.day + " of " + monthText + " " + s.year +
                    ". Registered to " + s.course);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found.");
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

        System.out.print("\nDo you want to (a) see the list of students or (b) search for one student?\n>>> ");
        String choice = scanner.nextLine().trim().toLowerCase();

        if (choice.equals("a")) {
            printStudentInfo(students);
        } else if (choice.equals("b")) {
            searchStudent(students, scanner);
        } else {
            System.out.println("Invalid choice.");
        }
    }
}
