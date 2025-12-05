public class Pierson6 {
    public static void main(String[] args) {
        
        int sumOfSquares = 0;
        int squareOfSums = 0;

        for (int x = 1; x <= 100; x++){
            sumOfSquares += x * x;
            squareOfSums += x;
        }
        squareOfSums = squareOfSums * squareOfSums;
        int difference = squareOfSums - sumOfSquares;
        System.out.println("Difference: " + difference);
    }
}
