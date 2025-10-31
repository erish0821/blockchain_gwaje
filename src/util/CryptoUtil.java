package util;

import java.security.MessageDigest;

/**
 * SHA-256 Hash Utility Class
 * 789 Lecture - SHA-256 Implementation
 */
public class CryptoUtil {

    /**
     * SHA-256 Hash Function
     * Input: Any string data
     * Output: 64-character hexadecimal hash value
     */
    public static String getHash(String input) {
        try {
            // Create SHA-256 MessageDigest instance
            MessageDigest digest = MessageDigest.getInstance("SHA-256");

            // Convert input to bytes and calculate hash
            byte[] hash = digest.digest(input.getBytes("UTF-8"));

            // Convert byte array to hexadecimal string
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                String hex = String.format("%02x", b);
                hexString.append(hex);
            }

            return hexString.toString();

        } catch (Exception e) {
            throw new RuntimeException("SHA-256 hash calculation failed", e);
        }
    }

    /**
     * Test if hash meets mining difficulty
     * difficulty: Number of leading zeros required
     */
    public static boolean hashMeetsDifficulty(String hash, int difficulty) {
        String target = "0".repeat(difficulty);
        return hash.substring(0, difficulty).equals(target);
    }
}
