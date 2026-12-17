public class RechargeService {
    private UserDatabase userDb;
    private PlanCatalog catalog;
    private OfferZone offerZone;
    private TransactionHistory history;

    public RechargeService(UserDatabase userDb, PlanCatalog catalog,
                           OfferZone offerZone, TransactionHistory history) {
        this.userDb = userDb;
        this.catalog = catalog;
        this.offerZone = offerZone;
        this.history = history;
    }

    public void processRecharge(String mobile, String planId, String promoCode)
            throws InvalidMobileException, PlanNotFoundException, InsufficientBalanceException {
        NumberValidator.validateMobile(mobile);
        UserAccount user = userDb.getUser(mobile);
        Plan plan = catalog.findPlanById(planId);

        double finalPrice = offerZone.applyPromo(promoCode, plan.getPrice());
        if (user.getWalletBalance() < finalPrice) {
            throw new InsufficientBalanceException(
                "Wallet balance Rs." + user.getWalletBalance() + " is less than Rs." + finalPrice);
        }

        user.setWalletBalance(user.getWalletBalance() - finalPrice);
        plan.applyBenefit(user);
        userDb.syncUserToDB(user); // Persist updated wallet, validity & daily data in MySQL

        Transaction txn = new Transaction(mobile, plan.getPlanName(), finalPrice);
        history.addTransaction(txn);

        System.out.println(ReceiptBuilder.buildReceipt(user, plan, finalPrice));
    }
}
