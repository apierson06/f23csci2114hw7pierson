public class Pierson14 {
    public static void main(String[] args) {
        long greatestLength = 0;
        long startingNumber = 0;
        for (long x = 1; x < 1000000; x++) {
            long length = findCollatzLength(x);
            if (length > greatestLength) {
                greatestLength = length;
                startingNumber = x;
            }
        }
        System.out.println("Starting Number: " + startingNumber + " with length: " + greatestLength);
    }

    public static long findCollatzLength(long n) {
        long length = 1;
        while (n != 1) {
            if (n % 2 == 0) {
                n = n / 2;
            } else {
                n = 3 * n + 1;
            }
            length++;
        }
        return length;
    }
}