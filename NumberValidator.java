public class NumberValidator {
    public static void validateMobile(String mobile) throws InvalidMobileException {
        if (mobile == null) {
            throw new InvalidMobileException("Mobile number cannot be null.");
        }
        String cleaned = mobile.trim();
        if (cleaned.length() != 10) {
            throw new InvalidMobileException("Mobile number must be exactly 10 digits.");
        }
        try {
            Long.parseLong(cleaned); // Wrapper class check
        } catch (NumberFormatException e) {
            throw new InvalidMobileException("Mobile number must contain only digits.");
        }
    }
}
