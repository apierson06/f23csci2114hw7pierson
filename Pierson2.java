public class Pierson2 {
    public static void main(String[] args) {
        int n = 34;
        int[] fibo = new int[n + 1];
        int evenSum = 0;
        if (n > 0) {
            fibo[0] = 0;
        }
        if (n > 1) {
            fibo[1] = 1;
        }

        for (int i = 2; i < n; i++) {
            fibo[i] = fibo[i - 1] + fibo[i - 2];
        }
        for (int x = 0; x <= n; x++){
            System.out.println(fibo[x]);
            if (fibo[x] % 2 == 0) {
                evenSum += fibo[x];
            }
        }
        System.out.println(evenSum);
    }
}
