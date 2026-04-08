import java.util.LinkedList;
import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        LinkedList<BankAccount> accounts = new LinkedList<>();
        accounts.add(new BankAccount("001", "Ali", 150000));
        accounts.add(new BankAccount("002", "Sara", 220000));

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter username: ");
        String name = sc.nextLine();

        BankAccount found = null;
        for (BankAccount acc : accounts) {
            if (acc.username.equalsIgnoreCase(name)) {
                found = acc;
                break;
            }
        }

        if (found != null) {
            System.out.print("Deposit or Withdraw? (D/W): ");
            String choice = sc.nextLine();

            if (choice.equalsIgnoreCase("D")) {
                System.out.print("Deposit amount: ");
                double amount = sc.nextDouble();
                found.balance += amount;
                System.out.println("New balance: " + found.balance);
            } else if (choice.equalsIgnoreCase("W")) {
                System.out.print("Withdraw amount: ");
                double amount = sc.nextDouble();
                if (amount <= found.balance) {
                    found.balance -= amount;
                    System.out.println("New balance: " + found.balance);
                } else {
                    System.out.println("Insufficient balance");
                }
            }
        } else {
            System.out.println("Account not found");
        }
    }
}
