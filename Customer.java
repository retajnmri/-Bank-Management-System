package CS102_Project242;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.*;
public class Customer extends User implements Serializable {

    Set<Account> accounts ;//set for accounts
    ArrayList<String>transfaer;//list for transcapitons

    public Customer(String username, String password, int age){
        super(username, password, age);
        this.accounts=new HashSet<>();
        this.transfaer=new ArrayList<>();
    }
    @Override
    public void showMenu() {
        System.out.println("\nCustomers Menu");
        System.out.println("\nPress 1 to Deposit Money");
        System.out.println("\nPress 2 to Withdraw Money!");
        System.out.println("\nPress 3 to to view your balance!");
        System.out.println("\nPress 4 to Transfer Funds!");
        System.out.println("\nPress 5 to View Transaction History!");
        System.out.println("\nPress 6 to Logout");
        System.out.println("\n-------------------------------------------------------------------------------------------");

    }
    public void setaccounts(Set<Account> accounts) {
        this.accounts = accounts;
    }
    public void addaccount(Account account){
        accounts.add(account);
    }
    public void addtrancript(String trans){

        transfaer.add(trans);

    }
    //to display the transcriptions for each customer
    public void displaytrans(){
        if(transfaer.size()>0){//is it empty?
            System.out.println("\nThe Transaction History is: \n-------------------------------------------------------------------------------------------");

            for(int i=0;i<transfaer.size();i++){
                System.out.println(transfaer.get(i));
            }

        }
        else {
            System.out.println("\nNo transactions available");
        }
    }

}
