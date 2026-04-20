package CS102_Project242;
import java.io.Serializable;
import java.util.*;

public class Employee extends User implements Serializable {

    public Employee(String username, String password, int age) {
        super(username, password, age);
    }
    @Override
    public void showMenu() {
        System.out.println("\nEmployee Menu");
        System.out.println("\nPress 1 To View Customer Accounts!");
        System.out.println("\nPress 2 To Create Customer Accounts!");
        System.out.println("\nPress 3 To Delete Customer Accounts!");
        System.out.println("\nPress 4 To Generate Reports! ");
        System.out.println("\nPress 5 to Logout");
        System.out.println("\n-------------------------------------------------------------------------------------------");

    }
    public void options(int option,List<User>userlist) {
        switch (option) {
            case 1:
                viewCustomerAccounts(userlist);
                break;
                case 2:
                    createCustomerAccounts(userlist);
                    break;
                    case 3:
                        deleteuser(userlist);
                        break;
                        case 4:
                            generateReports(userlist);
                            break;
                        default:
                            System.out.println("Invalid Option");
                            break;

        }

    }
    public void viewCustomerAccounts(List<User>userlist) {
        for(User user : userlist) {

            if (user instanceof Customer) {
                Customer com = (Customer) user;
                System.out.println("\nThe Customer is " + com.getUsername());
//if customer is in the list get the username
                for (Account acc:com.accounts){
                    System.out.println(acc);//with user type
                }
            }
        }
    }
    public void createCustomerAccounts(List<User>userlist) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter Customer Username");
        String username= input.nextLine();
        System.out.println("Enter Customer Password");
        String password= input.nextLine();

        System.out.println("\nEnter 1 To Add Student Account, 2 To Add Business Account, 3 To Add EveryDay Account and 4 2 To Add Saving Account ");
        int acctype= input.nextInt();
        input.nextLine();

        System.out.println("Enter Customer Age");
        int age= input.nextInt();
        input.nextLine();

        if(age>=18&&acctype==1){

            System.out.println("Enter The Account Number: ");
            String accnum=input.nextLine();

            Customer customer=new Customer(username,password,age);

            customer.addaccount(new StudentAccount(0,accnum));
            userlist.add(customer);
//add cutomer of type student
            CS102_Project242.Main.saveData();//save data
            System.out.println("New Student Customer Account has been created!");
        }
        else if(age>=18&&acctype==2){

            System.out.println("Enter The Account Number: ");
            String accnum=input.nextLine();

            Customer customer=new Customer(username,password,age);

            customer.addaccount(new BusinessAccount(0,accnum));
            userlist.add(customer);

            CS102_Project242.Main.saveData();//save data
            System.out.println("New Business Customer Account has been created!");
        }
        else if(age>=18&&acctype==3){

            System.out.println("Enter The Account Number: ");
            String accnum=input.nextLine();

            Customer customer=new Customer(username,password,age);

            customer.addaccount(new EveryDayAccount(0,accnum));
            userlist.add(customer);

            CS102_Project242.Main.saveData();
            System.out.println("New EveryDay Customer Account has been created!");
        }
        else if(age>=18&&acctype==4){

            System.out.println("Enter The Account Number: ");
            String accnum=input.nextLine();

            Customer customer=new Customer(username,password,age);

            customer.addaccount(new SavingAccount(0,accnum));
            userlist.add(customer);

            CS102_Project242.Main.saveData();
            System.out.println("New Saving Customer Account has been created!");
        }
        else {
            System.out.println("Invalid Option");
            }

    }
    public void deleteuser(List<User> users){
        Scanner input=new Scanner(System.in);
        System.out.println("Enter Customer Username: ");
        String username = input.nextLine();
        User com = null;//creating new obj but null to put in it the user
        for (User u : users) {
            if (u.getUsername().equals(username)&& u instanceof Customer) {
                com = u;
                break;
            }


        }
//if there is a customer delete it
        if (com != null) {
            users.remove(com);
            CS102_Project242.Main.saveData();
            System.out.println("\nCustomer has been deleted!");

        }
        else {
            System.out.println("\nCustomer is not found\nIf User IS An Admin Or Employee It Can Not Be Deleted");
        }
    }

    public void generateReports(List<User>userlist) {
        System.out.println("Financial Reports");

        for(User user : userlist) {

            if(user instanceof Customer) {
                Customer com = (Customer) user;
                System.out.println("The Customer is " + com.getUsername());
                for (Account acc:com.accounts){
                    System.out.println("Account Number is: " + acc.getAccountNumber());
                    System.out.println("The Balance is: " + acc.getBalance()+" SAR");
                }
                if(!com.transfaer.isEmpty()){
                    System.out.println("The Transactions: ");
                    for(String tran:com.transfaer){
                        System.out.println(tran);
                    }
                }
                else {
                    System.out.println("  No transactions found.");
                }
            }

        }

    }

}
