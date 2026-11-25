import java.util.Iterator;
import java.util.LinkedList;

public class TransactionHistory {
    private LinkedList<Transaction> records = new LinkedList<>();

    public void addTransaction(Transaction txn) {
        records.addFirst(txn); // Most recent first
    }

    public void printAllTransactions() {
        if (records.isEmpty()) {
            System.out.println("No transactions recorded yet.");
            return;
        }
        Iterator<Transaction> it = records.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }
}
