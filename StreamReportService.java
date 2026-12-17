import java.util.Collection;
import java.util.Comparator;

public class StreamReportService {
    public static void generateAdminAnalytics(UserDatabase userDb, TransactionHistory history) {
        Collection<UserAccount> users = userDb.getAllUsers();

        System.out.println("\n--- STREAM-BASED ANALYTICS REPORT ---");

        // 1. Count active plan subscribers using Stream filter()
        long activeCount = users.stream()
                .filter(u -> u.getRemainingDays() > 0)
                .count();
        System.out.println("Active Plan Subscribers : " + activeCount + " / " + users.size());

        // 2. Sum total wallet balance across all users using mapToDouble()
        double totalWallet = users.stream()
                .mapToDouble(UserAccount::getWalletBalance)
                .sum();
        System.out.printf("Total User Wallet Pool  : Rs.%.2f%n", totalWallet);

        // 3. List users sorted by highest remaining daily data
        System.out.println("Users Ranked by Remaining Daily Data:");
        users.stream()
                .sorted(Comparator.comparingDouble(UserAccount::getRemainingDailyDataMB).reversed())
                .forEach(u -> System.out.printf("  - %s (%s): %.1f MB left | %d days validity%n",
                        u.getUserName(), u.getMobileNumber(),
                        u.getRemainingDailyDataMB(), u.getRemainingDays()));

        // 4. Total revenue from TransactionHistory stream
        double totalRevenue = history.getAllTransactions().stream()
                .mapToDouble(Transaction::getAmountPaid)
                .sum();
        System.out.printf("Total Recharge Revenue  : Rs.%.2f%n", totalRevenue);
        System.out.println("-------------------------------------");
    }
}