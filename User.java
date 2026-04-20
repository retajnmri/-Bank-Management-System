package CS102_Project242;

import java.io.Serializable;

public abstract class User implements Serializable {
    String username;
    String password;
    int age;

    public User(String username, String password, int age) {
        if(age>=18){
        this.username = username;
        this.password = password;}
        else{
            System.out.println("SORRY PARENTS ACCEPTANCE SHOULD BE APPROVED!");//if user age less than 18 parents accpeptance should be approved

        }
    }

//getters and setters for username and password
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
//to check if the password is in the system
    public boolean checkPassword(String password) {
        return this.password.equals(password);

    }

//a showmenu method abstract for each class
    public abstract void showMenu();
}
