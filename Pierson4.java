public class Pierson4 {
    public static void main(String[] args) {

    int biggestPalindrome = 0;

        for (int num1 = 100; num1 <= 999; num1++){
            for (int num2 = 100; num2 <= 999; num2++){
                int product = num1 * num2;
                String strProduct = Integer.toString(product);
                String reversedStrProduct = new StringBuilder(strProduct).reverse().toString();
                if (strProduct.equals(reversedStrProduct)){
                    System.out.println("Palindrome: " + product + " = " + num1 + " * " + num2);
                if (product > biggestPalindrome){
                    biggestPalindrome = product;
                }
                System.out.println("Biggest Palindrome: " + biggestPalindrome);
                }
                

            }
        }   
    }
}
