public class JavaDoc_1 {
    /**
     * Checks if a number is prime.
     *
     * @param num the number to check
     * @return true if the number is prime, otherwise false
     */
    public static boolean isPrime(int num) {
        if (num <= 1) {
            return false; // 0 and 1 are not prime
        }
        if (num == 2) {
            return true; // 2 is the only even prime number
        }
        if (num % 2 == 0) {
            return false; // eliminate other even numbers
        }
        for (int i = 3; i <= Math.sqrt(num); i += 2) {
            if (num % i == 0) {
                return false; // divisible by a number other than 1 and itself
            }
        }
        return true;
    }

}
