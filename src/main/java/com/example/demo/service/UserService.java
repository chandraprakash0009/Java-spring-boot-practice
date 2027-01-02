package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.exception.UserNotFoundException;
import com.example.demo.model.User;

@Service
public class UserService {

    final private List<User> users = new ArrayList<>();

    public UserService() {
        users.add(new User(101, "Rahul", "rahul@gmail.com"));
        users.add(new User(102, "Amit", "amit@gmail.com"));
        users.add(new User(103, "Priya", "priya@gmail.com"));
    }

    // function to generate user id dynamically
    private int generateUserId() {
        return users.stream()
                .mapToInt(User::getId)
                .max()
                .orElse(100) + 1;
    }

    // GET find all users
    public List<User> getAllUsers() {
        return users;
    }

    // GET find user with specific ID
    public User getUserById(int id) {
        for (User user : users) {
            if (user.getId() == id) {
                return user;
            }
        }
        throw new UserNotFoundException("User not found with id: " + id);
    }

    public User addUser(User user) {

        user.setId(generateUserId());
        users.add(user);

        return user;
    }

    // PATCH some details of specific user
    public User patchUser(int id, User updatedUser) {
        for (User curUser : users) {
            if (curUser.getId() == id) {
                if (updatedUser.getName() != null) {
                    curUser.setName(updatedUser.getName());
                }
                if (updatedUser.getEmail() != null) {
                    curUser.setEmail(updatedUser.getEmail());
                }
                return curUser;
            }
        }
        throw new UserNotFoundException("User not found with id: " + id);
    }

    // delete user by ID
    public void deleteUser(int id) {
        boolean deleted = users.removeIf(user -> user.getId() == id);
        if (!deleted) {
            throw new UserNotFoundException("User not found with id: " + id);
        }
    }

    // delete multiple user simulataneously using list of ID
    public int deleteMultipleUsers(List<Integer> ids) {
        int originalSize = users.size();
        users.removeIf(user -> ids.contains(user.getId()));
        return originalSize - users.size();
    }

    // PUT entire details of existing user
    public User updateUser(int id, User updatedUser) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getId() == id) {
                users.set(i, updatedUser);
                return updatedUser;
            }
        }
        throw new UserNotFoundException("User not found with id: " + id);
    }
}
