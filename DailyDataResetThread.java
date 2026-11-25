public class DailyDataResetThread extends Thread {
    private UserDatabase userDb;
    private AccountLockManager lockManager;

    public DailyDataResetThread(UserDatabase userDb, AccountLockManager lockManager) {
        this.userDb = userDb;
        this.lockManager = lockManager;
        setName("Daily-Data-Reset-Thread");
        setDaemon(true); // Stops automatically when main program exits
    }

    @Override
    public void run() {
        while (!isInterrupted()) {
            try {
                Thread.sleep(120000); // 2 min = 1 simulated day
                for (UserAccount user : userDb.getAllUsers()) {
                    lockManager.resetDailyData(user);
                }
                System.out.println("\n[AUTO-RESET] 2-Minute Cycle: Daily 1.5GB high-speed quota reset for active users!");
            } catch (InterruptedException e) {
                break;
            }
        }
    }
}
