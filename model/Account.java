
package model;
import exception.InsufficientBalanceException;
// Abstract parent class
public abstract class Account {

    // Private data members
    private String accountNumber;
    private String customerName;
    private String pin;
    private double balance;

    // Constructor
    public Account(String accountNumber, String customerName,
                   String pin, double balance) {

        this.accountNumber = accountNumber;
        this.customerName = customerName;
        this.pin = pin;
        this.balance = balance;
    }

    // Abstract method
    public abstract String getAccountType();

    // Getter methods
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public double getBalance() {
        return balance;
    }

    // Setter method
    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        }
    }

    // Display account details
    public void displayAccountDetails() {

        System.out.println("Account Number: " + accountNumber);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Account Type: " + getAccountType());
        System.out.println("Balance: Rs. " + balance);
    }

    // Deposit money
    public void deposit(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid deposit amount!");
        } else {
            balance = balance + amount;
            System.out.println("Deposit successful!");
        }
    }

    // Withdraw money
    
public void withdraw(double amount)
        throws InsufficientBalanceException {

    if (amount <= 0) {
        System.out.println("Invalid withdrawal amount!");
        return;
    }

    if (amount > balance) {
        throw new InsufficientBalanceException(
            "Insufficient balance! Your balance is Rs. " + balance
        );
    }

    balance -= amount;

    System.out.println("Withdrawal successful!");
}


    // Verify ATM PIN
    public boolean validatePIN(String enteredPIN) {

        return pin.equals(enteredPIN);
    }
    // Get current PIN
public String getPin() {
    return pin;
}

// Update PIN
public void setPin(String newPin) {
    this.pin = newPin;
}
}
