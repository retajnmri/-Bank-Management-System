package CS102_Project242;
//this acc has no transfer limit and get interst for ecah deposit 2% of the amount being depoited
import java.io.Serializable;

public class BusinessAccount extends Account implements Serializable {

    public BusinessAccount(double balance, String accountNumber) {
        super(balance, accountNumber);
    }

    @Override
    public void deposit(double amount) {

        double interst=amount*Admin.BUSINESS_DEPOSIT_BONUS;
        double total=amount+interst;
        balance+=total;
        System.out.println("Business Account: Added 2% interest: " + interst);
        System.out.println("\nThe Business Account balance has been updated to: " + balance);
    }

    @Override
    public void withdraw(double amount) {
        if(balance >= amount) {
            balance -= amount;
            System.out.println("\nThe balance has been updated to " + balance);
            System.out.println("\nthe amount withdrwan is: " + amount);
        }
        else {
            System.out.println("Insufficient funds!");
        }

    }
    public boolean cantranfer(double amount) {
        return true; // Business accounts always can transfer
    }
}
