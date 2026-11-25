public class DataUsageSimulator implements Runnable {
    private UserAccount user;
    private AccountLockManager lockManager;

    public DataUsageSimulator(UserAccount user, AccountLockManager lockManager) {
        this.user = user;
        this.lockManager = lockManager;
    }

    @Override
    public void run() {
        System.out.println("[STREAMING] Starting HD Video stream for " + user.getUserName() + "...");
        for (int i = 1; i <= 2; i++) {
            try {
                Thread.sleep(1000);
                lockManager.consumeData(user, 250.0);
            } catch (PlanExpiredException | DataLimitExceededException e) {
                System.out.println("[STREAM STOPPED] " + e.getMessage());
                break;
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
