public class Patterns {

    // 1. Square Hollow
    static void squareHollow() {
        int n = 5;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if (i == 1 || i == n || j == 1 || j == n)
                    System.out.print("* ");
                else
                    System.out.print("  ");
            }
            System.out.println();
        }
    }

    // 2. Number Triangular
    static void numberTriangle() {
        int n = 4;
        for (int i = 1; i <= n; i++) {
            for (int s = i; s < n; s++) System.out.print(" ");
            for (int j = 1; j <= i; j++) System.out.print(i + " ");
            System.out.println();
        }
    }

    // 3. Number Increasing Pyramid
    static void numberIncreasing() {
        int n = 4;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) System.out.print(j + " ");
            System.out.println();
        }
    }

    // 4. Number Increasing Reverse Pyramid
    static void numberReverse() {
        int n = 4;
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= i; j++) System.out.print(j + " ");
            System.out.println();
        }
    }

    // 5. Number Changing Pyramid
    static void numberChanging() {
        int n = 4, num = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) System.out.print(num++ + " ");
            System.out.println();
        }
    }

    // 6. Zero-One Triangle
    static void zeroOne() {
        int n = 4;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                if ((i + j) % 2 == 0)
                    System.out.print("1 ");
                else
                    System.out.print("0 ");
            }
            System.out.println();
        }
    }

    // 7. Palindrome Triangular
    static void palindrome() {
        int n = 4;
        for (int i = 1; i <= n; i++) {
            for (int s = i; s < n; s++) System.out.print("  ");
            for (int j = i; j >= 1; j--) System.out.print(j + " ");
            for (int j = 2; j <= i; j++) System.out.print(j + " ");
            System.out.println();
        }
    }

    // 8. Rhombus
    static void rhombus() {
        int n = 5;
        for (int i = 1; i <= n; i++) {
            for (int s = 1; s < i; s++) System.out.print(" ");
            for (int j = 1; j <= 4; j++) System.out.print("* ");
            System.out.println();
        }
    }

    // 9. Diamond
    static void diamond() {
        int n = 4;
        for (int i = 1; i <= n; i++) {
            for (int s = i; s < n; s++) System.out.print(" ");
            for (int j = 1; j <= i; j++) System.out.print("* ");
            System.out.println();
        }
        for (int i = n - 1; i >= 1; i--) {
            for (int s = i; s < n; s++) System.out.print(" ");
            for (int j = 1; j <= i; j++) System.out.print("* ");
            System.out.println();
        }
    }

    // 10. Butterfly
    static void butterfly() {
        int n = 4;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) System.out.print("* ");
            for (int s = 1; s <= 2 * (n - i); s++) System.out.print("  ");
            for (int j = 1; j <= i; j++) System.out.print("* ");
            System.out.println();
        }
        for (int i = n - 1; i >= 1; i--) {
            for (int j = 1; j <= i; j++) System.out.print("* ");
            for (int s = 1; s <= 2 * (n - i); s++) System.out.print("  ");
            for (int j = 1; j <= i; j++) System.out.print("* ");
            System.out.println();
        }
    }

    // 11. Square Fill
    static void squareFill() {
        int n = 5;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) System.out.print("* ");
            System.out.println();
        }
    }

    // 12. Right Half Pyramid
    static void rightHalf() {
        int n = 5;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) System.out.print("* ");
            System.out.println();
        }
    }

    // 13. Reverse Right Half Pyramid
    static void reverseRightHalf() {
        int n = 5;
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= i; j++) System.out.print("* ");
            System.out.println();
        }
    }

    // 14. Left Half Pyramid
    static void leftHalf() {
        int n = 5;
        for (int i = 1; i <= n; i++) {
            for (int s = i; s < n; s++) System.out.print("  ");
            for (int j = 1; j <= i; j++) System.out.print("* ");
            System.out.println();
        }
    }

    // 15. Reverse Left Half Pyramid
    static void reverseLeftHalf() {
        int n = 5;
        for (int i = n; i >= 1; i--) {
            for (int s = i; s < n; s++) System.out.print("  ");
            for (int j = 1; j <= i; j++) System.out.print("* ");
            System.out.println();
        }
    }

    // 16. K Pattern
    static void kPattern() {
        int n = 4;
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= i; j++) System.out.print("* ");
            System.out.println();
        }
        for (int i = 2; i <= n; i++) {
            for (int j = 1; j <= i; j++) System.out.print("* ");
            System.out.println();
        }
    }

    // 17. Star Triangle
    static void starTriangle() {
        int n = 5;
        for (int i = 1; i <= n; i++) {
            for (int s = i; s < n; s++) System.out.print(" ");
            for (int j = 1; j <= i; j++) System.out.print("* ");
            System.out.println();
        }
    }

    // 18. Reverse Number Triangle
    static void reverseNumberTriangle() {
        int n = 4;
        for (int i = 1; i <= n; i++) {
            for (int s = 1; s < i; s++) System.out.print(" ");
            for (int j = i; j <= n; j++) System.out.print(j + " ");
            System.out.println();
        }
    }

    // 19. Number Hourglass
    static void numberHourglass() {
        int n = 4;
        for (int i = 1; i <= n; i++) {
            for (int s = 1; s < i; s++) System.out.print(" ");
            for (int j = i; j <= n; j++) System.out.print(j + " ");
            System.out.println();
        }
        for (int i = n - 1; i >= 1; i--) {
            for (int s = 1; s < i; s++) System.out.print(" ");
            for (int j = i; j <= n; j++) System.out.print(j + " ");
            System.out.println();
        }
    }

    // 20. Hollow Triangle
    static void hollowTriangle() {
        int n = 5;
        for (int i = 1; i <= n; i++) {
            for (int s = i; s < n; s++) System.out.print(" ");
            for (int j = 1; j <= i; j++) {
                if (j == 1 || j == i || i == n)
                    System.out.print("* ");
                else
                    System.out.print("  ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        squareHollow();          System.out.println();
        numberTriangle();        System.out.println();
        numberIncreasing();      System.out.println();
        numberReverse();         System.out.println();
        numberChanging();        System.out.println();
        zeroOne();               System.out.println();
        palindrome();            System.out.println();
        rhombus();               System.out.println();
        diamond();               System.out.println();
        butterfly();             System.out.println();
        squareFill();            System.out.println();
        rightHalf();             System.out.println();
        reverseRightHalf();      System.out.println();
        leftHalf();              System.out.println();
        reverseLeftHalf();       System.out.println();
        kPattern();              System.out.println();
        starTriangle();          System.out.println();
        reverseNumberTriangle(); System.out.println();
        numberHourglass();       System.out.println();
        hollowTriangle();
    }
}