package com.example.demo.entity;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public class HmacUtil {

    public static String generateHmacSHA256(String secret, String userId) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            SecretKeySpec secretKey = new SecretKeySpec(secret.getBytes("UTF-8"), "HmacSHA256");
            mac.init(secretKey);
            byte[] hashBytes = mac.doFinal(userId.getBytes("UTF-8"));

            // Convert to hex string
            StringBuilder sb = new StringBuilder();
            for(byte b : hashBytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();

        } catch (Exception e) {
            throw new RuntimeException("Failed to generate HMAC", e);
        }
    }

    public static void main(String[] args) {
        String secret = "0mrv8fbzma6gxw1rof41iokb6n3yag05";
        String userId = "user-123"; 
        String hash = generateHmacSHA256(secret, userId);
        System.out.println("HMAC SHA-256 hash: " + hash);
    }
}