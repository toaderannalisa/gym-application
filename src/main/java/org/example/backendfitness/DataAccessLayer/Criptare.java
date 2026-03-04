package org.example.backendfitness.DataAccessLayer;

public class Criptare {

    public static String encryptPassword(String password) {
        // Nu mai criptează - returnează parola ca atare
        return password;
    }

    public static String decryptPassword(String encodedPassword) {
        // Nu mai decriptează - returnează parola ca atare
        return encodedPassword;
    }

    public static boolean checkPassword(String rawPassword, String storedPassword) {
        if (rawPassword == null || storedPassword == null) {
            return false;
        }
        // Comparație directă - fără criptare
        return rawPassword.equals(storedPassword);
    }

    public static boolean isValidPassword(String password) {
        if (password == null || password.trim().isEmpty()) {
            return false;
        }

        String trimmedPassword = password.trim();

        // Verifică lungimea minimă
        if (trimmedPassword.length() < 3) {
            return false;
        }

        // Verifică lungimea maximă
        if (trimmedPassword.length() > 128) {
            return false;
        }

        return true;
    }

    public static String generateTempPassword(int length) {
        if (length < 3 || length > 32) {
            length = 8; // lungime default
        }

        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder tempPassword = new StringBuilder();

        java.util.Random random = new java.util.Random();
        for (int i = 0; i < length; i++) {
            tempPassword.append(chars.charAt(random.nextInt(chars.length())));
        }

        return tempPassword.toString();
    }

    public static boolean isBCryptHash(String hash) {
        return false; // Nu mai folosim BCrypt
    }

    public static boolean verifyPasswordWithMigration(String password, String storedPassword) {
        return checkPassword(password, storedPassword);
    }

    public static int getBCryptStrength() {
        return 0; // Nu mai folosim BCrypt
    }
}