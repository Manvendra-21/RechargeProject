public class TopUpPlan extends Plan {
    private double talktimeValue;

    public TopUpPlan(String planId, double price, double talktimeValue) {
        super(planId, "Talktime Top-Up Rs." + talktimeValue, price, 0);
        this.talktimeValue = talktimeValue;
    }

    @Override
    public void applyBenefit(UserAccount user) {
        user.addTalktimeBalance(talktimeValue);
    }
}
