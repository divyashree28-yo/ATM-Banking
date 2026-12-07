
package model;
import exception.InsufficientBalanceException;
public class CurrentAccount extends Account {

    public CurrentAccount(String accountNumber,
                          String customerName,
                          String pin,
                          double balance) {

        super(accountNumber, customerName, pin, balance);
    }

    public String getAccountType() {
        return "Current Account";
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

    super.withdraw(amount);
}

}
