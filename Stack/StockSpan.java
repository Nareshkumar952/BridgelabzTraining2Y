import java.util.Stack;
import java.util.Arrays;

public class Q3_StockSpan {
    static int[] calculateSpan(int[] price) {
        int n = price.length;
        int[] span = new int[n];
        Stack<Integer> st = new Stack<>(); // Stores indices

        for (int i = 0; i < n; i++) {
            // Remove previous days with price <= today's price
            while (!st.isEmpty() && price[st.peek()] <= price[i]) {
                st.pop();
            }

            // If stack is empty, all previous days are included
            span[i] = st.isEmpty() ? i + 1 : i - st.peek();

            st.push(i);
        }

        return span;
    }

    public static void main(String[] args) {
        int[] price = {100, 80, 60, 70, 60, 75, 85};
        int[] span = calculateSpan(price);

        System.out.println("Prices: " + Arrays.toString(price));
        System.out.println("Span:   " + Arrays.toString(span));
    }
}
