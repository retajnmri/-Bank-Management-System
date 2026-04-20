package CS102_Project242;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.*;
import java.time.LocalDateTime;
import java.io.*;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.ZoneId;


public class Main {
    static Scanner scanner = new Scanner(System.in);
    static ArrayList<User> users = new ArrayList<>();

public static void main(String[] args) {

loadData();//to save the data

    if (users.isEmpty()) {
        //here we just added some usersto try the project buutt!! the system can save the new accounts and oprations this is just for trying
        Admin admin = new Admin("a1", "123", 22);
        users.add(admin);
        Employee employee = new Employee("e1", "123", 30);
        users.add(employee);

        Customer customer = new Customer("lara", "123", 20);
        customer.addaccount(new StudentAccount(1000, "ACC123"));
        users.add(customer);

        Customer customer2 = new Customer("sara", "123", 20);
        customer2.addaccount(new BusinessAccount(2000, "ACC122"));
        users.add(customer2);

        Customer customer3 = new Customer("lolo", "123", 20);
        customer3.addaccount(new SavingAccount(1000, "ACC124"));
        users.add(customer3);
        Customer customer4 = new Customer("nora", "123", 20);
        customer4.addaccount(new EveryDayAccount(1000, "ACC111"));
        users.add(customer4);

        saveData();
    }
    loadData();
    System.out.println("Welcome to the Online Banking System!");
    while (true) {
        System.out.println("Enter your Username: ");

        String username = scanner.nextLine();
        System.out.println("Enter your Password: ");
        String password = scanner.nextLine();
        User user=checkuser(username);
        if(user!=null&&user.checkPassword(password)) {
            System.out.println("Welcome to the Online Banking System!\nLogin successful! "+username);
            userexitoption(user);
            saveData();
        }
        else {
            System.out.println("Invalid username or password");
        }
    }

}
//to download the data from the file and then use it for the next session
    static void loadData() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("users.dat"))) {
            users = (ArrayList<User>) in.readObject();
        } catch (Exception e) {
            System.out.println("No saved data found. Starting fresh.");
        }
    }
//to save data and any changes being on the users
    static void saveData() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("users.dat"))) {
            out.writeObject(users);
           // System.out.println("Saved to: " + new File("users.dat").getAbsolutePath());

        } catch (IOException e) {
            System.out.println("Error saving data.");
        }
    }

    static User checkuser(String username) {
        for (User user : users) {
            if (user.getUsername().equals(username)) {
                return user;

            }

        }
        return null;

    }

    static void userexitoption(User user) {
    while (true) {
        user.showMenu();
        System.out.println("Enter option: ");
        int option = Integer.parseInt(scanner.nextLine());
        if (user instanceof Customer) {
            Customer com = (Customer) user;
            if (option == 6) {
                System.out.println("Logged out successfully.\n");
                break;
            } else {
                customeroption(com, option);
            }
        }
        else if (user instanceof Employee ) {
            Employee e = (Employee) user;
            if (option == 5) break;
            e.options(option, users);

            } else if (user instanceof Admin) {
            Admin a = (Admin) user;
                if (option == 4) break;
            a.options(option, users);


        }
        }
    }

    static void customeroption(Customer com, int option){

        switch (option) {
            case 1:
                deposit(com);
                break;
                case 2:
                    withdraw(com);
                    break;
                    case 3:
                        displaybalance(com);
                        break;
                        case 4:
                            transferFunds(com);
                            break;
                            case 5:
                                com.displaytrans();
                                break;
            default:
                System.out.println("Invalid option");
                break;


        }
    }

    static Account findAccount(Customer c, String accNum) {
        for (Account acc : c.accounts) {
            if (acc.getAccountNumber().equals(accNum)) {
                return acc;
            }
        }
        return null;
    }
    static void deposit(Customer com) {
        System.out.println("Enter Your Account Number: ");
        String accountNumber = scanner.nextLine();
        Account acc = findAccount(com, accountNumber);
        if (acc == null) {
            System.out.println("Account Not Found");
        }
        else {
            System.out.println("Enter The Amount: ");
            double amount =Double.parseDouble(scanner.nextLine());
            acc.deposit(amount);
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            String time = ZonedDateTime.now(ZoneId.of("Asia/Riyadh")).format(formatter);//make the time based on riyadh
            com.addtrancript("-" + time + "- The Amount Deposited: " + amount + " to " + acc.getAccountNumber());
            saveData();
        }

    }

    static void withdraw(Customer com) {
        System.out.println("Enter Your Account Number: ");
        String accountNumber = scanner.nextLine();
        Account acc = findAccount(com, accountNumber);
        if (acc == null) {
            System.out.println("Account Not Found");

        }
        else {
            System.out.println("Enter The Amount: ");
            double amount =Double.parseDouble(scanner.nextLine());
            acc.withdraw(amount);
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            String time = ZonedDateTime.now(ZoneId.of("Asia/Riyadh")).format(formatter);
            com.addtrancript("-" + time + "- The Amount Withdrawn: " + amount + " to " + acc.getAccountNumber());
            saveData();
        }
    }

    static void displaybalance(Customer com){
        for(Account acc : com.accounts){
            System.out.println("The Balance For User "+acc.getAccountNumber()+" is: "+acc.getBalance());
        }

    }
    static void transferFunds(Customer com) {
        System.out.println("\nEnter Your Account Number You want to Transfer From: ");
        String accountNumber1 = scanner.nextLine();
        Account acc1 = findAccount(com, accountNumber1);
        if (acc1 == null) {
            System.out.println("The Account You want to Transfer From Not Found");
            return;
        }
        System.out.println("Enter Account Number You want to Transfer To: ");
        String accountNumber2 = scanner.nextLine();
        Account acc2 = findinallacc(accountNumber2);
        if (acc2 == null) {
            System.out.println("The Account You want to Transfer To Not Found");
            return;
        }
        if(acc1!=acc2){
        System.out.println("Enter The Amount: ");
        double amount = Double.parseDouble(scanner.nextLine());

        boolean cantranfer=true;
        if(acc1 instanceof StudentAccount){
            StudentAccount sacc = (StudentAccount) acc1;
            cantranfer=sacc.cantranfer(amount);
        }
        else if(acc1 instanceof BusinessAccount){
            BusinessAccount bacc = (BusinessAccount) acc1;
            cantranfer=bacc.cantranfer(amount);
        }
        else if(acc1 instanceof SavingAccount){
            SavingAccount svacc = (SavingAccount) acc1;
            cantranfer=svacc.cantranfer(amount);
        }
        else if(acc1 instanceof EveryDayAccount){
            EveryDayAccount eacc = (EveryDayAccount) acc1;
            cantranfer=eacc.cantranfer(amount);


        }
        else {
            cantranfer=true;

        }
        if(!cantranfer){
            System.out.println("Transfer not allowed for this account type");
            return;
        }
      if(acc1 instanceof EveryDayAccount){
            EveryDayAccount eacc = (EveryDayAccount) acc1;


            eacc.applytranferfee(amount);

        }

        acc1.withdraw(amount);
        acc2.deposit(amount);
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            String time = ZonedDateTime.now(ZoneId.of("Asia/Riyadh")).format(formatter);
        System.out.println("An Amount of "+amount+" has been transfered to Account: "+acc2.getAccountNumber());
        com.addtrancript("-" + time +" -"+"An Amount of "+amount+" has been transfered to Account: "+acc2.getAccountNumber());
            saveData();
        }

        else {
            System.out.println("Your can not transfer money to yourself");
        }




    }

    static Account findinallacc(String accnum) {
        for (User user : users) {

            if (user instanceof Customer) {
                Customer com = (Customer) user;
                for (Account acc : com.accounts) {
                    if (acc.getAccountNumber().equals(accnum)) {
                        return acc;
                    }
                }

            }
        }
        return null;

    }
}
