import java.util.LinkedList;
import java.util.Queue;

public class Q7_Avoid_Polling_Empty_Queue {
    public static void main(String[] args) {
        Queue<String> queue = new LinkedList<>();

        queue.offer("First");
        queue.offer("Second");

        // Always check before removing, when the program needs this check.
        while (!queue.isEmpty()) {
            String item = queue.poll();
            System.out.println("Processed: " + item);
        }

        // Queue is empty now, so do not attempt another removal.
        if (queue.isEmpty()) {
            System.out.println("Queue is empty. Nothing to remove.");
        }
    }
}
