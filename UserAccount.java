public class UserAccount {
    private String mobileNumber;
    private String userName;
    private double walletBalance;
    private double talktimeBalance;
    private Plan activePlan;
    private int remainingDays;
    private double dailyDataQuotaMB;
    private double remainingDailyDataMB;

    public UserAccount(String mobileNumber, String userName, double walletBalance) {
        this.mobileNumber = mobileNumber;
        this.userName = userName;
        this.walletBalance = walletBalance;
        this.talktimeBalance = 10.0; // Default Rs.10 talktime
        this.remainingDays = 0;
        this.dailyDataQuotaMB = 0.0;
        this.remainingDailyDataMB = 0.0;
    }

    public String getMobileNumber() { return mobileNumber; }
    public String getUserName() { return userName; }
    public double getWalletBalance() { return walletBalance; }
    public void setWalletBalance(double walletBalance) { this.walletBalance = walletBalance; }

    public double getTalktimeBalance() { return talktimeBalance; }
    public void addTalktimeBalance(double amount) { this.talktimeBalance += amount; }
    public void deductTalktimeBalance(double amount) { this.talktimeBalance -= amount; }

    public Plan getActivePlan() { return activePlan; }
    public void setActivePlan(Plan activePlan) { this.activePlan = activePlan; }

    public int getRemainingDays() { return remainingDays; }
    public void setRemainingDays(int remainingDays) { this.remainingDays = remainingDays; }

    public double getDailyDataQuotaMB() { return dailyDataQuotaMB; }
    public void setDailyDataQuotaMB(double dailyDataQuotaMB) { this.dailyDataQuotaMB = dailyDataQuotaMB; }

    public double getRemainingDailyDataMB() { return remainingDailyDataMB; }
    public void setRemainingDailyDataMB(double remainingDailyDataMB) { this.remainingDailyDataMB = remainingDailyDataMB; }
}
