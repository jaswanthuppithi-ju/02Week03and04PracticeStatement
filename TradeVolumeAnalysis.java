import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Trade {
    String id;
    int volume;

    Trade(String id, int volume) {
        this.id = id;
        this.volume = volume;
    }

    @Override
    public String toString() {
        return id + ":" + volume;
    }
}

public class TradeVolumeAnalysis {

    // Merge Sort (Stable, O(n log n))
    public static void mergeSort(Trade[] trades, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSort(trades, left, mid);
            mergeSort(trades, mid + 1, right);
            merge(trades, left, mid, right);
        }
    }

    private static void merge(Trade[] trades, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        Trade[] L = new Trade[n1];
        Trade[] R = new Trade[n2];

        for (int i = 0; i < n1; ++i) L[i] = trades[left + i];
        for (int j = 0; j < n2; ++j) R[j] = trades[mid + 1 + j];

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (L[i].volume <= R[j].volume) {
                trades[k] = L[i];
                i++;
            } else {
                trades[k] = R[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            trades[k] = L[i];
            i++;
            k++;
        }

        while (j < n2) {
            trades[k] = R[j];
            j++;
            k++;
        }
    }

    // Quick Sort (In-place, average O(n log n))
    public static void quickSort(Trade[] trades, int low, int high) {
        if (low < high) {
            int pi = partition(trades, low, high);
            quickSort(trades, low, pi - 1);
            quickSort(trades, pi + 1, high);
        }
    }

    private static int partition(Trade[] trades, int low, int high) {
        int pivot = trades[high].volume;
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            // Sort DESC
            if (trades[j].volume > pivot) {
                i++;
                Trade temp = trades[i];
                trades[i] = trades[j];
                trades[j] = temp;
            }
        }
        Trade temp = trades[i + 1];
        trades[i + 1] = trades[high];
        trades[high] = temp;
        return i + 1;
    }

    public static Trade[] mergeTwoSortedLists(Trade[] morning, Trade[] afternoon) {
        Trade[] merged = new Trade[morning.length + afternoon.length];
        int i = 0, j = 0, k = 0;
        while (i < morning.length && j < afternoon.length) {
            if (morning[i].volume <= afternoon[j].volume) {
                merged[k++] = morning[i++];
            } else {
                merged[k++] = afternoon[j++];
            }
        }
        while (i < morning.length) merged[k++] = morning[i++];
        while (j < afternoon.length) merged[k++] = afternoon[j++];
        return merged;
    }

    public static void main(String[] args) {
        Trade[] tradesMerge = {
            new Trade("3", 500),
            new Trade("1", 100),
            new Trade("2", 300)
        };

        System.out.println("Input: " + Arrays.toString(tradesMerge));
        mergeSort(tradesMerge, 0, tradesMerge.length - 1);
        System.out.println("MergeSort (asc): " + Arrays.toString(tradesMerge));

        Trade[] tradesQuick = {
            new Trade("3", 500),
            new Trade("1", 100),
            new Trade("2", 300)
        };

        quickSort(tradesQuick, 0, tradesQuick.length - 1);
        System.out.println("QuickSort (desc): " + Arrays.toString(tradesQuick));

        // Merging morning and afternoon
        Trade[] morning = {new Trade("m1", 100), new Trade("m2", 300)};
        Trade[] afternoon = {new Trade("a1", 200), new Trade("a2", 500)};
        Trade[] merged = mergeTwoSortedLists(morning, afternoon);
        System.out.println("Merged morning+afternoon: " + Arrays.toString(merged));

        long totalVolume = 0;
        for (Trade t : merged) totalVolume += t.volume;
        System.out.println("Total volume: " + totalVolume);
    }
}
