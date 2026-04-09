import java.util.Arrays;
import java.util.Comparator;

class Client {
    String name;
    int riskScore;
    double accountBalance;

    Client(String name, int riskScore, double accountBalance) {
        this.name = name;
        this.riskScore = riskScore;
        this.accountBalance = accountBalance;
    }

    @Override
    public String toString() {
        return name + ":" + riskScore + "(" + accountBalance + ")";
    }
}

public class ClientRiskRanking {

    public static void bubbleSortAsc(Client[] clients) {
        int n = clients.length;
        int swaps = 0;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (clients[j].riskScore > clients[j + 1].riskScore) {
                    Client temp = clients[j];
                    clients[j] = clients[j + 1];
                    clients[j + 1] = temp;
                    swaps++;
                }
            }
        }
        System.out.println("Bubble (asc): " + Arrays.toString(clients) + " // Swaps: " + swaps);
    }

    public static void insertionSortDesc(Client[] clients) {
        int n = clients.length;
        for (int i = 1; i < n; i++) {
            Client key = clients[i];
            int j = i - 1;
            // Sort by riskScore DESC, then by accountBalance ASC if riskScores are equal
            while (j >= 0 && (clients[j].riskScore < key.riskScore || 
                   (clients[j].riskScore == key.riskScore && clients[j].accountBalance > key.accountBalance))) {
                clients[j + 1] = clients[j];
                j = j - 1;
            }
            clients[j + 1] = key;
        }
        System.out.println("Insertion (desc): " + Arrays.toString(clients));
    }

    public static void main(String[] args) {
        Client[] clientsBubble = {
            new Client("clientC", 80, 5000.0),
            new Client("clientA", 20, 10000.0),
            new Client("clientB", 50, 7500.0)
        };

        System.out.println("Input: " + Arrays.toString(clientsBubble));
        bubbleSortAsc(clientsBubble);

        Client[] clientsInsertion = {
            new Client("clientC", 80, 5000.0),
            new Client("clientA", 20, 10000.0),
            new Client("clientB", 50, 7500.0)
        };

        insertionSortDesc(clientsInsertion);

        System.out.print("Top 3 risks: ");
        for (int i = 0; i < Math.min(3, clientsInsertion.length); i++) {
            System.out.print(clientsInsertion[i].name + "(" + clientsInsertion[i].riskScore + ")" + (i < 2 ? ", " : ""));
        }
        System.out.println();
    }
}
