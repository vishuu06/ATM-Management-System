 import java.util.Scanner;

public class ATMsystem {

    // Initial balance
    private static double balance = 10000.00;

    // ATM PIN (for simplicity)
    private static final int PIN = 1234;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to ATM");
        System.out.print("Enter your 4-digit PIN: ");
        int enteredPin = sc.nextInt();

        if (enteredPin == PIN) {
            int choice;
            do {
                System.out.println("\n==== ATM Menu ====");
                System.out.println("1. Check Balance");
                System.out.println("2. Deposit");
                System.out.println("3. Withdraw");
                System.out.println("4. Exit");
                System.out.print("Choose an option: ");
                choice = sc.nextInt();    

                switch (choice) {
                    case 1:
                        checkBalance();
                        break;
                    case 2:
                        deposit(sc);
                        break;
                    case 3:
                        withdraw(sc);
                        break;
                    case 4:
                        System.out.println("Thank you for using the ATM. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid option. Try again.");
                }

            } while (choice != 4);
        } else {
            System.out.println("Incorrect PIN. Access Denied.");
        }

        sc.close();
    }

    public static void checkBalance() {
        System.out.printf("Your current balance is %.2f\n", balance);
    }

    public static void deposit(Scanner sc) {
        System.out.print("Enter amount to deposit: ");
        double amount = sc.nextDouble();
        if (amount > 0) {
            balance += amount;
            System.out.printf("%.2f deposited successfully.\n", amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public static void withdraw(Scanner sc) {
        System.out.print("Enter amount to withdraw: ");
        double amount = sc.nextDouble();
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.printf("%.2f withdrawn successfully.\n", amount);
        } else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }

}

