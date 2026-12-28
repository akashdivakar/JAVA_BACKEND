public class FirstUnique {
    public static void main(String[] args) {
        String str = "swiss";

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            // same first and last position means it appears once
            if (str.indexOf(ch) == str.lastIndexOf(ch)) {
                System.out.println(ch);
                return;
            }
        }
        System.out.println("No non-repeated character");
    }
}