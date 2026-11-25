public class Transaction {
    private static int idCounter = 1000;
    private String txnId;
    private String mobileNumber;
    private String planName;
    private double amountPaid;

    public Transaction(String mobileNumber, String planName, double amountPaid) {
        this.txnId = "TXN" + (++idCounter);
        this.mobileNumber = mobileNumber;
        this.planName = planName;
        this.amountPaid = amountPaid;
    }

    @Override
    public String toString() {
        return txnId + " | Mobile: " + mobileNumber + " | " + planName + " | Paid: Rs." + amountPaid;
    }
}
