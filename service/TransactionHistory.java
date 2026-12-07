
package service;

import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TransactionHistory {

    // Generate separate file for each account
    private static String getFileName(String accountNumber) {
        return "transactions/" + accountNumber + "_transactions.txt";
    }

    // Record transaction for a specific account
    public static void recordTransaction(
            String accountNumber,
            String type,
            double amount,
            double balance) {

        try {

            File directory = new File("transactions");
            directory.mkdirs();

            FileWriter writer = new FileWriter(
                getFileName(accountNumber), true
            );

            writer.write(
                "Date: " + LocalDateTime.now() + "\n"
            );

            writer.write("Transaction: " + type + "\n");
            writer.write("Amount: Rs. " + amount + "\n");
            writer.write("Balance: Rs. " + balance + "\n");
            writer.write("-----------------------------\n");

            writer.close();

            System.out.println("Transaction saved successfully!");

        } catch (IOException e) {

            System.out.println(
                "Unable to save transaction: " + e.getMessage()
            );
        }
    }

    // Display all transactions for a specific account
    public static void displayTransactions(String accountNumber) {

        File file = new File(getFileName(accountNumber));

        if (!file.exists()) {
            System.out.println("No transactions found.");
            return;
        }

        try {

            BufferedReader reader = new BufferedReader(
                new FileReader(file)
            );

            String line;

            System.out.println("\n===== TRANSACTION HISTORY =====");

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

            reader.close();

        } catch (IOException e) {

            System.out.println(
                "Unable to read transaction history."
            );
        }
    }

public static void displayMiniStatement(String accountNumber,String accountType) {

    File file = new File(getFileName(accountNumber));

    if (!file.exists()) {
        System.out.println("No transactions found.");
        return;
    }

    List<String> transactions = new ArrayList<>();

    try {
        BufferedReader reader =
            new BufferedReader(new FileReader(file));

        String line;
        StringBuilder transaction = new StringBuilder();

        while ((line = reader.readLine()) != null) {

            transaction.append(line).append("\n");

            if (line.startsWith("----------------")) {
                transactions.add(transaction.toString());
                transaction.setLength(0);
            }
        }

        reader.close();

        System.out.println("\n========== MINI STATEMENT ==========");
System.out.println("Account Number: " + accountNumber);

System.out.println("Account Type: " + accountType);

System.out.println("------------------------------------");

        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        int start = Math.max(0, transactions.size() - 5);

        for (int i = start; i < transactions.size(); i++) {
            System.out.println(transactions.get(i));
        }

        System.out.println("===== END OF STATEMENT =====");

    } catch (IOException e) {
        System.out.println("Unable to display mini statement.");
    }
}

}

