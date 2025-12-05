public class Pierson10 {
    public static void main(String[] args) {
        long sum = 0;
        for(int x = 1; x <2000000; x++) {
            if(isPrime(x) == true) {
                sum = x + sum;
            }
        }
        System.out.println(sum);
    }

    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}
