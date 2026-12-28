import java.util.Scanner;

public class Login {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String correctPassword = "java123";
        int attempts = 1;

        while (attempts <= 3) {
            System.out.print("Enter password: ");
            String password = sc.next();

            if (password.equals(correctPassword)) {
                System.out.println("Login Successful");
                break;
            } else {
                System.out.println("Invalid Password");
            }
            attempts++;
        }

        if (attempts > 3) {
            System.out.println("Account locked. No attempts left.");
        }
    }
}