package com.fashionstore.dao;

import com.fashionstore.model.User;

public interface UserDAO {

    // Register page: insert a new user (password must already be hashed)
    boolean registerUser(User user);

    // Register page: check if the email is already taken
    boolean emailExists(String email);

    // Login page: find a user by email (the servlet then verifies the password)
    User findByEmail(String email);

    // Profile page: load a user's details
    User findById(int userId);

    // Profile page: update name, phone and address
    boolean updateProfile(User user);

    // Profile page: change password (new password must already be hashed)
    boolean updatePassword(int userId, String hashedPassword);
}