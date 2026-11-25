public class Plan56Days extends Plan {
    public Plan56Days() {
        super("P56", "56-Day Value + 1.5GB/Day", 579.0, 56);
    }

    @Override
    public void applyBenefit(UserAccount user) {
        user.setActivePlan(this);
        user.setRemainingDays(56);
        user.setDailyDataQuotaMB(1536.0);
        user.setRemainingDailyDataMB(1536.0);
    }
}
