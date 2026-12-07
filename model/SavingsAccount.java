
package model;
import exception.InsufficientBalanceException;
public class SavingsAccount extends Account {

    public SavingsAccount(String accountNumber,
                          String customerName,
                          String pin,
                          double balance) {

        super(accountNumber, customerName, pin, balance);
    }

    public String getAccountType() {
        return "Savings Account";
    }

    // Method Overriding
   

@Override
public void withdraw(double amount)
        throws InsufficientBalanceException {

    if (amount <= 0) {
        System.out.println("Invalid withdrawal amount!");
        return;
    }

    if (amount > getBalance()) {
        throw new InsufficientBalanceException(
            "Insufficient account balance!"
        );
    }

    if (getBalance() - amount < 1000) {
        throw new InsufficientBalanceException(
            "Minimum balance of Rs. 1000 required."
        );
    }

    super.withdraw(amount);
}

}
