public class AccountLockManager {

    public synchronized void consumeData(UserAccount user, double mbToUse)
            throws PlanExpiredException, DataLimitExceededException {
        if (user.getRemainingDays() <= 0) {
            throw new PlanExpiredException("Your plan has expired! Please recharge.");
        }
        if (user.getRemainingDailyDataMB() < mbToUse) {
            throw new DataLimitExceededException(
                "Insufficient daily data! Available: " + user.getRemainingDailyDataMB() + " MB");
        }
        user.setRemainingDailyDataMB(user.getRemainingDailyDataMB() - mbToUse);
        System.out.println("[DATA USED] " + mbToUse + " MB used. Remaining today: "
                + user.getRemainingDailyDataMB() + " MB");
    }

    public synchronized void resetDailyData(UserAccount user) {
        if (user.getRemainingDays() > 0 && user.getDailyDataQuotaMB() > 0) {
            user.setRemainingDailyDataMB(user.getDailyDataQuotaMB());
        }
    }

    public synchronized void decrementValidityDay(UserAccount user) {
        if (user.getRemainingDays() > 0) {
            user.setRemainingDays(user.getRemainingDays() - 1);
            if (user.getRemainingDays() == 0) {
                user.setRemainingDailyDataMB(0);
            }
        }
    }
}
