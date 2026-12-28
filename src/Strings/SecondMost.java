public class SecondMost {
    public static void main(String[] args) {
        String str = "aabbcccdddd";
        int[] count = new int[256];   

        for (int i = 0; i < str.length(); i++) {
            count[str.charAt(i)]++;
        }

        int first = 0, second = 0;
        char firstChar = ' ', secondChar = ' ';

        for (int i = 0; i < 256; i++) {
            if (count[i] > first) {
                second = first;
                secondChar = firstChar;
                first = count[i];
                firstChar = (char) i;
            } else if (count[i] > second && count[i] < first) {
                second = count[i];
                secondChar = (char) i;
            }
        }

        if (second == 0) {
            System.out.println("No second most repeated character");
        } else {
            System.out.println(secondChar + " (frequency: " + second + ")");
        }
    }
}