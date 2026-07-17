import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BankService bank = new BankService();

        int choice;

        do {

            System.out.println("\n==============================");
            System.out.println(" BANK MANAGEMENT SYSTEM");
            System.out.println("==============================");
            System.out.println("1. Create Account");
            System.out.println("2. View Account");
            System.out.println("3. Search Account");
            System.out.println("4. Deposit Money");
            System.out.println("5. Withdraw Money");
            System.out.println("6. Transfer Money");
            System.out.println("7.login");
            System.out.println("8.Delete Account");
            System.out.println("9. Update Customer");
            System.out.println("10.Transaction History");
            System.out.println("11. Exit");
            System.out.print("Enter Choice: ");


            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    bank.createAccount(sc);
                    break;

                case 2:
                    bank.viewAccount();
                    break;

                case 3:
                    System.out.print("Enter Account Number: ");
                    sc.nextLine();
                    String account = sc.nextLine();
                    Customer c = bank.searchCustomer(account);

                    if (c != null) {
                        System.out.println("Customer Found");
                        c.displayDetails();
                    } else {
                        System.out.println("Customer Not Found");
                    }
                    break;
                case 4:
                    bank.depositMoney(sc);
                    break;
                case 5:
                    bank.withdrawMoney(sc);
                    break;
                case 6:
                     bank.transferMoney(sc);
                     break;
                case 7:
                     Customer loggedIn = bank.login(sc);
                    if (loggedIn != null) {
                        loggedIn.displayDetails();
                    }
                    break;
                case 8:
                    bank.deleteAccount(sc);
                    break;
                case 9:
                    bank.updateCustomer(sc);
                    break;
                case 10:
                    bank.viewTransactionHistory(sc);
                break;
                case 11:
                    System.out.println("Thank You!");
                    break;
                default:
                System.out.println("Invalid Choice!");
            }

        } while (choice != 11);

        sc.close();
    }
}