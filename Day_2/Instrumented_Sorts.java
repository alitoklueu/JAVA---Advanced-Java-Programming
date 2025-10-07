package Day_2;

import java.util.Arrays;

public class Instrumented_Sorts {

    public static void bubbleSort(int[] a) {
        int comparisons = 0;
        int swaps = 0;
        int n = a.length;

        System.out.println("Bubble Sort:");
        for (int pass = 0; pass < n - 1; pass++) {
            for (int i = 0; i < n - 1 - pass; i++) {
                comparisons++;
                if (a[i] > a[i + 1]) {
                    int temp = a[i];
                    a[i] = a[i + 1];
                    a[i + 1] = temp;
                    swaps++;
                }
            }
            System.out.print("Pass " + (pass + 1) + ": ");
            printArray(a);
        }
        System.out.println("Comparisons: " + comparisons);
        System.out.println("Swaps: " + swaps + "\n");
    }

    public static void selectionSort(int[] a) {
        int comparisons = 0;
        int swaps = 0;
        int n = a.length;

        System.out.println("Selection Sort:");
        for (int pass = 0; pass < n - 1; pass++) {
            int minIndex = pass;
            for (int i = pass + 1; i < n; i++) {
                comparisons++;
                if (a[i] < a[minIndex]) {
                    minIndex = i;
                }
            }
            if (minIndex != pass) {
                int temp = a[pass];
                a[pass] = a[minIndex];
                a[minIndex] = temp;
                swaps++;
            }
            System.out.print("Pass " + (pass + 1) + ": ");
            printArray(a);
        }
        System.out.println("Comparisons: " + comparisons);
        System.out.println("Swaps: " + swaps + "\n");
    }

    public static void insertionSort(int[] a) {
        int comparisons = 0;
        int shifts = 0;
        int n = a.length;

        System.out.println("Insertion Sort:");
        for (int pass = 1; pass < n; pass++) {
            int key = a[pass];
            int j = pass - 1;

            while (j >= 0) {
                comparisons++;
                if (a[j] > key) {
                    a[j + 1] = a[j];
                    shifts++;
                    j--;
                } else {
                    break;
                }
            }
            a[j + 1] = key;
            if (j + 1 != pass) shifts++; // final placement of key
            System.out.print("Pass " + pass + ": ");
            printArray(a);
        }
        System.out.println("Comparisons: " + comparisons);
        System.out.println("Shifts: " + shifts + "\n");
    }

    public static void printArray(int[] a) {
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i]);
            if (i < a.length - 1) System.out.print(" ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] sorted    = {1, 2, 3, 4, 5, 6};
        int[] reversed  = {6, 5, 4, 3, 2, 1};
        int[] mixed     = {5, 1, 4, 2, 8, 0};

        System.out.println("=== Sorted Array ===");
        bubbleSort(Arrays.copyOf(sorted, sorted.length));
        selectionSort(Arrays.copyOf(sorted, sorted.length));
        insertionSort(Arrays.copyOf(sorted, sorted.length));

        System.out.println("=== Reversed Array ===");
        bubbleSort(Arrays.copyOf(reversed, reversed.length));
        selectionSort(Arrays.copyOf(reversed, reversed.length));
        insertionSort(Arrays.copyOf(reversed, reversed.length));

        System.out.println("=== Mixed Array ===");
        bubbleSort(Arrays.copyOf(mixed, mixed.length));
        selectionSort(Arrays.copyOf(mixed, mixed.length));
        insertionSort(Arrays.copyOf(mixed, mixed.length));
    }
}
