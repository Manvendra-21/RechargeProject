public abstract class Plan implements Rechargeable, Comparable<Plan> {
    protected String planId;
    protected String planName;
    protected double price;
    protected int validityDays;

    public Plan(String planId, String planName, double price, int validityDays) {
        this.planId = planId;
        this.planName = planName;
        this.price = price;
        this.validityDays = validityDays;
    }

    public String getPlanId() { return planId; }
    public String getPlanName() { return planName; }
    public double getPrice() { return price; }
    public int getValidityDays() { return validityDays; }

    @Override
    public int compareTo(Plan other) {
        return Double.compare(this.price, other.price);
    }

    @Override
    public String getPlanSummary() {
        return String.format("[%s] %s - Rs.%.2f (%d Days)", planId, planName, price, validityDays);
    }
}
