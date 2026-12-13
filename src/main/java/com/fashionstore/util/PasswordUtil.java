package com.fashionstore.util;

import org.mindrot.jbcrypt.BCrypt;

public class PasswordUtil {

    // Turns "mypassword" into a hash like "$2a$10$..." that is safe to store
    public static String hashPassword(String plainPassword) {
        return BCrypt.hashpw(plainPassword, BCrypt.gensalt());
    }

    // Checks the password typed at login against the hash stored in the database
    public static boolean checkPassword(String plainPassword, String hashedPassword) {
        return BCrypt.checkpw(plainPassword, hashedPassword);
    }
}