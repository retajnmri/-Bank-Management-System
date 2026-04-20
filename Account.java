package CS102_Project242;

import java.io.Serializable;

public abstract class Account implements Serializable {

    double balance;
    String accountNumber;

    public Account(double balance, String accountNumber) {
        this.balance = balance;
        this.accountNumber = accountNumber;

    }
//getters and setters
    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }
public abstract void deposit(double amount);

    public abstract void withdraw(double amount);
//check if the account numbers are equal
    @Override
    public boolean equals(Object o) {
        if(this == o) return true;
        if(o == null || getClass() != o.getClass()) return false;
        Account account = (Account) o;
        return accountNumber.equals(account.accountNumber);
    }
    //to make sure each acc is unique based on it is acc number
    @Override
    public int hashCode() {
        return accountNumber.hashCode();

    }
    //to print the acc number and balance (basic info of the user)
    @Override
    public String toString() {
        return "Account Number: " + accountNumber + ", Balance: " + balance + " SAR";
    }

}
