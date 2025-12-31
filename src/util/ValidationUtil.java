public static boolean isValidEmail(String email) {
    return email != null && EMAIL_PATTERN.matcher(email).matches();
}

public static boolean isValidPhone(String phone) {
    return phone != null && PHONE_PATTERN.matcher(phone).matches();
}

public static boolean isValidNIC(String nic) {
    if (nic == null) return false;
    return NIC_OLD_PATTERN.matcher(nic).matches() || 
           NIC_NEW_PATTERN.matcher(nic).matches();
}

public static boolean isValidYear(int year) {
    int currentYear = java.time.Year.now().getValue();
    return year >= 1900 && year <= currentYear;
}

public static boolean isValidPrice(BigDecimal price) {
    return price != null && price.compareTo(BigDecimal.ZERO) > 0;
}

public static boolean isValidPercentage(BigDecimal percentage) {
    return percentage != null && 
           percentage.compareTo(BigDecimal.ZERO) >= 0 && 
           percentage.compareTo(new BigDecimal("100")) <= 0;  // Fixed: changed "100" to 0
}

public static boolean isEmpty(String str) {
    return str == null || str.trim().isEmpty();
}

public static boolean isValidCode(String code) {
    return !isEmpty(code) && code.matches("^[A-Z0-9]+$");
}