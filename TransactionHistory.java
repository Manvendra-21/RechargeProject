import java.sql.*;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class TransactionHistory {
    private LinkedList<Transaction> records = new LinkedList<>();

    public TransactionHistory() {
        loadTransactionsFromDB();
    }

    private void loadTransactionsFromDB() {
        String sql = "SELECT txn_id, mobile_number, plan_name, amount_paid FROM transactions ORDER BY txn_time DESC";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                records.addLast(new Transaction(
                        rs.getString("txn_id"),
                        rs.getString("mobile_number"),
                        rs.getString("plan_name"),
                        rs.getDouble("amount_paid")
                ));
            }
        } catch (SQLException e) {
            System.out.println("[DB WARNING] Could not load past transactions: " + e.getMessage());
        }
    }

    public void addTransaction(Transaction txn) {
        records.addFirst(txn);
        String sql = "INSERT INTO transactions (txn_id, mobile_number, plan_name, amount_paid) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, txn.getTxnId());
            ps.setString(2, txn.getMobileNumber());
            ps.setString(3, txn.getPlanName());
            ps.setDouble(4, txn.getAmountPaid());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("[DB ERROR] Failed to save transaction: " + e.getMessage());
        }
    }

    public List<Transaction> getAllTransactions() {
        return records;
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