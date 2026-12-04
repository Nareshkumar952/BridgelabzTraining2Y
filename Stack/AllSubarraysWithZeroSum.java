import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Q6_AllSubarraysWithZeroSum {

    static void printZeroSumSubarrays(int[] arr) {
        // Prefix sum -> all indices where this sum was seen
        Map<Long, List<Integer>> map = new HashMap<>();
        map.put(0L, new ArrayList<>());

        long prefixSum = 0;
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            prefixSum += arr[i];

            if (map.containsKey(prefixSum)) {
                for (int previousIndex : map.get(prefixSum)) {
                    int start = previousIndex + 1;
                    int end = i;

                    System.out.print("Subarray: ");
                    for (int j = start; j <= end; j++) {
                        System.out.print(arr[j] + " ");
                    }
                    System.out.println();
                    found = true;
                }
            }

            map.putIfAbsent(prefixSum, new ArrayList<>());
            map.get(prefixSum).add(i);
        }

        if (!found) {
            System.out.println("No zero-sum subarray found");
        }
    }

    public static void main(String[] args) {
        int[] arr = {4, 2, -3, -1, 0, 4};
        printZeroSumSubarrays(arr);
    }
}
