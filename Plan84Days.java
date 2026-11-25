public class Plan84Days extends Plan {
    public Plan84Days() {
        super("P84", "84-Day Long Term + 1.5GB/Day", 859.0, 84);
    }

    @Override
    public void applyBenefit(UserAccount user) {
        user.setActivePlan(this);
        user.setRemainingDays(84);
        user.setDailyDataQuotaMB(1536.0);
        user.setRemainingDailyDataMB(1536.0);
    }
}
