import java.util.Scanner;

public class Procedures_ {

    // Step 1: Procedure to print multiplication table
    public static void printTable(int number) {
        for (int i = 1; i <= 10; i++) {
            System.out.println(number + " x " + i + " = " + (number * i));
        }
    }

    // Step 2: Main program
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ask user for a number
        System.out.print("Enter a number:\n>>> ");
        int number = scanner.nextInt();

        // Call the procedure
        printTable(number);

        scanner.close();
    }
}
