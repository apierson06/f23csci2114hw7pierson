public class Pierson1{
    public static void main(String[] args) {
    
        int fives = 0;
        int threes = 0;
        int fifteens = 0;
        int sum;

        for (int x = 0; x < 1000; x += 3){
            System.out.println(x);
            threes += x;
        }
        for (int y = 0; y < 1000; y += 5){
            fives += y;
        }
        for (int z = 0; z < 1000; z += 15){
            fifteens += z;
        }
        sum = threes + fives;
        sum -= fifteens;
        System.out.println(sum);
    }
}