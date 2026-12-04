import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class Q2_Types_Of_Queue {
    public static void main(String[] args) {

        // 1. Simple Queue: FIFO order
        Queue<Integer> simpleQueue = new LinkedList<>();
        simpleQueue.offer(10);
        simpleQueue.offer(20);
        simpleQueue.offer(30);
        System.out.println("Simple Queue: " + simpleQueue);
        System.out.println("Removed: " + simpleQueue.poll());

        // 2. Deque: insertion and removal from both ends
        Deque<Integer> deque = new ArrayDeque<>();
        deque.offerFirst(20);
        deque.offerLast(30);
        deque.offerFirst(10);
        System.out.println("Deque: " + deque);
        System.out.println("Removed from front: " + deque.pollFirst());
        System.out.println("Removed from rear: " + deque.pollLast());

        // 3. Priority Queue: smallest number has highest priority by default
        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>();
        priorityQueue.offer(30);
        priorityQueue.offer(10);
        priorityQueue.offer(20);
        System.out.println("Priority Queue removal order:");
        while (!priorityQueue.isEmpty()) {
            System.out.println(priorityQueue.poll());
        }
    }
}
