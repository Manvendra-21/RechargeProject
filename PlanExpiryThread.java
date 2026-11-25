public class PlanExpiryThread extends Thread {
    private UserDatabase userDb;
    private AccountLockManager lockManager;
    private AlertNotificationThread alertService;

    public PlanExpiryThread(UserDatabase userDb, AccountLockManager lockManager,
                            AlertNotificationThread alertService) {
        this.userDb = userDb;
        this.lockManager = lockManager;
        this.alertService = alertService;
        setName("Plan-Expiry-Checker-Thread");
        setDaemon(true);
    }

    @Override
    public void run() {
        while (!isInterrupted()) {
            try {
                Thread.sleep(20000); // 20 seconds = 1 validity day tick
                for (UserAccount user : userDb.getAllUsers()) {
                    lockManager.decrementValidityDay(user);
                    if (user.getRemainingDays() == 1) {
                        alertService.pushAlert("URGENT: Plan expiring in 1 day for " + user.getMobileNumber());
                    }
                }
            } catch (InterruptedException e) {
                break;
            }
        }
    }
}
