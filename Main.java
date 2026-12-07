
import model.Account;
import model.SavingsAccount;
import model.CurrentAccount;
import service.TransactionHistory;
import service.AccountStorage;
import exception.InsufficientBalanceException;

import java.util.Scanner;
import java.util.List;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        List<Account> accounts;

        // Load existing accounts
        try {
            accounts = AccountStorage.loadAccounts();
        } catch (IOException e) {
            System.out.println("Error loading accounts!");
            sc.close();
            return;
        }

        // Check whether Savings Account exists
        boolean savingsExists = false;
        boolean currentExists = false;

        for (Account account : accounts) {

            if (account.getAccountNumber().equals("1001")) {
                savingsExists = true;
            }

            if (account.getAccountNumber().equals("1002")) {
                currentExists = true;
            }
        }

        // Create Savings Account if it doesn't exist
        if (!savingsExists) {
            accounts.add(new SavingsAccount(
                "1001", "Rahul", "1234", 7000.0
            ));
        }

        // Create Current Account if it doesn't exist
        if (!currentExists) {
            accounts.add(new CurrentAccount(
                "1002", "Rahul", "5678", 5000.0
            ));
        }

        // Save both accounts
        try {
            AccountStorage.saveAccounts(accounts);
        } catch (IOException e) {
            System.out.println("Error saving accounts!");
        }

        System.out.println("==============================");
        System.out.println("       ATM BANKING SYSTEM");
        System.out.println("==============================");

        System.out.println("\nSelect Account Type:");
        System.out.println("1. Savings Account");
        System.out.println("2. Current Account");

        int accountChoice = readInt(sc, "Enter your choice: ");

        Account selectedAccount = null;

        // Select account
        for (Account account : accounts) {

            if (accountChoice == 1 &&
                account.getAccountType().equals("Savings Account")) {

                selectedAccount = account;
                break;
            }

            if (accountChoice == 2 &&
                account.getAccountType().equals("Current Account")) {

                selectedAccount = account;
                break;
            }
        }

        if (selectedAccount == null) {
            System.out.println("Invalid account selection!");
            sc.close();
            return;
        }

        // PIN validation
        System.out.print("Enter your ATM PIN: ");
        String enteredPIN = sc.next();

        if (selectedAccount.validatePIN(enteredPIN)) {

            System.out.println("\nLogin Successful!");
            System.out.println("Welcome, "
                    + selectedAccount.getCustomerName());

            int choice;

            do {

                System.out.println("1. Balance Enquiry");
                System.out.println("2. Deposit Money");
                System.out.println("3. Withdraw Money");
                System.out.println("4. Account Details");
                System.out.println("5. Transaction History");
                System.out.println("6. Change PIN");
                System.out.println("7. Mini Statement");
                System.out.println("8. Exit");


                choice = readInt(sc, "Enter your choice: ");

               
switch (choice) {

    case 1:
        System.out.println("Balance: Rs. "
                + selectedAccount.getBalance());
        break;

    case 2:
        double deposit = readDouble(sc, "Enter deposit amount: ");

        if (deposit > 0) {
            selectedAccount.deposit(deposit);

            try {
                AccountStorage.saveAccounts(accounts);

                System.out.println("Account balance saved!");

                TransactionHistory.recordTransaction(
                    selectedAccount.getAccountNumber(),
                    "Deposit",
                    deposit,
                    selectedAccount.getBalance()
                );

            } catch (IOException e) {
                System.out.println("Error saving account!");
            }

        } else {
            System.out.println("Invalid deposit amount!");
        }
        break;

    case 3:
        double withdrawal = readDouble(sc, "Enter withdrawal amount: ");

        double oldBalance = selectedAccount.getBalance();

        try {
            selectedAccount.withdraw(withdrawal);

            if (selectedAccount.getBalance() < oldBalance) {

                AccountStorage.saveAccounts(accounts);

                System.out.println("Account balance saved!");

                TransactionHistory.recordTransaction(
                    selectedAccount.getAccountNumber(),
                    "Withdrawal",
                    withdrawal,
                    selectedAccount.getBalance()
                );
            }

        } catch (InsufficientBalanceException e) {
            System.out.println("Withdrawal failed: " + e.getMessage());

        } catch (IOException e) {
            System.out.println("Error saving account!");
        }
        break;

    case 4:
        selectedAccount.displayAccountDetails();
        break;

    case 5:
        TransactionHistory.displayTransactions(
            selectedAccount.getAccountNumber()
        );
        break;

    case 6:
        System.out.print("Enter current PIN: ");
        String currentPIN = sc.next();

        if (selectedAccount.validatePIN(currentPIN)) {

            System.out.print("Enter new 4-digit PIN: ");
            String newPIN = sc.next();

            if (newPIN.matches("\\d{4}")) {

                System.out.print("Confirm new PIN: ");
                String confirmPIN = sc.next();

                if (newPIN.equals(confirmPIN)) {

                    String oldPIN = selectedAccount.getPin();

                    selectedAccount.setPin(newPIN);

                    try {
                        AccountStorage.saveAccounts(accounts);
                        System.out.println("PIN changed successfully!");

                    } catch (IOException e) {
                        selectedAccount.setPin(oldPIN);
                        System.out.println("Error saving new PIN!");
                    }

                } else {
                    System.out.println("PINs do not match!");
                }

            } else {
                System.out.println("PIN must contain exactly 4 digits!");
            }

        } else {
            System.out.println("Incorrect current PIN!");
        }
        break;

   case 7:
    TransactionHistory.displayMiniStatement(
        selectedAccount.getAccountNumber(),
        selectedAccount.getAccountType()
    );
    break;

case 8:
    System.out.println("Thank you for using our ATM!");
    break;

default:
    System.out.println("Invalid choice!");
}

} while (choice != 8);

        } else {
            System.out.println("Incorrect PIN!");
            System.out.println("Access Denied.");
        }

        sc.close();
    }

    // Read an integer safely


    // Read an integer safely
    public static int readInt(Scanner sc, String message) {

        while (true) {

            System.out.print(message);

            if (sc.hasNextInt()) {
                return sc.nextInt();
            } else {
                System.out.println("Invalid input! Enter a number.");
                sc.next();
            }
        }
    }

    // Read a decimal number safely
    public static double readDouble(Scanner sc, String message) {

        while (true) {

            System.out.print(message);

            if (sc.hasNextDouble()) {

                double value = sc.nextDouble();

                if (Double.isFinite(value)) {
                    return value;
                }
            } else {
                sc.next();
            }

            System.out.println("Invalid input! Enter a valid amount.");
        }
    }

}
