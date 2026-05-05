package service;

import model.User;
import util.FileDatabase;

import java.util.ArrayList;
import java.util.List;

public class UserService {

    private static final String FILE_NAME = "user.txt";

    // Create new user
    public boolean createUser(User user) throws Exception {
        user.setId(FileDatabase.getNextId(FILE_NAME));
        String[] record = {
                String.valueOf(user.getId()),
                user.getName(),
                user.getEmail(),
                user.getPassword(),
                user.getPhone() != null ? user.getPhone() : "",
                user.getAddress(),
                String.valueOf(user.isActive())
        };
        return FileDatabase.addRecord(FILE_NAME, record);
    }

    // Authenticate user login
    public User authenticate(String email, String password) {
        List<String[]> records = FileDatabase.readAll(FILE_NAME);
        for (String[] record : records) {
            if (record[2].equals(email) && record[3].equals(password)) {
                return mapToUser(record);
            }
        }
        return null;
    }

    // Get user by ID
    public User getUserById(int id) {
        List<String[]> records = FileDatabase.readAll(FILE_NAME);
        for (String[] record : records) {
            if (Integer.parseInt(record[0]) == id) {
                return mapToUser(record);
            }
        }
        return null;
    }

    // Get all users
    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        List<String[]> records = FileDatabase.readAll(FILE_NAME);
        for (String[] record : records) {
            users.add(mapToUser(record));
        }
        return users;
    }

    // Update user
    public boolean updateUser(User user) throws Exception {
        String[] record = {
                String.valueOf(user.getId()),
                user.getName(),
                user.getEmail(),
                user.getPassword(),
                user.getPhone() != null ? user.getPhone() : "",
                user.getAddress(),
                String.valueOf(user.isActive())
        };
        return FileDatabase.updateRecord(FILE_NAME, String.valueOf(user.getId()), record);
    }

    // Delete user
    public boolean deleteUser(int id) throws Exception {
        return FileDatabase.deleteRecord(FILE_NAME, String.valueOf(id));
    }

    // Count total users
    public int getUserCount() {
        return FileDatabase.readAll(FILE_NAME).size();
    }

    // Helper: Map record to User object
    private User mapToUser(String[] record) {
        User user = new User();
        user.setId(Integer.parseInt(record[0]));
        user.setName(record[1]);
        user.setEmail(record[2]);
        user.setPassword(record[3]);
        user.setPhone(record[4]);
        user.setAddress(record[5]);
        user.setActive(Boolean.parseBoolean(record[6]));
        return user;
    }
}

