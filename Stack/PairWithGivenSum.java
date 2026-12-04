import java.util.HashSet;
import java.util.Set;

public class Q7_PairWithGivenSum {

    static boolean hasPair(int[] arr, int target) {
        Set<Integer> seen = new HashSet<>();

        for (int value : arr) {
            int needed = target - value;

            // Check whether the required number appeared earlier
            if (seen.contains(needed)) {
                System.out.println("Pair found: " + needed + " and " + value);
                return true;
            }

            seen.add(value);
        }

        return false;
    }

    public static void main(String[] args) {
        int[] arr = {2, 7, 11, 15};
        int target = 9;

        if (!hasPair(arr, target)) {
            System.out.println("No pair found");
        }
    }
}
