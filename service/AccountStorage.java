
package service;

import model.Account;
import model.SavingsAccount;
import model.CurrentAccount;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class AccountStorage {

    public static void saveAccounts(List<Account> accounts)
            throws IOException {

        FileWriter writer = new FileWriter("data/accounts.txt");

        for (Account account : accounts) {
            writer.write(
                account.getAccountNumber() + "," +
                account.getCustomerName() + "," +
                account.getPin() + "," +
                account.getBalance() + "," +
                account.getAccountType() + "\n"
            );
        }

        writer.close();
    }

    public static List<Account> loadAccounts()
            throws IOException {

        List<Account> accounts = new ArrayList<>();
        File file = new File("data/accounts.txt");

        if (!file.exists() || file.length() == 0) {
            return accounts;
        }

        BufferedReader reader =
            new BufferedReader(new FileReader(file));

        String line;

        while ((line = reader.readLine()) != null) {

            String[] details = line.split(",");

            String accountNumber = details[0];
            String customerName = details[1];

            String pin;
            double balance;
            String accountType;

            if (details.length >= 5) {
                pin = details[2];
                balance = Double.parseDouble(details[3]);
                accountType = details[4];
            } else {
                // Support the old file format
                pin = accountNumber.equals("1001") ? "1234" : "5678";
                balance = Double.parseDouble(details[2]);
                accountType = details.length >= 4
                    ? details[3] : "Savings Account";
            }

            Account account;

            if (accountType.equals("Savings Account")) {
                account = new SavingsAccount(
                    accountNumber, customerName, pin, balance
                );
            } else {
                account = new CurrentAccount(
                    accountNumber, customerName, pin, balance
                );
            }

            accounts.add(account);
        }

        reader.close();
        return accounts;
    }
}
