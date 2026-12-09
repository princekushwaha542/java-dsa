public class FindMax {
    public static void main(String[] args) {
        int[] arr = {12, 45, 7, 89, 23};
        int max = arr[0]; // Pehle element ko max maana

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i]; // Agar bada number mile toh update karein
            }
        }
        System.out.println("Sabse bada number: " + max);
    }
}
