import java.util.Scanner;

class ATM {
    private double balance = 5000.00;

    void checkBalance() {
        System.out.printf("Available balance: Rs. %.2f%n", balance);
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Amount deposited successfully!");
            checkBalance();
        } else {
            System.out.println("Please enter a valid amount.");
        }
    }

    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Please enter a valid amount.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance!");
        } else {
            balance -= amount;
            System.out.println("Please collect your cash.");
            checkBalance();
        }
    }
}

public class ATMProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ATM atm = new ATM();
        int choice;

        do {
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Please enter a number from 1 to 4.");
                sc.next();
                choice = 0;
                continue;
            }

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    atm.checkBalance();
                    break;

                case 2:
                    System.out.print("Enter deposit amount: Rs. ");
                    if (sc.hasNextDouble()) {
                        atm.deposit(sc.nextDouble());
                    } else {
                        System.out.println("Please enter a valid number.");
                        sc.next();
                    }
                    break;

                case 3:
                    System.out.print("Enter withdrawal amount: Rs. ");
                    if (sc.hasNextDouble()) {
                        atm.withdraw(sc.nextDouble());
                    } else {
                        System.out.println("Please enter a valid number.");
                        sc.next();
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using the ATM!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 4);

        sc.close();
    }
}
