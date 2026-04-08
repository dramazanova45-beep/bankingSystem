import java.util.LinkedList;
import java.util.Scanner;

class BankAccount {
    String accountNumber;
    String username;
    double balance;

    BankAccount(String accountNumber, String username, double balance) {
        this.accountNumber = accountNumber;
        this.username = username;
        this.balance = balance;
    }
}

public class Task1 {
    public static void main(String[] args) {
        LinkedList<BankAccount> accounts = new LinkedList<>();
        Scanner sc = new Scanner(System.in);

        accounts.add(new BankAccount("001", "Ali", 150000));
        accounts.add(new BankAccount("002", "Sara", 220000));

        System.out.print("Enter new account username: ");
        String name = sc.nextLine();
        System.out.print("Enter initial balance: ");
        double bal = sc.nextDouble();
        accounts.add(new BankAccount("003", name, bal));
        System.out.println("Account added successfully");

        System.out.println("Accounts List:");
        int count = 1;
        for (BankAccount acc : accounts) {
            System.out.println(count + ". " + acc.username + " – Balance: " + acc.balance);
            count++;
        }
    }
}
