import java.util.LinkedList;
import java.util.Queue;

public class Q1_FIFO_Queue {
    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();

        // Enqueue: add elements at the rear
        queue.offer(10);
        queue.offer(20);
        queue.offer(30);

        System.out.println("Queue: " + queue);

        // Dequeue: remove the oldest element from the front
        System.out.println("Removed: " + queue.poll());
        System.out.println("Front element: " + queue.peek());
        System.out.println("Queue after removal: " + queue);
    }
}
