package com.groot.passwordUtil;

import java.security.SecureRandom;
import java.util.Base64;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class PasswordUtil {

    private static final int ITERATIONS = 10000;
    private static final int KEY_LENGTH = 256;

    // Generate a secure salt
    private static byte[] generateSalt() throws Exception {
        SecureRandom sr = new SecureRandom();
        byte[] salt = new byte[16]; // Salt length in bytes
        sr.nextBytes(salt);
        return salt;
    }

    // Hash a password with PBKDF2
    public static String hashPassword(String password) throws Exception {
        byte[] salt = generateSalt();
        PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), salt, ITERATIONS, KEY_LENGTH);
        SecretKeyFactory skf = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
        byte[] hash = skf.generateSecret(spec).getEncoded();
        // Combine salt and hash for storage
        return Base64.getEncoder().encodeToString(salt) + ":" + Base64.getEncoder().encodeToString(hash);
    }

    // Check if a plain password matches a hashed password
    public static boolean checkPassword(String password, String storedHash) throws Exception {
        String[] parts = storedHash.split(":");
        byte[] salt = Base64.getDecoder().decode(parts[0]);
        byte[] storedHashBytes = Base64.getDecoder().decode(parts[1]);

        PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), salt, ITERATIONS, KEY_LENGTH);
        SecretKeyFactory skf = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
        byte[] hash = skf.generateSecret(spec).getEncoded();

        // Compare stored hash with computed hash
        return java.util.Arrays.equals(storedHashBytes, hash);
    }
    public static void main(String[] args) throws Exception {
//    	System.out.println(PasswordUtil.checkPassword("admin","A9R4LI3lcr6krRGHvc9TUg==:Z5wW6UvhLoLnaCKNcOkk1S+2UaSI4NHYLPs//z5kbgY="));
    	System.out.println(PasswordUtil.hashPassword("admin"));
    }
}
