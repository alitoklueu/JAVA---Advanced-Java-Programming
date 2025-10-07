public class JavaDoc_2 {
    /**
 * Calculates the area of a rectangle.
 *
 * This method multiplies the given width and height to compute the area.
 *
 * @param width the width of the rectangle
 * @param height the height of the rectangle
 * @return the area of the rectangle as an integer
 */
    public static int calculateArea(int width, int height) {
        return width * height;
    }


    /**
 * Prints the multiplication table of a given number from 1 to 10.
 *
 * This method displays each line of the multiplication table in the format:
 * number x i = result, where i ranges from 1 to 10.
 *
 * @param number the number for which to print the multiplication table
 */
    public static void printTable(int number) {
        for (int i = 1; i <= 10; i++) {
            System.out.println(number + " x " + i + " = " + (number * i));
        }
    }


}
