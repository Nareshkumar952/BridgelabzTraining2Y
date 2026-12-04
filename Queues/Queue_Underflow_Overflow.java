public class Q5_Queue_Underflow_Overflow {
    static class FixedQueue {
        int[] arr;
        int front = 0;
        int rear = -1;
        int size = 0;

        FixedQueue(int capacity) {
            arr = new int[capacity];
        }

        void enqueue(int value) {
            if (size == arr.length) {
                System.out.println("Overflow: Queue is full");
                return;
            }

            rear++;
            arr[rear] = value;
            size++;
            System.out.println(value + " inserted");
        }

        int dequeue() {
            if (size == 0) {
                System.out.println("Underflow: Queue is empty");
                return -1;
            }

            int value = arr[front];
            front++;
            size--;
            return value;
        }

        boolean isEmpty() {
            return size == 0;
        }

        boolean isFull() {
            return size == arr.length;
        }
    }

    public static void main(String[] args) {
        FixedQueue q = new FixedQueue(2);

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30); // Overflow

        System.out.println("Removed: " + q.dequeue());
        System.out.println("Removed: " + q.dequeue());
        System.out.println("Removed: " + q.dequeue()); // Underflow
    }
}
