import java.sql.*;
import java.util.Collection;
import java.util.HashMap;

public class UserDatabase {
    private HashMap<String, UserAccount> users = new HashMap<>();

    public UserDatabase() {
        loadUsersFromDB();
    }

    private void loadUsersFromDB() {
        String sql = "SELECT * FROM users";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                UserAccount user = new UserAccount(
                        rs.getString("mobile_number"),
                        rs.getString("user_name"),
                        rs.getDouble("wallet_balance")
                );
                user.addTalktimeBalance(rs.getDouble("talktime_balance") - 10.0);
                user.setRemainingDays(rs.getInt("remaining_days"));
                user.setDailyDataQuotaMB(rs.getDouble("daily_data_quota_mb"));
                user.setRemainingDailyDataMB(rs.getDouble("remaining_daily_data_mb"));
                users.put(user.getMobileNumber(), user);
            }
            System.out.println("[DB] Loaded " + users.size() + " users from MySQL.");
        } catch (SQLException e) {
            System.out.println("[DB WARNING] Could not load from MySQL (" + e.getMessage() + "). Using fallback memory.");
            users.put("9876543210", new UserAccount("9876543210", "Aarav Sharma", 1500.0));
            users.put("9123456780", new UserAccount("9123456780", "Priya Verma", 800.0));
        }
    }

    public void addUser(UserAccount user) {
        users.put(user.getMobileNumber(), user);
        String sql = "INSERT INTO users (mobile_number, user_name, wallet_balance, talktime_balance, " +
                     "active_plan_id, remaining_days, daily_data_quota_mb, remaining_daily_data_mb) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, user.getMobileNumber());
            ps.setString(2, user.getUserName());
            ps.setDouble(3, user.getWalletBalance());
            ps.setDouble(4, user.getTalktimeBalance());
            ps.setString(5, user.getActivePlan() != null ? user.getActivePlan().getPlanId() : null);
            ps.setInt(6, user.getRemainingDays());
            ps.setDouble(7, user.getDailyDataQuotaMB());
            ps.setDouble(8, user.getRemainingDailyDataMB());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("[DB ERROR] Failed to insert user: " + e.getMessage());
        }
    }

    public void syncUserToDB(UserAccount user) {
        String sql = "UPDATE users SET wallet_balance = ?, talktime_balance = ?, active_plan_id = ?, " +
                     "remaining_days = ?, daily_data_quota_mb = ?, remaining_daily_data_mb = ? " +
                     "WHERE mobile_number = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, user.getWalletBalance());
            ps.setDouble(2, user.getTalktimeBalance());
            ps.setString(3, user.getActivePlan() != null ? user.getActivePlan().getPlanId() : null);
            ps.setInt(4, user.getRemainingDays());
            ps.setDouble(5, user.getDailyDataQuotaMB());
            ps.setDouble(6, user.getRemainingDailyDataMB());
            ps.setString(7, user.getMobileNumber());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("[DB ERROR] Failed to update user in MySQL: " + e.getMessage());
        }
    }

    public UserAccount getUser(String mobile) throws InvalidMobileException {
        if (!users.containsKey(mobile)) {
            throw new InvalidMobileException("No account found for mobile: " + mobile);
        }
        return users.get(mobile);
    }

    public Collection<UserAccount> getAllUsers() {
        return users.values();
    }
}