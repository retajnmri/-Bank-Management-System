package CS102_Project242;

import java.io.Serializable;
//This Account cant transfer more than 1000 SAR without fees
public class StudentAccount extends Account implements Serializable {

    public StudentAccount(double balance, String accountNumber) {
        super(balance, accountNumber);
    }

    //despoite and withdraw methods overrided from account class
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

    public boolean cantranfer(double amount) {//return false if student transfer more than 1000
        return amount <= Admin.STUDENT_TRANSFER_LIMIT;
    }
}
