import java.util.ArrayList;
public class Customer {
    String name;
    String accountNumber;
    String phone;
    double balance;
    int pin;
    ArrayList<String> transactions = new ArrayList<>();
    public Customer(String name, String accountNumber, String phone, double balance,int pin) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.phone = phone;
        this.balance = balance;
        this.pin=pin;
        
    }
     public void displayDetails() {
        System.out.println("\n========== ACCOUNT DETAILS ==========");
        System.out.println("Name            : " + name);
        System.out.println("Account Number  : " + accountNumber);
        System.out.println("Phone Number    : " + phone);
        System.out.println("Balance         : ₹" + balance);
    }

}


   

