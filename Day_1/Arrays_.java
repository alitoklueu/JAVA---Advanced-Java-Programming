import java.util.Scanner;

public class Arrays_ {
    /**
     * Finds the maximum number in an array of integers.
     *
     * @param numbers the array of integers
     * @return the largest integer in the array
     */
    public static int findMaximum(int[] numbers) {
        int max = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }
        return max;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] userNumbers = new int[5];

        // Collect 5 integers from the user
        for (int i = 0; i < 5; i++) {
            System.out.print("Number " + (i + 1) + ":\n>>> ");
            userNumbers[i] = scanner.nextInt();
        }

        // Find and display the maximum
        int max = findMaximum(userNumbers);
        System.out.println("The maximum is " + max);

        scanner.close();
    }
}
