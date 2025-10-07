package Day_2;

import java.util.Scanner;

public class Linear_Search {

    /**
     * Searches for a number in an array using linear search.
     *
     * @param array the array of integers to search
     * @param target the number to find
     * @return the index of the number if found, or -1 if not found
     */
    public static int linearSearch(int[] array, int target) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] myArray = { 1, 92, 23, 404, 5, 1027 };

        System.out.print("Enter a number:\n>>> ");
        int number = scanner.nextInt();

        int position = linearSearch(myArray, number);

        if (position != -1) {
            System.out.println("The number is in position " + position);
        } else {
            System.out.println("The number was not found");
        }
        scanner.close();

    }
}
