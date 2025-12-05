public class Pierson12 {
    public static void main(String[] args) {
        int num = 0;
        int triNum = 0;
        int count = 0;
        do { 
            triNum = num + count;
            num = triNum;
            System.out.println(triNum);
            count++;
            if (hasOver500Divisors(triNum)) {
                System.out.println("First triangle number with over 500 divisors: " + triNum);
                break;
            }
        } while (count <= 1000000000);
    } 
    public static boolean hasOver500Divisors(long n) {
        if (n <= 0) return false;
        long number = n;
        long totalDivisors = 1;
        int count = 0;
        while (number % 2 == 0) {
            count++;
            number /= 2;
        }
        totalDivisors *= (count + 1);

        for (long i = 3; i * i <= number; i += 2) {
            count = 0;
            while (number % i == 0) {
                count++;
                number /= i;
            }
            totalDivisors *= (count + 1);
            if (totalDivisors > 500) {
                return true;
            }
        }
        if (number > 2) {
            totalDivisors *= (1 + 1);
        }

        return totalDivisors > 500;
    }
}
