
package com.smartparking.services;

import com.smartparking.model.User;

public class UserManager {

    private User[] users;
    private int userCount;
    private int nextUserId;

    public UserManager() {
        users = new User[100];
        userCount = 0;
        nextUserId = 1;
    }

    public User registerUser(String name,
                             String email,
                             String phoneNumber) {

        if (name == null || name.trim().isEmpty()) {
            System.out.println("Name cannot be empty.");
            return null;
        }

        if (email == null
                || !email.trim().contains("@")
                || email.trim().length() < 5) {
            System.out.println("Invalid email.");
            return null;
        }

        if (phoneNumber == null
                || !phoneNumber.matches("[0-9]{10}")) {
            System.out.println("Phone must contain 10 digits.");
            return null;
        }

        email = email.trim().toLowerCase();
        name = name.trim();

        if (findUserByEmail(email) != null) {
            System.out.println("Email already registered.");
            return null;
        }

        if (userCount == users.length) {
            System.out.println("User storage is full.");
            return null;
        }

        User user = new User(
                nextUserId,
                name,
                email,
                phoneNumber
        );

        users[userCount] = user;
        userCount++;
        nextUserId++;

        System.out.println("User registered successfully.");
        return user;
    }

    public User findUserById(int userId) {
        for (int i = 0; i < userCount; i++) {
            if (users[i].getUserId() == userId) {
                return users[i];
            }
        }

        return null;
    }

    public User findUserByEmail(String email) {
        if (email == null) {
            return null;
        }

        email = email.trim().toLowerCase();

        for (int i = 0; i < userCount; i++) {
            if (users[i].getEmail().equals(email)) {
                return users[i];
            }
        }

        return null;
    }

    public void viewAllUsers() {
        if (userCount == 0) {
            System.out.println("No users registered.");
            return;
        }

        for (int i = 0; i < userCount; i++) {
            users[i].displayUser();
        }
    }

    public boolean updateUser(int userId,
                              String newName,
                              String newEmail,
                              String newPhoneNumber) {

        User user = findUserById(userId);

        if (user == null) {
            System.out.println("User not found.");
            return false;
        }

        if (newName == null || newName.trim().isEmpty()) {
            System.out.println("Name cannot be empty.");
            return false;
        }

        if (newEmail == null
                || !newEmail.trim().contains("@")
                || newEmail.trim().length() < 5) {
            System.out.println("Invalid email.");
            return false;
        }

        if (newPhoneNumber == null
                || !newPhoneNumber.matches("[0-9]{10}")) {
            System.out.println("Phone must contain 10 digits.");
            return false;
        }

        newEmail = newEmail.trim().toLowerCase();

        User existingUser = findUserByEmail(newEmail);

        if (existingUser != null
                && existingUser.getUserId() != userId) {
            System.out.println("Email already used by another user.");
            return false;
        }

        user.setName(newName.trim());
        user.setEmail(newEmail);
        user.setPhoneNumber(newPhoneNumber);

        System.out.println("User profile updated successfully.");
        return true;
    }

    public boolean deleteUser(int userId) {
        for (int i = 0; i < userCount; i++) {
            if (users[i].getUserId() == userId) {

                for (int j = i; j < userCount - 1; j++) {
                    users[j] = users[j + 1];
                }

                users[userCount - 1] = null;
                userCount--;

                System.out.println("User deleted successfully.");
                return true;
            }
        }

        System.out.println("User not found.");
        return false;
    }

    public int getTotalUsers() {
        return userCount;
    }
}
