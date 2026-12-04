import java.util.Stack;

public class Q1_QueueUsingStacks {
    static class MyQueue {
        Stack<Integer> input = new Stack<>();
        Stack<Integer> output = new Stack<>();

        // Add element to the queue
        void enqueue(int value) {
            input.push(value);
        }

        // Remove the front element
        int dequeue() {
            if (input.isEmpty() && output.isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }

            // Transfer elements only when output stack is empty
            if (output.isEmpty()) {
                while (!input.isEmpty()) {
                    output.push(input.pop());
                }
            }
            return output.pop();
        }

        // Show the front element
        int peek() {
            if (input.isEmpty() && output.isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }

            if (output.isEmpty()) {
                while (!input.isEmpty()) {
                    output.push(input.pop());
                }
            }
            return output.peek();
        }

        boolean isEmpty() {
            return input.isEmpty() && output.isEmpty();
        }
    }

    public static void main(String[] args) {
        MyQueue q = new MyQueue();

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        System.out.println("Deleted: " + q.dequeue());
        System.out.println("Front: " + q.peek());
        q.enqueue(40);
        System.out.println("Deleted: " + q.dequeue());
    }
}
