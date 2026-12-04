import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class Q4_ThreadSafe_Queue {
    public static void main(String[] args) throws InterruptedException {
        // Capacity is 3. BlockingQueue is designed for safe use by threads.
        BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(3);

        // Producer adds data
        queue.put(100);
        queue.put(200);
        queue.put(300);
        System.out.println("Queue after producer adds items: " + queue);

        // Consumer takes data
        System.out.println("Consumer received: " + queue.take());
        System.out.println("Consumer received: " + queue.take());
        System.out.println("Queue now: " + queue);
    }
}
