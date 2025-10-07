import java.util.ArrayList;
import java.util.Scanner;

public class Lists_ {
    
    /**
     * Requests names from the user, stores them in a list, and returns the list.
     *
     * @return a list of names entered by the user
     */
    public static ArrayList<String> collectNames() {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> names = new ArrayList<>();

        System.out.print("How many names would you like to store?\n>>> ");
        int count = scanner.nextInt();
        scanner.nextLine(); // consume newline

        for (int i = 0; i < count; i++) {
            System.out.print("Name " + (i + 1) + ":\n>>> ");
            String name = scanner.nextLine();
            names.add(name);
        }

        scanner.close();
        
        return names;
    }

    /**
     * Prints the names stored in the list, separated by commas.
     *
     * @param names the list of names to print
     */
    public static void printNames(ArrayList<String> names) {
        System.out.print("The names are ");
        for (int i = 0; i < names.size(); i++) {
            System.out.print(names.get(i));
            if (i < names.size() - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        ArrayList<String> storedNames = collectNames();
        printNames(storedNames);
    }
}
