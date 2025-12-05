public class Pierson9 {
    public static void main(String[] args) {
        for (int x = 1; x <= 1000; x++) {
            for (int y = 0; y <= 1000; y++) {
                for (int z = 0; z <= 1000; z++) {
                    if (x+y+z == 1000 && x*x + y*y == z*z) {
                        System.out.println(x*y*z);
                    }
                }
            }
        }
    }
}
