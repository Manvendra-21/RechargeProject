public class UsageService {
    private AccountLockManager lockManager;

    public UsageService(AccountLockManager lockManager) {
        this.lockManager = lockManager;
    }

    public void makeVoiceCall(UserAccount user, int minutes) throws PlanExpiredException {
        double cost = minutes * 1.0; // Rs. 1 per minute
        if (user.getRemainingDays() <= 0 && user.getTalktimeBalance() < cost) {
            throw new PlanExpiredException("No active validity plan and insufficient talktime balance!");
        }
        if (user.getRemainingDays() > 0) {
            System.out.println("[CALL] Free unlimited call for " + minutes + " mins under active plan.");
        } else {
            user.deductTalktimeBalance(cost);
            System.out.println("[CALL] Deducted Rs." + cost + " from Talktime. Remaining: Rs."
                    + user.getTalktimeBalance());
        }
    }

    public void browseInternet(UserAccount user, double mb)
            throws PlanExpiredException, DataLimitExceededException {
        lockManager.consumeData(user, mb);
    }
}
