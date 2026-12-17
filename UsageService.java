public class UsageService {
    private AccountLockManager lockManager;
    private UserDatabase userDb;

    public UsageService(AccountLockManager lockManager, UserDatabase userDb) {
        this.lockManager = lockManager;
        this.userDb = userDb;
    }

    public void makeVoiceCall(UserAccount user, int minutes) throws PlanExpiredException {
        double cost = minutes * 1.0;
        if (user.getRemainingDays() <= 0 && user.getTalktimeBalance() < cost) {
            throw new PlanExpiredException("No active validity plan and insufficient talktime balance!");
        }
        if (user.getRemainingDays() > 0) {
            System.out.println("[CALL] Free unlimited call for " + minutes + " mins under active plan.");
        } else {
            user.deductTalktimeBalance(cost);
            userDb.syncUserToDB(user); // Persist deducted talktime
            System.out.println("[CALL] Deducted Rs." + cost + " from Talktime. Remaining: Rs."
                    + user.getTalktimeBalance());
        }
    }

    public void browseInternet(UserAccount user, double mb)
            throws PlanExpiredException, DataLimitExceededException {
        lockManager.consumeData(user, mb);
        userDb.syncUserToDB(user); // Persist remaining daily data
    }
}