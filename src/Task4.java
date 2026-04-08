import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Queue<String> billQueue = new LinkedList<>();
        Scanner sc = new Scanner(System.in);


        billQueue.add("Electricity Bill");
        billQueue.add("Internet Bill");

        System.out.println("Added bills: " + billQueue);

        String processed = billQueue.poll(); // FIFO
        System.out.println("Processing: " + processed);
        System.out.println("Remaining: " + billQueue);
    }
}
