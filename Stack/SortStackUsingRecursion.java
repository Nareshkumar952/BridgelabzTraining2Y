import java.util.Stack;

public class Q2_SortStackUsingRecursion {

    // Insert a value at its correct position.
    // In this solution, the smallest element stays on the top.
    static void insertSorted(Stack<Integer> st, int value) {
        if (st.isEmpty() || st.peek() >= value) {
            st.push(value);
            return;
        }

        int top = st.pop();
        insertSorted(st, value);
        st.push(top);
    }

    static void sortStack(Stack<Integer> st) {
        if (st.isEmpty()) {
            return;
        }

        int top = st.pop();
        sortStack(st);
        insertSorted(st, top);
    }

    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(30);
        st.push(10);
        st.push(40);
        st.push(20);

        sortStack(st);
        System.out.println("Sorted stack (top to bottom): " + st);
    }
}
