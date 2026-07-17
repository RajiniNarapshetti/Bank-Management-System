import java.util.ArrayList;
import java.util.Scanner;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class BankService 
{

    ArrayList<Customer> customers = new ArrayList<>();

    public void createAccount(Scanner sc) {

        sc.nextLine();

        System.out.println("\n===== CREATE ACCOUNT =====");

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Account Number: ");
        String account = sc.nextLine();

        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine();

        System.out.print("Enter Initial Deposit: ");
        double balance = sc.nextDouble();
        System.out.print("Create 4-digit PIN: ");
        int pin = sc.nextInt();

        Customer customer = new Customer(name, account, phone, balance,pin);

        customers.add(customer);
        customer.transactions.add("Account Created with ₹" + balance);
        try {

    Connection con = DBConnection.getConnection();

    String sql = "INSERT INTO customers(account_number,name,phone,balance,pin) VALUES(?,?,?,?,?)";

    PreparedStatement ps = con.prepareStatement(sql);

    ps.setString(1, account);
    ps.setString(2, name);
    ps.setString(3, phone);
    ps.setDouble(4, balance);
    ps.setInt(5, pin);

    ps.executeUpdate();

    System.out.println("Customer Saved in Database!");

} catch (Exception e) {

    e.printStackTrace();

}

        System.out.println("\nAccount Created Successfully!");
    }
    public void viewAccount() {

    if (customers.isEmpty()) {
        System.out.println("\nNo Accounts Found!");
        return;
    }

    System.out.println("\n========== ALL CUSTOMERS ==========");

    for (Customer customer : customers) {
        customer.displayDetails();
    }
}
    public Customer searchCustomer(String accountNumber) {

    for (Customer customer : customers) {

        if (customer.accountNumber.equals(accountNumber)) {
            return customer;
        }

    }

    return null;
}

    public void depositMoney(Scanner sc) {

    System.out.print("Enter Account Number: ");
    sc.nextLine();
    String accountNumber = sc.nextLine();

    Customer customer = searchCustomer(accountNumber);

    if (customer == null) {
        System.out.println("Customer Not Found!");
        return;
    }

    System.out.print("Enter Deposit Amount: ₹");
    double amount = sc.nextDouble();

    customer.balance += amount;
    customer.transactions.add("Deposited ₹" + amount);

    System.out.println("Deposit Successful!");
    System.out.println("Current Balance: ₹" + customer.balance);
}
public void withdrawMoney(Scanner sc) {

    System.out.print("Enter Account Number: ");
    sc.nextLine();
    String accountNumber = sc.nextLine();

    Customer customer = searchCustomer(accountNumber);

    if (customer == null) {
        System.out.println("Customer Not Found!");
        return;
    }

    System.out.print("Enter Withdraw Amount: ₹");
    double amount = sc.nextDouble();

    if (amount > customer.balance) {
        System.out.println("Insufficient Balance!");
    } else {
        customer.balance -= amount;
        customer.transactions.add("Withdrawn ₹" + amount);

        System.out.println("Withdrawal Successful!");
        System.out.println("Current Balance: ₹" + customer.balance);
    }
}
public void transferMoney(Scanner sc) {

    System.out.print("Enter Sender Account Number: ");
    sc.nextLine();
    String senderAccount = sc.nextLine();

    Customer sender = searchCustomer(senderAccount);

    if (sender == null) {
        System.out.println("Sender Account Not Found!");
        return;
    }

    System.out.print("Enter Receiver Account Number: ");
    String receiverAccount = sc.nextLine();

    Customer receiver = searchCustomer(receiverAccount);

    if (receiver == null) {
        System.out.println("Receiver Account Not Found!");
        return;
    }

    System.out.print("Enter Amount: ₹");
    double amount = sc.nextDouble();

    if (amount > sender.balance) {
        System.out.println("Insufficient Balance!");
    } else {

        sender.balance -= amount;
        receiver.balance += amount;
        sender.transactions.add("Transferred ₹" + amount + " to " + receiver.accountNumber);

receiver.transactions.add("Received ₹" + amount + " from " + sender.accountNumber);

        System.out.println("\nTransfer Successful!");
        System.out.println(sender.name + " Balance : ₹" + sender.balance);
        System.out.println(receiver.name + " Balance : ₹" + receiver.balance);
    }
}
public Customer login(Scanner sc) {

    System.out.print("Enter Account Number: ");
    sc.nextLine();
    String account = sc.nextLine();

    Customer customer = searchCustomer(account);

    if (customer == null) {
        System.out.println("Account Not Found!");
        return null;
    }

    System.out.print("Enter PIN: ");
    int pin = sc.nextInt();

    if (customer.pin == pin) {
        System.out.println("\nLogin Successful!");
        return customer;
    } else {
        System.out.println("Invalid PIN!");
        return null;
    }
}
public void deleteAccount(Scanner sc) {

    System.out.print("Enter Account Number to Delete: ");
    sc.nextLine();
    String account = sc.nextLine();

    Customer customer = searchCustomer(account);

    if (customer == null) {
        System.out.println("Account Not Found!");
        return;
    }

    customers.remove(customer);

    System.out.println("Account Deleted Successfully!");
}
public void updateCustomer(Scanner sc) {

    System.out.print("Enter Account Number: ");
    sc.nextLine();
    String account = sc.nextLine();

    Customer customer = searchCustomer(account);

    if (customer == null) {
        System.out.println("Customer Not Found!");
        return;
    }

    System.out.println("\n===== UPDATE CUSTOMER =====");
    System.out.println("1. Update Name");
    System.out.println("2. Update Phone Number");
    System.out.println("3. Update PIN");
    System.out.print("Enter Choice: ");

    int choice = sc.nextInt();
    sc.nextLine();

    switch (choice) {

        case 1:
            System.out.print("Enter New Name: ");
            customer.name = sc.nextLine();
            System.out.println("Name Updated Successfully!");
            break;

        case 2:
            System.out.print("Enter New Phone Number: ");
            customer.phone = sc.nextLine();
            System.out.println("Phone Number Updated Successfully!");
            break;

        case 3:
            System.out.print("Enter New 4-digit PIN: ");
            customer.pin = sc.nextInt();
            System.out.println("PIN Updated Successfully!");
            break;

        default:
            System.out.println("Invalid Choice!");
    }
}
public void viewTransactionHistory(Scanner sc) {

    System.out.print("Enter Account Number: ");
    sc.nextLine();
    String account = sc.nextLine();

    Customer customer = searchCustomer(account);

    if (customer == null) {
        System.out.println("Customer Not Found!");
        return;
    }

    System.out.println("\n===== TRANSACTION HISTORY =====");

    if (customer.transactions.isEmpty()) {
        System.out.println("No Transactions Found!");
        return;
    }

    for (String transaction : customer.transactions) {
        System.out.println(transaction);
    }
}

}
