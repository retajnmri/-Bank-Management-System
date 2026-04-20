package CS102_Project242;
//this acc can not transfer but can deposit and withdraw

import java.io.Serializable;
public class SavingAccount extends Account implements Serializable {
    public SavingAccount(double balance, String accountNumber) {
        super(balance, accountNumber);
    }
    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("The balance has been updated to " + balance);
    }
    @Override
    public void withdraw(double amount) {
        if(balance >= amount) {
            balance -= amount;
            System.out.println("The balance has been updated to " + balance);
            System.out.println("the amount withdrawl is: " + amount);
        }
        else {
            System.out.println("Insufficient funds!");
        }
    }
    public boolean cantranfer(double amount) {
        return false; // Saving accounts can't transfer
    }


}