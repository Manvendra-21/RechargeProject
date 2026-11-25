public class BoosterDataPlan extends Plan {
    public BoosterDataPlan() {
        super("B19", "1GB Data Booster Add-On", 19.0, 0);
    }

    @Override
    public void applyBenefit(UserAccount user) {
        user.setRemainingDailyDataMB(user.getRemainingDailyDataMB() + 1024.0);
    }
}
