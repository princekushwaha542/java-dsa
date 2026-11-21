public class RightmostSetBit1 {
    public static void main(String[] args) {

        int n = 40;

        if (n == 0) {
            System.out.println("No set bit");
        } else {
            int position = 1;

            while ((n & 1) == 0) {
                n = n >> 1;
                position++;
            }

            System.out.println("Position: " + position);
        }
    }
}