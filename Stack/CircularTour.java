public class Q5_CircularTour {

    // petrol[i] = petrol available at pump i
    // distance[i] = fuel needed to reach the next pump
    static int findStartingPoint(int[] petrol, int[] distance) {
        if (petrol == null || distance == null ||
                petrol.length == 0 || petrol.length != distance.length) {
            return -1;
        }

        int start = 0;
        int currentFuel = 0;
        int totalFuel = 0;

        for (int i = 0; i < petrol.length; i++) {
            int difference = petrol[i] - distance[i];

            currentFuel += difference;
            totalFuel += difference;

            // This start cannot complete the tour
            if (currentFuel < 0) {
                start = i + 1;
                currentFuel = 0;
            }
        }

        // Not enough total petrol to complete the full tour
        return totalFuel >= 0 ? start : -1;
    }

    public static void main(String[] args) {
        int[] petrol = {4, 6, 7, 4};
        int[] distance = {6, 5, 3, 5};

        int start = findStartingPoint(petrol, distance);

        if (start == -1) {
            System.out.println("No possible starting point");
        } else {
            System.out.println("Starting pump index: " + start);
        }
    }
}
