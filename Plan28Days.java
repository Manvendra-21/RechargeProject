public class Plan28Days extends Plan {
    public Plan28Days() {
        super("P28", "28-Day Unlimited + 1.5GB/Day", 299.0, 28);
    }

    @Override
    public void applyBenefit(UserAccount user) {
        user.setActivePlan(this);
        user.setRemainingDays(28);
        user.setDailyDataQuotaMB(1536.0);
        user.setRemainingDailyDataMB(1536.0);
    }
}
