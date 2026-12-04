import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Set;

public class Q6_Lazy_Deletion_Priority_Queue {

    static class Task implements Comparable<Task> {
        int id;
        int priority;

        Task(int id, int priority) {
            this.id = id;
            this.priority = priority;
        }

        public int compareTo(Task other) {
            return Integer.compare(this.priority, other.priority);
        }

        public String toString() {
            return "Task " + id + " (priority " + priority + ")";
        }
    }

    public static void main(String[] args) {
        PriorityQueue<Task> queue = new PriorityQueue<>();
        Set<Integer> deletedIds = new HashSet<>();

        queue.offer(new Task(1, 3));
        queue.offer(new Task(2, 1));
        queue.offer(new Task(3, 2));

        // Lazy deletion: mark task 3 as deleted; do not remove it now.
        deletedIds.add(3);
        System.out.println("Task 3 marked as deleted");

        // When taking tasks, skip entries marked as deleted.
        while (!queue.isEmpty()) {
            Task task = queue.poll();

            if (deletedIds.contains(task.id)) {
                System.out.println("Skipping deleted " + task);
                continue;
            }

            System.out.println("Processing " + task);
        }
    }
}
