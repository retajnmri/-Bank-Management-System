package CS102_Project242;


import java.io.Serializable;
import  java.util.*;
import java.util.HashSet;
import java.util.Set;

public class Admin extends User implements Serializable {
    //all tansfer limits for diffrent acc types
    public static final double EVERYDAY_TRANSFER_FEE = 0.02;
    public static final double BUSINESS_DEPOSIT_BONUS = 0.02;
    public static final double STUDENT_TRANSFER_LIMIT = 1000;
    public static final double BUSINESS_TRANSFER_LIMIT = 10000;
    public static final double EVERYDAY_TRANSFER_LIMIT = 5000;
    public static final double SAVING_TRANSFER_LIMIT = 0;

    public static final double max_trancpation=1000;
    public Set<String> acctypes=new HashSet<>();//saving acc types

    public Admin(String username, String password, int age) {
        super(username, password, age);
        acctypes.add("Student");
        acctypes.add("Business");
        acctypes.add("Everyday");
        acctypes.add("Saving");
    }
    @Override
    public void showMenu() {
        System.out.println("\nPress 1 To Manage User Accounts (Both Customers and Employee)!");
        System.out.println("\nPress 2 To View All Transactions!");
        System.out.println("\nPress 3 To Manage System Settings!");
        System.out.println("\nPress 4 to Logout");
        System.out.println("\n-------------------------------------------------------------------------------------------");
    }
    public void options(int option,List<User>users) {
        switch (option) {
            case 1:
                manageusers(users);
                break;
            case 2:
                viewAllTransactions(users);
                break;
            case 3:
                viewAccountTypes_andlimits();
                break;
            default:
                System.out.println("Invalid Option");
                break;

        }

    }

    public void manageusers(List<User>users){//to add, uppdate or delete users
        Scanner input=new Scanner(System.in);
        System.out.println("\nThe Users In The System Are: ");
        for(int i=0;i<users.size();i++){
            System.out.println((i+1)+". "+users.get(i).getUsername()+" "+ "("+users.get(i).getClass().getSimpleName()+")");
        }
        System.out.println("\nChoose an option: Press 1 To Add, Press 2 To Update, Press 3 To Delete, Press 0 To Cancel");
        int option = Integer.parseInt(input.nextLine());
        switch (option) {
            case 1:
                adduser(users);
                break;
            case 2:
                updateuser(users);
                break;
            case 3:
                deleteuser(users);
                break;
                case 0:
                    break;
            default:
                System.out.println("\nInvalid Option");
                break;

        }
    }
    public void adduser(List<User>users){
        Scanner input=new Scanner(System.in);

        System.out.println("\nTo Add New User Enter 1 for Customers, 2 for Employees");

        int t=input.nextInt();
        input.nextLine();

        if(t==1){
            System.out.println("\nEnter Username");
           String username= input.nextLine();
           System.out.println("\nEnter Password");
           String password= input.nextLine();

            System.out.println("\nEnter 1 To Add Student Account, 2 To Add Business Account, 3 To Add EveryDay Account and 4 To Add Saving Account ");
            int acctype= input.nextInt();
            input.nextLine();

            System.out.println("Enter Age");
            int age= input.nextInt();
            input.nextLine();
//-------------------------------------student Acc----------------------------------------------------------------------------
            if(age>=18&&acctype==1){

                System.out.println("\nEnter The Account Number: ");
            String accnum=input.nextLine();

                Customer customer=new Customer(username,password,age);

            customer.addaccount(new StudentAccount(0,accnum));
                users.add(customer);

            CS102_Project242.Main.saveData();
            System.out.println("\nThe new Customer has been created!");
                System.out.println("\n-------------------------------------------------------------------------------------------");
            }
            //--------------------------------------bus ACC--------------------------------------------------
            else if(age>=18&&acctype==2){
                System.out.println("Enter The Account Number: ");
                String accnum=input.nextLine();


                Customer customer=new Customer(username,password,age);
                users.add(customer);
                customer.addaccount(new BusinessAccount(0,accnum));

                CS102_Project242.Main.saveData();
                System.out.println("The new Customer has been created!");
            }
            //--------------------------------Everyday Acc---------------------------------------------
            else if(age>=18&&acctype==3){
                System.out.println("Enter The Account Number: ");
                String accnum=input.nextLine();


                Customer customer=new Customer(username,password,age);
                users.add(customer);
                customer.addaccount(new EveryDayAccount(0,accnum));

                CS102_Project242.Main.saveData();
                System.out.println("The new Customer has been created!");
            }
//-------------------------------------saving Acc-----------------------------------------------------------------------------
            else if(age>=18&&acctype==4){
                System.out.println("Enter The Account Number: ");
                String accnum=input.nextLine();


                Customer customer=new Customer(username,password,age);
                users.add(customer);
                customer.addaccount(new SavingAccount(0,accnum));

                CS102_Project242.Main.saveData();
                System.out.println("The new Customer has been created!");
            }
            else{
                System.out.println("Customer Account Can Not Be Created");
            }

        }
        else if(t==2){
            System.out.println("Enter Username");
            String username= input.nextLine();
            System.out.println("Enter Password");
            String password= input.nextLine();
            System.out.println("Enter Age");
            int age= input.nextInt();
            users.add(new Employee(username, password, age));
            CS102_Project242.Main.saveData();
            System.out.println("The new Employee has been created!");
        }
        else{
            System.out.println("Invalid Input");
        }
    }
    public void updateuser(List<User>users) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter username: ");
        String oldusername = input.nextLine();
        User user = null;
        for (User u : users) {
            if (u.getUsername().equals(oldusername)) {

                user = u;
                break;
            }
        }
        if (user != null) {
            System.out.println("Enter New Username");
            String newusername = input.nextLine();
            System.out.println("Enter New Password");
            String newpassword = input.nextLine();
            user.setUsername(newusername);
            user.setPassword(newpassword);
            CS102_Project242.Main.saveData();
            System.out.println("User has been updated!");

        } else {
            System.out.println("User is not found");
        }
    }
    public void deleteuser(List<User>users){
        Scanner input=new Scanner(System.in);
        System.out.println("Enter username: ");
        String username = input.nextLine();
        User user = null;
        for (User u : users) {
            if (u.getUsername().equals(username)&& !(u instanceof Admin)) {
                user = u;
                break;
            }

        }
        if (user != null) {
            users.remove(user);
            CS102_Project242.Main.saveData();
        System.out.println("User has been deleted!");

        }
        else {
            System.out.println("User is not found\nIf User IS An Admin It Can Not Be Deleted");
        }
    }


    public void viewAllTransactions(List<User>users){
        for(User u:users){

            if(u instanceof Customer){
                Customer com = (Customer) u;
                System.out.println("Customer UserName: "+com.getUsername());
                if(!com.transfaer.isEmpty()){
                    for(String transcaption:com.transfaer){
                        System.out.println(transcaption);
                    }

                }
                else {
                    System.out.println("No transactions found");
                }
            }
        }
    }
    //to view all acc types
    public void viewAccountTypes_andlimits() {
        System.out.println("Allowed Account Types are: ");
        for (String type : acctypes) {
            System.out.println("* " + type);
        }

    }
}
