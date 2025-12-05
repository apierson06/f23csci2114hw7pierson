public class Pierson3 {
    public static void main(String[] args) {
        long num = 600851475143L;

        while (num % 2 == 0){
            System.out.println(2);
            num /= 2;
        }

        for (int x = 3; x <= Math.sqrt(num); x++){
            while (num % x == 0){
                num /= x;
                System.out.println(x);
            }
        }
        if (num > 2){
            System.out.println(num);
        }
    }
}
