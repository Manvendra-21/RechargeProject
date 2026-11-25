import java.util.HashSet;

public class OfferZone {
    private HashSet<String> validPromoCodes = new HashSet<>();

    public OfferZone() {
        validPromoCodes.add("SAVE20");
        validPromoCodes.add("STUDENT50");
        validPromoCodes.add("FIRST10");
    }

    public double applyPromo(String code, double originalPrice) {
        if (code == null || code.trim().isEmpty()) {
            return originalPrice;
        }
        String formatted = code.trim().toUpperCase();
        if (validPromoCodes.contains(formatted)) {
            System.out.println("Promo Code [" + formatted + "] applied! Rs.20 discount.");
            return Math.max(0, originalPrice - 20.0);
        }
        System.out.println("Invalid promo code. Proceeding with regular price.");
        return originalPrice;
    }
}
