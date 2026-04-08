import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Queue<BankAccount> accountRequests = new LinkedList<>();
        LinkedList<BankAccount> accounts = new LinkedList<>();

        Scanner sc = new Scanner(System.in);


        accountRequests.add(new BankAccount("003", "Tom", 100000));
        System.out.println("Account request added");


        if (!accountRequests.isEmpty()) {
            BankAccount approved = accountRequests.poll();
            accounts.add(approved);
            System.out.println("Processed request for: " + approved.username);
        }

        System.out.println("Pending requests: " + accountRequests.size());
    }
}