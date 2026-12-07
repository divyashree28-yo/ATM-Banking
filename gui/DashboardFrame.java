
package gui;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.File;
import java.util.List;

import model.Account;
import service.AccountStorage;
import service.TransactionHistory;
import exception.InsufficientBalanceException;

public class DashboardFrame extends JFrame {

    private Account account;
    private JLabel balanceLabel;

    private final Color navy = new Color(23, 43, 77);
    private final Color blue = new Color(57, 116, 216);
    private final Color background = new Color(244, 246, 250);
    private final Color grey = new Color(100, 116, 139);

    public DashboardFrame(Account account) {

        this.account = account;

        setTitle("ATM Banking Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(true);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(background);

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(navy);
        header.setBorder(BorderFactory.createEmptyBorder(
            20, 35, 20, 35
        ));

        JLabel title = new JLabel("ATM BANKING");
        title.setFont(new Font("Arial", Font.BOLD, 23));
        title.setForeground(Color.WHITE);

        JLabel accountType = new JLabel(account.getAccountType());
        accountType.setForeground(Color.WHITE);

        header.add(title, BorderLayout.WEST);
        header.add(accountType, BorderLayout.EAST);

        // CONTENT
        JPanel content = new JPanel();
        content.setBackground(background);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBorder(BorderFactory.createEmptyBorder(
            35, 50, 30, 50
        ));

        JLabel welcome = new JLabel(
            "Welcome, " + account.getCustomerName()
        );
        welcome.setFont(new Font("Arial", Font.BOLD, 27));
        welcome.setForeground(navy);
        welcome.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel subtitle = new JLabel(
            "Here's your account overview"
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 15));
        subtitle.setForeground(grey);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        // BALANCE CARD
        JPanel balanceCard = new JPanel();
        balanceCard.setBackground(Color.WHITE);
        balanceCard.setLayout(new BoxLayout(
            balanceCard, BoxLayout.Y_AXIS
        ));
        balanceCard.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(
                new Color(225, 230, 238)
            ),
            BorderFactory.createEmptyBorder(20, 25, 20, 25)
        ));
        balanceCard.setMaximumSize(new Dimension(1250, 140));
balanceCard.setAlignmentX(Component.CENTER_ALIGNMENT);
        balanceCard.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel balanceTitle = new JLabel("AVAILABLE BALANCE");
        balanceTitle.setFont(new Font("Arial", Font.BOLD, 13));
        balanceTitle.setForeground(grey);

        balanceLabel = new JLabel();
        balanceLabel.setFont(new Font("Arial", Font.BOLD, 30));
        balanceLabel.setForeground(navy);

        updateBalance();

        balanceCard.add(balanceTitle);
        balanceCard.add(Box.createVerticalStrut(10));
        balanceCard.add(balanceLabel);


// ACTION BUTTONS
JLabel actionsTitle = new JLabel("Banking Services");
actionsTitle.setFont(new Font("Arial", Font.BOLD, 21));
actionsTitle.setForeground(navy);
actionsTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

JPanel buttons = new JPanel(new GridLayout(3, 2, 18, 18));
buttons.setBackground(background);
buttons.setMaximumSize(new Dimension(1250, 240));
buttons.setAlignmentX(Component.CENTER_ALIGNMENT);

JButton depositButton = createButton("Deposit Money");
JButton withdrawButton = createButton("Withdraw Money");
JButton historyButton = createButton("Transaction History");
JButton miniStatementButton = createButton("Mini Statement");
JButton changePinButton = createButton("Change PIN");
JButton detailsButton = createButton("Account Details");

JButton logoutButton = createButton("Logout");
logoutButton.setBackground(new Color(190, 65, 65));

depositButton.addActionListener(e -> depositMoney());
withdrawButton.addActionListener(e -> withdrawMoney());
historyButton.addActionListener(e -> showTransactionHistory());
miniStatementButton.addActionListener(e -> showMiniStatement());
changePinButton.addActionListener(e -> changePIN());
detailsButton.addActionListener(e -> showAccountDetails());
logoutButton.addActionListener(e -> logout());

buttons.add(depositButton);
buttons.add(withdrawButton);
buttons.add(historyButton);
buttons.add(miniStatementButton);
buttons.add(changePinButton);
buttons.add(detailsButton);

// Separate Logout section
JPanel logoutPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
logoutPanel.setBackground(background);
logoutPanel.setMaximumSize(new Dimension(1250, 55));
logoutPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

logoutPanel.add(logoutButton);


        // ACCOUNT INFORMATION
        JLabel details = new JLabel(
            "Account Number: " + account.getAccountNumber()
        );
        details.setFont(new Font("Arial", Font.PLAIN, 15));
        details.setForeground(grey);

        content.add(welcome);
        content.add(Box.createVerticalStrut(8));
        content.add(subtitle);
        content.add(Box.createVerticalStrut(25));
        content.add(balanceCard);
        content.add(Box.createVerticalStrut(30));
        content.add(actionsTitle);
        content.add(Box.createVerticalStrut(15));
        content.add(buttons);
        content.add(Box.createVerticalStrut(15));
        content.add(logoutPanel);
        content.add(Box.createVerticalStrut(15));
        content.add(details);

        main.add(header, BorderLayout.NORTH);
        main.add(content, BorderLayout.CENTER);

        add(main);
        setVisible(true);
    }

   
private JButton createButton(String text) {

    JButton button = new JButton(text);

    button.setFont(new Font("Arial", Font.BOLD, 14));
    button.setForeground(Color.WHITE);
    button.setBackground(blue);

    button.setFocusPainted(false);
    button.setBorderPainted(false);
    button.setOpaque(true);

    button.setPreferredSize(new Dimension(250, 55));
    button.setCursor(new Cursor(Cursor.HAND_CURSOR));

    button.setBorder(
        BorderFactory.createEmptyBorder(12, 15, 12, 15)
    );

    return button;
}


    private void updateBalance() {

        balanceLabel.setText(
            "Rs. " + String.format("%.2f", account.getBalance())
        );
    }

    private Account findSavedAccount(List<Account> accounts) {

        for (Account savedAccount : accounts) {

            if (savedAccount.getAccountNumber()
                    .equals(account.getAccountNumber())) {
                return savedAccount;
            }
        }

        return null;
    }

    private void depositMoney() {

        String input = JOptionPane.showInputDialog(
            this, "Enter amount to deposit:"
        );

        if (input == null) return;

        try {

            double amount = Double.parseDouble(input.trim());

            if (!Double.isFinite(amount) || amount <= 0) {
                JOptionPane.showMessageDialog(
                    this, "Enter a valid positive amount."
                );
                return;
            }

            List<Account> accounts = AccountStorage.loadAccounts();
            Account savedAccount = findSavedAccount(accounts);

            if (savedAccount == null) {
                throw new IOException("Account not found.");
            }

            savedAccount.deposit(amount);

            AccountStorage.saveAccounts(accounts);

            account.setBalance(savedAccount.getBalance());

            TransactionHistory.recordTransaction(
                account.getAccountNumber(),
                "Deposit",
                amount,
                account.getBalance()
            );

            updateBalance();

            JOptionPane.showMessageDialog(
                this, "Deposit successful!"
            );

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                this, "Please enter a valid number."
            );

        } catch (IOException ex) {

            JOptionPane.showMessageDialog(
                this, "Unable to save account information."
            );
        }
    }

    private void withdrawMoney() {

        String input = JOptionPane.showInputDialog(
            this, "Enter amount to withdraw:"
        );

        if (input == null) return;

        try {

            double amount = Double.parseDouble(input.trim());

            if (!Double.isFinite(amount) || amount <= 0) {
                JOptionPane.showMessageDialog(
                    this, "Enter a valid positive amount."
                );
                return;
            }

            List<Account> accounts = AccountStorage.loadAccounts();
            Account savedAccount = findSavedAccount(accounts);

            if (savedAccount == null) {
                throw new IOException("Account not found.");
            }

            savedAccount.withdraw(amount);

            AccountStorage.saveAccounts(accounts);

            account.setBalance(savedAccount.getBalance());

            TransactionHistory.recordTransaction(
                account.getAccountNumber(),
                "Withdrawal",
                amount,
                account.getBalance()
            );

            updateBalance();

            JOptionPane.showMessageDialog(
                this, "Withdrawal successful!"
            );

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                this, "Please enter a valid number."
            );

        } catch (InsufficientBalanceException ex) {

            JOptionPane.showMessageDialog(
                this,
                ex.getMessage(),
                "Withdrawal Failed",
                JOptionPane.ERROR_MESSAGE
            );

        } catch (IOException ex) {

            JOptionPane.showMessageDialog(
                this, "Unable to save account information."
            );
        }
    }

private void showTransactionHistory() {

    File file = new File(
        "transactions/" +
        account.getAccountNumber() +
        "_transactions.txt"
    );

    JTextArea textArea = new JTextArea(20, 45);
    textArea.setEditable(false);
    textArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
    textArea.setBackground(new Color(248, 250, 252));
    textArea.setText("");

    if (!file.exists() || file.length() == 0) {
        textArea.setText("No transactions found.");
    } else {

        try (BufferedReader reader =
                 new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {
                textArea.append(line + "\n");
            }

        } catch (IOException ex) {
            textArea.setText("Unable to load transaction history.");
        }
    }

    JScrollPane scrollPane = new JScrollPane(textArea);

    JOptionPane.showMessageDialog(
        this,
        scrollPane,
        "Transaction History",
        JOptionPane.PLAIN_MESSAGE
    );
}

private void showMiniStatement() {

    File file = new File(
        "transactions/" +
        account.getAccountNumber() +
        "_transactions.txt"
    );

    java.util.List<String> transactions =
        new java.util.ArrayList<>();

    if (!file.exists() || file.length() == 0) {
        JOptionPane.showMessageDialog(
            this,
            "No transactions found.",
            "Mini Statement",
            JOptionPane.INFORMATION_MESSAGE
        );
        return;
    }

    try (BufferedReader reader =
             new BufferedReader(new FileReader(file))) {

        String line;
        StringBuilder currentTransaction = new StringBuilder();

        while ((line = reader.readLine()) != null) {

            if (line.startsWith("---")) {
                if (currentTransaction.length() > 0) {
                    transactions.add(currentTransaction.toString());
                    currentTransaction.setLength(0);
                }
            } else {
                currentTransaction.append(line).append("\n");
            }
        }

        if (currentTransaction.length() > 0) {
            transactions.add(currentTransaction.toString());
        }

    } catch (IOException ex) {
        JOptionPane.showMessageDialog(
            this,
            "Unable to load mini statement."
        );
        return;
    }

    StringBuilder statement = new StringBuilder();

    statement.append("          MINI STATEMENT\n");
    statement.append("==============================\n\n");

    int start = Math.max(0, transactions.size() - 5);

    for (int i = start; i < transactions.size(); i++) {
        statement.append(transactions.get(i));
        statement.append("------------------------------\n");
    }

    JTextArea textArea = new JTextArea(18, 40);
    textArea.setEditable(false);
    textArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
    textArea.setText(statement.toString());

    JScrollPane scrollPane = new JScrollPane(textArea);

    JOptionPane.showMessageDialog(
        this,
        scrollPane,
        "Mini Statement",
        JOptionPane.PLAIN_MESSAGE
    );
}

private void changePIN() {

    String currentPIN = JOptionPane.showInputDialog(
        this,
        "Enter your current PIN:",
        "Change PIN",
        JOptionPane.QUESTION_MESSAGE
    );

    if (currentPIN == null) return;

    if (!account.validatePIN(currentPIN)) {
        JOptionPane.showMessageDialog(
            this,
            "Incorrect current PIN!",
            "Error",
            JOptionPane.ERROR_MESSAGE
        );
        return;
    }

    String newPIN = JOptionPane.showInputDialog(
        this,
        "Enter your new 4-digit PIN:"
    );

    if (newPIN == null) return;

    if (!newPIN.matches("\\d{4}")) {
        JOptionPane.showMessageDialog(
            this,
            "PIN must contain exactly 4 digits!",
            "Invalid PIN",
            JOptionPane.WARNING_MESSAGE
        );
        return;
    }

    String confirmPIN = JOptionPane.showInputDialog(
        this,
        "Confirm your new PIN:"
    );

    if (confirmPIN == null) return;

    if (!newPIN.equals(confirmPIN)) {
        JOptionPane.showMessageDialog(
            this,
            "PINs do not match!",
            "Error",
            JOptionPane.ERROR_MESSAGE
        );
        return;
    }

    try {
        java.util.List<Account> accounts =
            AccountStorage.loadAccounts();

        Account savedAccount = findSavedAccount(accounts);

        if (savedAccount == null) {
            JOptionPane.showMessageDialog(
                this,
                "Account not found!"
            );
            return;
        }

        savedAccount.setPin(newPIN);

        AccountStorage.saveAccounts(accounts);

        account.setPin(newPIN);

        JOptionPane.showMessageDialog(
            this,
            "Your PIN has been changed successfully!",
            "Success",
            JOptionPane.INFORMATION_MESSAGE
        );

    } catch (IOException ex) {
        JOptionPane.showMessageDialog(
            this,
            "Unable to save the new PIN: " + ex.getMessage(),
            "Error",
            JOptionPane.ERROR_MESSAGE
        );
    }
}

private void showAccountDetails() {

    String details =
        "          ACCOUNT DETAILS\n" +
        "================================\n\n" +
        "Account Holder : " + account.getCustomerName() + "\n\n" +
        "Account Number: " + account.getAccountNumber() + "\n\n" +
        "Account Type  : " + account.getAccountType() + "\n\n" +
        "Current Balance: Rs. " + account.getBalance() + "\n\n" +
        "================================";

    JTextArea textArea = new JTextArea(details);

    textArea.setEditable(false);
    textArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
    textArea.setBackground(new Color(248, 250, 252));
    textArea.setBorder(
        javax.swing.BorderFactory.createEmptyBorder(15, 15, 15, 15)
    );

    JOptionPane.showMessageDialog(
        this,
        textArea,
        "Account Details",
        JOptionPane.INFORMATION_MESSAGE
    );
}

private void logout() {

    int choice = JOptionPane.showConfirmDialog(
        this,
        "Are you sure you want to logout?",
        "Confirm Logout",
        JOptionPane.YES_NO_OPTION,
        JOptionPane.QUESTION_MESSAGE
    );

    if (choice == JOptionPane.YES_OPTION) {

        JOptionPane.showMessageDialog(
            this,
            "You have been logged out successfully!",
            "Logout",
            JOptionPane.INFORMATION_MESSAGE
        );

        dispose();

        new LoginFrame();
    }
}


}
