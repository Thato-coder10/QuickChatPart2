package quickchat;

/**
 * Author: Thato
 * Course: PROG5121
 * Description: Handles login validation.
 */
public class Login {

    public boolean checkUserName(String username) {
        // Rule: username must not contain spaces
        return !username.contains(" ");
    }

    public boolean checkPasswordComplexity(String password) {
        // Rule: must contain uppercase, digit, special character, and be at least 8 chars long
        boolean hasUpper = password.matches(".*[A-Z].*");
        boolean hasDigit = password.matches(".*[0-9].*");
        boolean hasSpecial = password.matches(".*[!@#$%^&*()].*");
        boolean longEnough = password.length() >= 8;
        return hasUpper && hasDigit && hasSpecial && longEnough;
    }

    public boolean checkCellPhoneNumber(String number) {
        // Rule: must start with +27 and have exactly 9 digits
        return number.matches("\\+27\\d{9}");
    }
}
