import java.util.Arrays;

public class TransactionIDLookup {

    public static int linearSearchFirst(String[] arr, String target) {
        int comparisons = 0;
        for (int i = 0; i < arr.length; i++) {
            comparisons++;
            if (arr[i].equals(target)) {
                System.out.println("Linear first " + target + ": index " + i + " (" + comparisons + " comparisons)");
                return i;
            }
        }
        System.out.println("Linear first " + target + ": not found (" + comparisons + " comparisons)");
        return -1;
    }

    public static int binarySearch(String[] arr, String target) {
        int low = 0;
        int high = arr.length - 1;
        int comparisons = 0;
        int firstIndex = -1;

        while (low <= high) {
            comparisons++;
            int mid = low + (high - low) / 2;
            if (arr[mid].compareTo(target) == 0) {
                firstIndex = mid;
                high = mid - 1; // Look for first occurrence
            } else if (arr[mid].compareTo(target) < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        
        if (firstIndex != -1) {
            System.out.println("Binary " + target + ": index " + firstIndex + " (" + comparisons + " comparisons)");
        } else {
            System.out.println("Binary " + target + ": not found (" + comparisons + " comparisons)");
        }
        return firstIndex;
    }

    public static int countOccurrences(String[] arr, String target) {
        int count = 0;
        for (String s : arr) {
            if (s.equals(target)) count++;
        }
        return count;
    }

    public static void main(String[] args) {
        String[] logs = {"accB", "accA", "accB", "accC"};
        
        linearSearchFirst(logs, "accB");

        // Binary search requires sorted input
        Arrays.sort(logs);
        System.out.println("Sorted logs: " + Arrays.toString(logs));
        
        binarySearch(logs, "accB");
        System.out.println("count=" + countOccurrences(logs, "accB"));
    }
}
