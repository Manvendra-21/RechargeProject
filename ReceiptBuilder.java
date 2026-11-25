public class ReceiptBuilder {
    public static String buildReceipt(UserAccount user, Plan plan, double finalPrice) {
        StringBuilder sb = new StringBuilder();
        sb.append("\n================ RECHARGE RECEIPT ================\n");
        sb.append("Customer Name : ").append(user.getUserName()).append("\n");
        sb.append("Mobile Number : ").append(user.getMobileNumber()).append("\n");
        sb.append("Plan Activated: ").append(plan.getPlanName()).append("\n");
        sb.append("Amount Paid   : Rs.").append(String.format("%.2f", finalPrice)).append("\n");
        sb.append("Validity Left : ").append(user.getRemainingDays()).append(" Days\n");
        sb.append("Daily Data    : ").append(user.getRemainingDailyDataMB()).append(" MB\n");
        sb.append("Talktime Bal  : Rs.").append(String.format("%.2f", user.getTalktimeBalance())).append("\n");
        sb.append("==================================================\n");
        return sb.toString();
    }
}
