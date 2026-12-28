class BankAccount {
    int accountNumber;
    String holderName;
    double balance;

    void displayAccount() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {
    double interestRate;

    void displaySavings() {
        System.out.println("Interest Rate: " + interestRate + "%");
    }
}

class PremiumSavingsAccount extends SavingsAccount {
    String reward;

    void displayPremium() {
        System.out.println("Reward: " + reward);
    }
}

public class BankDemo {
    public static void main(String[] args) {
        PremiumSavingsAccount p = new PremiumSavingsAccount();
        p.accountNumber = 1001;
        p.holderName = "Kumar";
        p.balance = 100000;
        p.interestRate = 6.5;
        p.reward = "Free Airport Lounge Access";

        System.out.println(" Bank Account Details ");
        p.displayAccount();

        System.out.println(" Savings Account Details ");
        p.displaySavings();

        System.out.println(" Premium Account Details ");
        p.displayPremium();
    }
}