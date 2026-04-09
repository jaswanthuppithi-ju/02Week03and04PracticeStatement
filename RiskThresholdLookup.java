import java.util.Arrays;

public class RiskThresholdLookup {

    public static void linearSearch(int[] arr, int threshold) {
        int comparisons = 0;
        boolean found = false;
        for (int val : arr) {
            comparisons++;
            if (val == threshold) {
                found = true;
                break;
            }
        }
        System.out.println("Linear: threshold=" + threshold + " \u2192 " + (found ? "found" : "not found") + " (" + comparisons + " comps)");
    }

    public static int findFloor(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        int floor = -1;
        int comparisons = 0;
        while (low <= high) {
            comparisons++;
            int mid = low + (high - low) / 2;
            if (arr[mid] <= target) {
                floor = arr[mid];
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        System.out.print("Binary floor(" + target + "): " + (floor == -1 ? "none" : floor));
        return floor;
    }

    public static int findCeiling(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        int ceiling = -1;
        int comparisons = 0;
        while (low <= high) {
            comparisons++;
            int mid = low + (high - low) / 2;
            if (arr[mid] >= target) {
                ceiling = arr[mid];
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        System.out.println(", ceiling: " + (ceiling == -1 ? "none" : ceiling) + " (" + comparisons + " comps total for binary)");
        return ceiling;
    }

    public static void main(String[] args) {
        int[] risks = {10, 25, 50, 100};
        
        linearSearch(risks, 30);
        
        findFloor(risks, 30);
        findCeiling(risks, 30);
    }
}
