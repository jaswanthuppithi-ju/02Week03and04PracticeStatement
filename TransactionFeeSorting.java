import java.util.ArrayList;
import java.util.List;

class Transaction {
    String id;
    double fee;
    String timestamp;

    Transaction(String id, double fee, String timestamp) {
        this.id = id;
        this.fee = fee;
        this.timestamp = timestamp;
    }

    @Override
    public String toString() {
        return id + ":" + fee + (timestamp != null ? "@" + timestamp : "");
    }
}

public class TransactionFeeSorting {

    public static void bubbleSort(List<Transaction> transactions) {
        int n = transactions.size();
        int passes = 0;
        int swaps = 0;
        boolean swapped;
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            passes++;
            for (int j = 0; j < n - i - 1; j++) {
                if (transactions.get(j).fee > transactions.get(j + 1).fee) {
                    Transaction temp = transactions.get(j);
                    transactions.set(j, transactions.get(j + 1));
                    transactions.set(j + 1, temp);
                    swaps++;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
        System.out.println("BubbleSort (fees): " + transactions + " // " + passes + " passes, " + swaps + " swaps");
    }

    public static void insertionSort(List<Transaction> transactions) {
        int n = transactions.size();
        for (int i = 1; i < n; i++) {
            Transaction key = transactions.get(i);
            int j = i - 1;
            // Sort by fee, then by timestamp if fees are equal
            while (j >= 0 && (transactions.get(j).fee > key.fee || 
                   (transactions.get(j).fee == key.fee && transactions.get(j).timestamp.compareTo(key.timestamp) > 0))) {
                transactions.set(j + 1, transactions.get(j));
                j = j - 1;
            }
            transactions.set(j + 1, key);
        }
        System.out.println("InsertionSort (fee+ts): " + transactions);
    }

    public static void findOutliers(List<Transaction> transactions) {
        List<String> outliers = new ArrayList<>();
        for (Transaction t : transactions) {
            if (t.fee > 50.0) {
                outliers.add(t.id);
            }
        }
        if (outliers.isEmpty()) {
            System.out.println("High-fee outliers: none");
        } else {
            System.out.println("High-fee outliers: " + outliers);
        }
    }

    public static void main(String[] args) {
        List<Transaction> bubbleInput = new ArrayList<>();
        bubbleInput.add(new Transaction("id1", 10.5, "10:00"));
        bubbleInput.add(new Transaction("id2", 25.0, "09:30"));
        bubbleInput.add(new Transaction("id3", 5.0, "10:15"));

        System.out.println("Input transactions (Bubble): " + bubbleInput);
        bubbleSort(bubbleInput);

        List<Transaction> insertionInput = new ArrayList<>();
        insertionInput.add(new Transaction("id1", 10.5, "10:00"));
        insertionInput.add(new Transaction("id2", 25.0, "09:30"));
        insertionInput.add(new Transaction("id3", 5.0, "10:15"));

        System.out.println("\nInput transactions (Insertion): " + insertionInput);
        insertionSort(insertionInput);
        findOutliers(insertionInput);
    }
}
