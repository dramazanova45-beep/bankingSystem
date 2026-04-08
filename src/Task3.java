import java.util.LinkedList;
import java.util.Scanner;
import java.util.Stack;

public class Task3 {
    public static void main(String[] args) {
        LinkedList<BankAccount> accounts = new LinkedList<>();
        accounts.add(new BankAccount("001", "Ali", 150000));

        Stack<String> transactionHistory = new Stack<>();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter deposit amount for Ali: ");
        double deposit = sc.nextDouble();
        accounts.get(0).balance += deposit;
        transactionHistory.push("Deposit " + deposit + " to Ali");
        System.out.println("New balance: " + accounts.get(0).balance);

        System.out.print("Enter withdraw amount for Ali: ");
        double withdraw = sc.nextDouble();
        if (withdraw <= accounts.get(0).balance) {
            accounts.get(0).balance -= withdraw;
            transactionHistory.push("Withdraw " + withdraw + " from Ali");
            System.out.println("New balance: " + accounts.get(0).balance);
        } else {
            System.out.println("Insufficient balance");
        }

        System.out.println("Last transaction: " + transactionHistory.peek());


        String undone = transactionHistory.pop();
        System.out.println("Undo → " + undone + " removed");
    }
}