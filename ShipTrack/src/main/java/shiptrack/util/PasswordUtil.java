package shiptrack.util;

import java.security.MessageDigest;
import shiptrack.model.PasswordPolicy;

public class PasswordUtil {

    // Hash password using SHA-256
    public static String hash(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] bytes = md.digest(password.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder();
            for (byte b : bytes) sb.append(String.format("%02x", b));
            return sb.toString();
        } catch (Exception e) {
            throw new RuntimeException("Hashing failed: " + e.getMessage(),e);
        }
    }

    // Check password against stored hash
    public static boolean verify(String password, String storedHash) {
        return hash(password).equals(storedHash);
    }

    // Check password meets policy 
    public static String checkPolicy(String password, PasswordPolicy p) {
        if (password == null || password.isEmpty())
            return "Password cannot be empty.";
        password = password.trim();
        if (password.isEmpty())
            return "Password cannot be empty.";
        
        if (password.length() < p.minLength)
            return "Password must be at least " + p.minLength + " characters.";

        int upper = 0, lower = 0, digit = 0, special = 0;
        for (char c : password.toCharArray()) {
            if      (Character.isUpperCase(c)) upper++;
            else if (Character.isLowerCase(c)) lower++;
            else if (Character.isDigit(c))     digit++;
            else                               special++;
        }

        if (upper   < p.minUppercase) return "Need at least " + p.minUppercase + " uppercase letter(s).";
        if (lower   < p.minLowercase) return "Need at least " + p.minLowercase + " lowercase letter(s).";
        if (digit   < p.minDigits)    return "Need at least " + p.minDigits    + " digit(s).";
        if (special < p.minSpecial)   return "Need at least " + p.minSpecial   + " special character(s).";

        return null; 
    }
}
