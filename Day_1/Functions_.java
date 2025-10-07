import java.util.Scanner;

public class Functions_ {
// Step 1: Function to calculate area
    public static int calculateArea(int width, int height) {
        return width * height;
    }

    // Step 2: Main program
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ask user for width
        System.out.print("Rectangle width:\n>>> ");
        int width = scanner.nextInt();

        // Ask user for height
        System.out.print("Rectangle height:\n>>> ");
        int height = scanner.nextInt();

        // Calculate and display area
        int area = calculateArea(width, height);
        System.out.println("The area of the rectangle is " + area + ".");

        scanner.close();
    }
}
