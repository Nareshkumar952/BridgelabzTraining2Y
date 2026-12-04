public class Q3_Circular_Queue {
    static class CircularQueue {
        int[] arr;
        int front = 0;
        int rear = -1;
        int size = 0;

        CircularQueue(int capacity) {
            arr = new int[capacity];
        }

        void enqueue(int value) {
            if (size == arr.length) {
                System.out.println("Queue is full (Overflow)");
                return;
            }

            // Move rear circularly to the next available position
            rear = (rear + 1) % arr.length;
            arr[rear] = value;
            size++;
        }

        int dequeue() {
            if (size == 0) {
                System.out.println("Queue is empty (Underflow)");
                return -1;
            }

            int value = arr[front];
            front = (front + 1) % arr.length;
            size--;
            return value;
        }

        void display() {
            if (size == 0) {
                System.out.println("Queue is empty");
                return;
            }

            System.out.print("Queue: ");
            for (int i = 0; i < size; i++) {
                System.out.print(arr[(front + i) % arr.length] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        CircularQueue q = new CircularQueue(5);
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);
        q.display();

        System.out.println("Removed: " + q.dequeue());
        System.out.println("Removed: " + q.dequeue());

        q.enqueue(50);
        q.enqueue(60);
        q.display();
    }
}
