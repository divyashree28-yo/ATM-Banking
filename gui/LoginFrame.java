
package gui;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.io.IOException;

import model.Account;
import model.SavingsAccount;
import model.CurrentAccount;
import service.AccountStorage;

public class LoginFrame extends JFrame {

    private final Color navy = new Color(23, 43, 77);
    private final Color blue = new Color(57, 116, 216);
    private final Color light = new Color(244, 246, 250);
    private final Color grey = new Color(100, 116, 139);

    private JTextField accountField;
    private JPasswordField pinField;

    public LoginFrame() {

        setTitle("ATM Banking Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setResizable(true);

        JPanel main = new JPanel(new GridLayout(1, 2));

        // LEFT PANEL
        JPanel left = new JPanel();
        left.setBackground(navy);
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        left.setBorder(BorderFactory.createEmptyBorder(
            50, 45, 50, 35
        ));

        JLabel brand = new JLabel("ATM BANKING");
        brand.setForeground(Color.WHITE);
        brand.setFont(new Font("Arial", Font.BOLD, 40));

        JLabel subtitle = new JLabel("MANAGEMENT SYSTEM");
        subtitle.setForeground(new Color(180, 200, 230));
        subtitle.setFont(new Font("Arial", Font.PLAIN, 19));

        JLabel description = new JLabel(
            "<html>Simple, secure and convenient<br>" +
            "banking at your fingertips.</html>"
        );
        description.setForeground(Color.WHITE);
        description.setFont(new Font("Arial", Font.PLAIN, 21));

        // Vertically center the branding content
left.add(Box.createVerticalGlue());

left.add(createBankIcon());
left.add(Box.createVerticalStrut(22));

left.add(brand);
left.add(Box.createVerticalStrut(12));
left.add(subtitle);
left.add(Box.createVerticalStrut(40));
left.add(description);

left.add(Box.createVerticalGlue());

        // RIGHT PANEL
        JPanel right = new JPanel();
        right.setBackground(Color.WHITE);
        right.setLayout(new BoxLayout(right, BoxLayout.Y_AXIS));
        right.setBorder(BorderFactory.createEmptyBorder(
            95, 55, 50, 55
        ));

        JLabel welcome = new JLabel("Welcome Back");
        welcome.setFont(new Font("Arial", Font.BOLD, 28));
        welcome.setForeground(navy);

        JLabel instruction = new JLabel(
            "Please login to your account"
        );
        instruction.setFont(new Font("Arial", Font.PLAIN, 14));
        instruction.setForeground(grey);

        JLabel accountLabel = new JLabel("Account Number");
        styleLabel(accountLabel, navy);

        accountField = new JTextField();
        styleField(accountField, light);

        JLabel pinLabel = new JLabel("PIN");
        styleLabel(pinLabel, navy);

        pinField = new JPasswordField();
        styleField(pinField, light);

        JButton loginButton = createButton("LOGIN");
        JButton signupButton = new JButton("CREATE NEW ACCOUNT");
        JButton forgotPinButton = new JButton("Forgot PIN?");

        signupButton.setFont(new Font("Arial", Font.BOLD, 14));
        signupButton.setForeground(blue);
        signupButton.setBackground(Color.WHITE);
        signupButton.setFocusPainted(false);
        signupButton.setBorder(BorderFactory.createLineBorder(blue));
        signupButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        signupButton.setMaximumSize(new Dimension(340, 43));
 
        loginButton.addActionListener(e -> loginUser());
        signupButton.addActionListener(e -> showSignUp());
        forgotPinButton.addActionListener(e -> resetPIN());
        right.add(welcome);
        right.add(Box.createVerticalStrut(10));
        right.add(instruction);
        right.add(Box.createVerticalStrut(35));

        right.add(accountLabel);
        right.add(Box.createVerticalStrut(8));
        right.add(accountField);
        right.add(Box.createVerticalStrut(20));

        right.add(pinLabel);
        right.add(Box.createVerticalStrut(8));
        right.add(pinField);
        right.add(Box.createVerticalStrut(25));

        right.add(loginButton);
right.add(Box.createVerticalStrut(10));

forgotPinButton.setFont(new Font("Arial", Font.PLAIN, 13));
forgotPinButton.setForeground(blue);
forgotPinButton.setBackground(Color.WHITE);
forgotPinButton.setBorderPainted(false);
forgotPinButton.setFocusPainted(false);
forgotPinButton.setAlignmentX(Component.LEFT_ALIGNMENT);
forgotPinButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

right.add(forgotPinButton);

right.add(Box.createVerticalStrut(10));
right.add(signupButton);

        main.add(left);
        main.add(right);

        add(main);
        setVisible(true);
    }

    // LOGIN FUNCTION
    private void loginUser() {

        String enteredAccount = accountField.getText().trim();
        String enteredPin = new String(pinField.getPassword());

        if (enteredAccount.isEmpty() || enteredPin.isEmpty()) {
            JOptionPane.showMessageDialog(
                this, "Please enter account number and PIN."
            );
            return;
        }

        try {

            List<Account> accounts = AccountStorage.loadAccounts();
            Account loggedInAccount = null;

            for (Account account : accounts) {

                if (account.getAccountNumber().equals(enteredAccount)
                    && account.validatePIN(enteredPin)) {

                    loggedInAccount = account;
                    break;
                }
            }

            if (loggedInAccount != null) {

                JOptionPane.showMessageDialog(
                    this, "Login Successful!"
                );

                new DashboardFrame(loggedInAccount);
                dispose();

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "Invalid Account Number or PIN.",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE
                );

                pinField.setText("");
            }

        } catch (IOException ex) {

            JOptionPane.showMessageDialog(
                this, "Unable to load account information."
            );
            ex.printStackTrace();
        }
    }

    // SIGN UP FUNCTION
    private void showSignUp() {

        JTextField nameField = new JTextField(15);
        JTextField newAccountField = new JTextField(15);

        JPasswordField newPinField = new JPasswordField(15);
        JPasswordField confirmPinField = new JPasswordField(15);

        JComboBox<String> accountTypeBox = new JComboBox<>(
            new String[]{"Savings Account", "Current Account"}
        );

        JTextField depositField = new JTextField(15);

        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 12));

        panel.add(new JLabel("Full Name:"));
        panel.add(nameField);

        panel.add(new JLabel("Account Number:"));
        panel.add(newAccountField);

        panel.add(new JLabel("Create 4-digit PIN:"));
        panel.add(newPinField);

        panel.add(new JLabel("Confirm PIN:"));
        panel.add(confirmPinField);

        panel.add(new JLabel("Account Type:"));
        panel.add(accountTypeBox);

        panel.add(new JLabel("Initial Deposit (Rs.):"));
        panel.add(depositField);

        int result = JOptionPane.showConfirmDialog(
            this,
            panel,
            "Create New Account",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        String name = nameField.getText().trim();
        String accountNumber = newAccountField.getText().trim();

        String pin = new String(newPinField.getPassword());
        String confirmPin = new String(confirmPinField.getPassword());

        String accountType =
            (String) accountTypeBox.getSelectedItem();

        String depositText = depositField.getText().trim();

        // VALIDATION
        if (name.isEmpty() || accountNumber.isEmpty()
                || pin.isEmpty() || confirmPin.isEmpty()
                || depositText.isEmpty()) {

            JOptionPane.showMessageDialog(
                this, "Please fill in all the fields."
            );
            return;
        }

        if (!pin.matches("\\d{4}")) {
            JOptionPane.showMessageDialog(
                this, "PIN must contain exactly 4 digits."
            );
            return;
        }

        if (!pin.equals(confirmPin)) {
            JOptionPane.showMessageDialog(
                this, "PINs do not match."
            );
            return;
        }

        try {

            double initialDeposit = Double.parseDouble(depositText);

            if (!Double.isFinite(initialDeposit)
                    || initialDeposit <= 0) {

                JOptionPane.showMessageDialog(
                    this, "Enter a valid positive deposit amount."
                );
                return;
            }

            List<Account> accounts = AccountStorage.loadAccounts();

            // CHECK FOR DUPLICATE ACCOUNT NUMBER
            for (Account existingAccount : accounts) {

                if (existingAccount.getAccountNumber()
                        .equals(accountNumber)) {

                    JOptionPane.showMessageDialog(
                        this,
                        "This account number is already registered.",
                        "Registration Failed",
                        JOptionPane.ERROR_MESSAGE
                    );
                    return;
                }
            }

            // CREATE ACCOUNT
            Account newAccount;

            if ("Savings Account".equals(accountType)) {

                newAccount = new SavingsAccount(
                    accountNumber, name, pin, initialDeposit
                );

            } else {

                newAccount = new CurrentAccount(
                    accountNumber, name, pin, initialDeposit
                );
            }

            accounts.add(newAccount);

            // SAVE ACCOUNT
            AccountStorage.saveAccounts(accounts);

            JOptionPane.showMessageDialog(
                this,
                "Account created successfully!\n\n" +
                "Account Number: " + accountNumber +
                "\nYou can now login using your new credentials.",
                "Registration Successful",
                JOptionPane.INFORMATION_MESSAGE
            );

            accountField.setText(accountNumber);
            pinField.setText("");

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                this, "Please enter a valid deposit amount."
            );

        } catch (IOException ex) {

            JOptionPane.showMessageDialog(
                this,
                "Unable to create account: " + ex.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
    
// FORGOT PIN / RESET PIN FUNCTION
private void resetPIN() {

    JTextField accountNumberField = new JTextField(15);
    JTextField nameField = new JTextField(15);

    JPasswordField newPinField = new JPasswordField(15);
    JPasswordField confirmPinField = new JPasswordField(15);

    JPanel panel = new JPanel(new GridLayout(4, 2, 10, 12));

    panel.add(new JLabel("Account Number:"));
    panel.add(accountNumberField);

    panel.add(new JLabel("Full Name:"));
    panel.add(nameField);

    panel.add(new JLabel("New 4-digit PIN:"));
    panel.add(newPinField);

    panel.add(new JLabel("Confirm New PIN:"));
    panel.add(confirmPinField);

    int result = JOptionPane.showConfirmDialog(
        this,
        panel,
        "Reset Your PIN",
        JOptionPane.OK_CANCEL_OPTION,
        JOptionPane.PLAIN_MESSAGE
    );

    if (result != JOptionPane.OK_OPTION) {
        return;
    }

    String accountNumber = accountNumberField.getText().trim();
    String name = nameField.getText().trim();

    String newPin = new String(newPinField.getPassword());
    String confirmPin = new String(confirmPinField.getPassword());

    // VALIDATION
    if (accountNumber.isEmpty() || name.isEmpty()
            || newPin.isEmpty() || confirmPin.isEmpty()) {

        JOptionPane.showMessageDialog(
            this, "Please fill in all the fields."
        );
        return;
    }

    if (!newPin.matches("\\d{4}")) {
        JOptionPane.showMessageDialog(
            this, "PIN must contain exactly 4 digits."
        );
        return;
    }

    if (!newPin.equals(confirmPin)) {
        JOptionPane.showMessageDialog(
            this, "PINs do not match."
        );
        return;
    }

    try {

        List<Account> accounts = AccountStorage.loadAccounts();

        Account matchingAccount = null;

        // VERIFY ACCOUNT NUMBER AND CUSTOMER NAME
        for (Account account : accounts) {

            if (account.getAccountNumber().equals(accountNumber)
                    && account.getCustomerName().equalsIgnoreCase(name)) {

                matchingAccount = account;
                break;
            }
        }

        if (matchingAccount == null) {

            JOptionPane.showMessageDialog(
                this,
                "Account number or customer name is incorrect.",
                "Verification Failed",
                JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        // UPDATE PIN
        matchingAccount.setPin(newPin);

        // SAVE UPDATED ACCOUNT DETAILS
        AccountStorage.saveAccounts(accounts);

        JOptionPane.showMessageDialog(
            this,
            "PIN reset successfully!\nYou can now login using your new PIN.",
            "Success",
            JOptionPane.INFORMATION_MESSAGE
        );

        accountField.setText(accountNumber);
        pinField.setText("");

    } catch (IOException ex) {

        JOptionPane.showMessageDialog(
            this,
            "Unable to reset PIN: " + ex.getMessage(),
            "Error",
            JOptionPane.ERROR_MESSAGE
        );

        ex.printStackTrace();
    }
}

private JPanel createBankIcon() {

    JPanel icon = new JPanel() {

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            // Increase icon drawing size
            g2.scale(1.4, 1.4);

            g2.setColor(new Color(180, 200, 230));
            g2.setStroke(new BasicStroke(
                3f,
                BasicStroke.CAP_ROUND,
                BasicStroke.JOIN_ROUND
            ));

            // Roof
            int[] x = {8, 32, 56};
            int[] y = {22, 8, 22};

            g2.drawPolyline(x, y, 3);

            // Top and bottom lines
            g2.drawLine(10, 25, 54, 25);
            g2.drawLine(8, 51, 56, 51);
            g2.drawLine(6, 57, 58, 57);

            // Bank pillars
            g2.drawLine(17, 29, 17, 47);
            g2.drawLine(28, 29, 28, 47);
            g2.drawLine(40, 29, 40, 47);
            g2.drawLine(51, 29, 51, 47);

            g2.dispose();
        }
    };

    icon.setOpaque(false);
    icon.setPreferredSize(new Dimension(90, 90));
    icon.setMinimumSize(new Dimension(90, 90));
    icon.setMaximumSize(new Dimension(90, 90));
    icon.setAlignmentX(Component.LEFT_ALIGNMENT);

    return icon;
}

    private JButton createButton(String text) {

        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 15));
        button.setForeground(Color.WHITE);
        button.setBackground(blue);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        Dimension buttonSize = new Dimension(340, 45);

button.setPreferredSize(buttonSize);
button.setMinimumSize(buttonSize);
button.setMaximumSize(buttonSize);

        return button;
    }

    private void styleLabel(JLabel label, Color color) {
        label.setFont(new Font("Arial", Font.BOLD, 14));
        label.setForeground(color);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    private void styleField(JTextField field, Color background) {

    field.setFont(new Font("Arial", Font.PLAIN, 15));

    Dimension fieldSize = new Dimension(340, 45);

    field.setPreferredSize(fieldSize);
    field.setMinimumSize(fieldSize);
    field.setMaximumSize(fieldSize);

    field.setAlignmentX(Component.LEFT_ALIGNMENT);
    field.setBackground(background);

    field.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(
            new Color(220, 226, 235)
        ),
        BorderFactory.createEmptyBorder(8, 10, 8, 10)
    ));
}

    public static void main(String[] args) {
        SwingUtilities.invokeLater(LoginFrame::new);
    }
}
