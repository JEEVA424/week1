import java.util.Scanner;

public class BankManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double balance = 0.0;
        int choice;

        do {
            System.out.println("\n=== Bank Management System ===");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            while (!scanner.hasNextInt()) {
                System.out.print("Please enter a valid menu number: ");
                scanner.next();
            }
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter deposit amount: ");
                    if (scanner.hasNextDouble()) {
                        double deposit = scanner.nextDouble();
                        if (deposit > 0) {
                            balance += deposit;
                            System.out.printf("Deposit successful. Balance: %.2f%n", balance);
                        } else {
                            System.out.println("Amount must be greater than zero.");
                        }
                    } else {
                        System.out.println("Invalid amount.");
                        scanner.next();
                    }
                    break;

                case 2:
                    System.out.print("Enter withdrawal amount: ");
                    if (scanner.hasNextDouble()) {
                        double withdrawal = scanner.nextDouble();
                        if (withdrawal <= 0) {
                            System.out.println("Amount must be greater than zero.");
                        } else if (withdrawal > balance) {
                            System.out.println("Insufficient balance.");
                        } else {
                            balance -= withdrawal;
                            System.out.printf("Withdrawal successful. Balance: %.2f%n", balance);
                        }
                    } else {
                        System.out.println("Invalid amount.");
                        scanner.next();
                    }
                    break;

                case 3:
                    System.out.printf("Current balance: %.2f%n", balance);
                    break;

                case 4:
                    System.out.println("Thank you for using the Bank Management System.");
                    break;

                default:
                    System.out.println("Invalid choice. Please select 1-4.");
            }
        } while (choice != 4);

        scanner.close();
    }
}
