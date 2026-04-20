package CS102_Project242;

import java.io.Serializable;
public class EveryDayAccount extends Account implements Serializable{
    static final double tranferlimit = 5000;
    static final double transferfee=0.02;
    public EveryDayAccount(double balance, String accountNumber) {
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
            System.out.println("the amount withdrawn is: " + amount);
        }
        else {
            System.out.println("Insufficient funds!");
        }
    }
    public double transferfee(double amount) {

        return amount*Admin.EVERYDAY_TRANSFER_FEE;//tranfer limit by admin
    }

    public boolean cantranfer(double amount) {//return false if transfer more than 5000
        return amount <= Admin.EVERYDAY_TRANSFER_LIMIT&& (amount+transferfee(amount))<=balance;
    }

    public void applytranferfee(double amount) {
        double fee=transferfee(amount);
        balance=balance-fee;
        System.out.println("2% transfer fee applied "+fee);


    }//apply the transfer fee
}
