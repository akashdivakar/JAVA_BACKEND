import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int correctPin = 1234;
        double balance = 10000;

        System.out.print("Enter PIN: ");
        int pin = sc.nextInt();
        System.out.print("Enter withdrawal amount: ");
        double amount = sc.nextDouble();

        if (pin != correctPin) {
            System.out.println("Error: Incorrect PIN");
        } else if (amount <= 0) {
            System.out.println("Error: Invalid amount");
        } else if (amount > balance) {
            System.out.println("Error: Insufficient balance");
        } else {
            balance = balance - amount;
            System.out.println("Withdrawal successful");
            System.out.println("Remaining balance: " + balance);
        }
    }
}