public class EvenOdd {
    public static void main(String[] args) {
        int[] arr = {10, 15, 22, 33, 40, 51, 60};
        int even = 0, odd = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                even++;
            } else {
                odd++;
            }
        }
        System.out.println("Even numbers: " + even);
        System.out.println("Odd numbers: " + odd);
    }
}