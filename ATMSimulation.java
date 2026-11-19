
import java.util.Scanner;

public class ATMSimulation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // HERE IS PIN, initial balance, and array for transaction history
        final int CORRECT_PIN = 1234;
        final int MAX_ATTEMPTS = 3;
        // Starting balance
        double balance = 10000.0;
         // Array to store transactions
        String[] transactionHistory = new String[100]; 
        int transactionCount = 0;

        // 1. PIN Authentication using a do-while loop
        int attempts = 0;
        boolean isAuthenticated = false;

        do {
            System.out.print("Enter your 4-digit PIN: ");
            int enteredPin = input.nextInt();
            attempts++;

            if (enteredPin == CORRECT_PIN) {
                isAuthenticated = true;
                System.out.println("\nLogin successful! Welcome.\n");
            } else {
                int remaining = MAX_ATTEMPTS - attempts;
                if (remaining > 0) {
                    System.out.println("Incorrect PIN. Attempts remaining: " + remaining);
                } else {
                    System.out.println("Maximum attempts reached. Account locked.");
                }
            }
        } while (!isAuthenticated && attempts < MAX_ATTEMPTS);

        // 2. Main Menu using a while loop for loggin
        if (isAuthenticated) {
            int choice = 0;

            while (choice != 4) {
                System.out.println("====== ATM MAIN MENU ======");
                System.out.println("1. Check Balance");
                System.out.println("2. Deposit Money");
                System.out.println("3. Withdraw Money");
                System.out.println("4. View Transaction History");
                System.out.println("5. Exit");
                System.out.print("Choose an option (1-5): ");
                choice = input.nextInt();

                if (choice == 1) {
                    // Check Balance Section
                    System.out.println("Current Balance: SSP" + balance + "\n");

                } else if (choice == 2) {
                    // Deposit Money Section
                    System.out.print("Enter amount to deposit: SSP");
                    double depositAmount = input.nextDouble();

                    if (depositAmount > 0) {
                        balance += depositAmount;
                        transactionHistory[transactionCount] = "Deposited: SSP" + depositAmount;
                        transactionCount++;
                        System.out.println("Deposit successful! New Balance: SSP" + balance + "\n");
                    } else {
                        System.out.println("Invalid amount. Please enter a positive value.\n");
                    }

                } else if (choice == 3) {
                    // Withdraw Money Section
                    System.out.print("Enter amount to withdraw: SSP");
                    double withdrawAmount = input.nextDouble();

                    if (withdrawAmount > 0 && withdrawAmount <= balance) {
                        balance -= withdrawAmount;
                        transactionHistory[transactionCount] = "Withdrew: SSP" + withdrawAmount;
                        transactionCount++;
                        System.out.println("Withdrawal successful! New Balance: SSP" + balance + "\n");
                    } else if (withdrawAmount > balance) {
                        System.out.println("Error: Insufficient balance!\n");
                    } else {
                        System.out.println("Invalid amount.\n");
                    }

                } else if (choice == 4) {
                    // View Transaction History using a for loop
                    System.out.println("\n--- TRANSACTION HISTORY ---");
                    if (transactionCount == 0) {
                        System.out.println("No transactions recorded yet.");
                    } else {
                        for (int i = 0; i < transactionCount; i++) {
                            System.out.println((i + 1) + ". " + transactionHistory[i]);
                        }
                    }
                    System.out.println();

                } else if (choice == 5) {
                    // Exit Section
                    System.out.println("Thank you for using the ATM South Sudan");
                    break;

                } else {
                    System.out.println("Invalid option. Please choose between 1 and 5.\n");
                }
            }
        }

        input.close();
    }
}