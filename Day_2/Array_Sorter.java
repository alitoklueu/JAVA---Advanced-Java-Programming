package Day_2;

public class Array_Sorter {

    /**
     * Sorts an array of integers using Bubble Sort algorithm.
     *
     * @param array the array to sort
     */
    public static void bubbleSort(int[] array) {
        int n = array.length;
        boolean swapped;

        // Repeat passes until no swaps occur
        for (int i = 0; i < n - 1; i++) {
            swapped = false;

            for (int j = 0; j < n - 1 - i; j++) {
                if (array[j] > array[j + 1]) {
                    // Swap adjacent elements
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    swapped = true;
                }
            }

            // If no swaps, array is sorted
            if (!swapped) break;
        }
    }

    /**
     * Prints the array elements separated by commas.
     *
     * @param array the array to print
     */
    public static void printArray(int[] array) {
        System.out.print("The sorted array is: ");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] myArray = {1, 92, 23, 404, 5, 1027, -20, -3, 209};

        bubbleSort(myArray);
        printArray(myArray);
    }
}

