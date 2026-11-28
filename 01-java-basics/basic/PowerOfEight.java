public class PowerOfEight {
    public static void main(String[] args) {

        int n = 512;

        if (n > 0 && (n & (n - 1)) == 0 && (n & 0x49249249) != 0) {
            System.out.println("Power of 8");
        } else {
            System.out.println("Not Power of 8");
        }
    }
}