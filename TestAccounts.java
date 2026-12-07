
import model.Account;
import model.SavingsAccount;
import model.CurrentAccount;
import exception.InsufficientBalanceException;

public class TestAccounts {

    public static void main(String[] args) {

        Account account1 = new SavingsAccount(
            "1001", "Rahul", "1234", 5000
        );

        Account account2 = new CurrentAccount(
            "1002", "Arun", "5678", 5000
        );

        System.out.println("===== RUNTIME POLYMORPHISM =====");

        System.out.println("\nAccount Type: "
                + account1.getAccountType());

        try {
            account1.withdraw(4500);
        } catch (InsufficientBalanceException e) {
            System.out.println("Withdrawal failed: " + e.getMessage());
        }

        System.out.println("Balance: Rs. "
                + account1.getBalance());

        System.out.println("\nAccount Type: "
                + account2.getAccountType());

        try {
            account2.withdraw(4500);
        } catch (InsufficientBalanceException e) {
            System.out.println("Withdrawal failed: " + e.getMessage());
        }

        System.out.println("Balance: Rs. "
                + account2.getBalance());
    }
}
