package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.User;

@Service
public class UserService {

    final private List<User> users = new ArrayList<>();

    public UserService() {
        users.add(new User(101, "Rahul", "rahul@gmail.com"));
        users.add(new User(102, "Amit", "amit@gmail.com"));
        users.add(new User(103, "Priya", "priya@gmail.com"));
    }

    public List<User> getAllUsers() {
        return users;
    }

    public User getUserById(int id) {
        for (User user : users) {
            if (user.getId() == id) {
                return user;
            }
        }
        throw new RuntimeException("User not found with id: " + id);
    }

    public User addUser(User user) {
        users.add(user);
        return user;
    }

    public User patchUser(int id, User updatedUser){
        for(User curUser : users){
            if(curUser.getId()==id){
                if (updatedUser.getName() != null) curUser.setName(updatedUser.getName());
                if (updatedUser.getEmail() != null) curUser.setEmail(updatedUser.getEmail());
                return curUser;
            }
        }
        return null;
    }

    public boolean deleteUser(int id) {
        for (User user : users) {
            if (user.getId() == id) {
                users.remove(user);
                return true;
            }
        }
        return false;
    }

    // delete multiple use simulataneously
    public int deleteMultipleUsers(List<Integer> ids) {
        int originalSize = users.size();
        users.removeIf(user -> ids.contains(user.getId()));
        return originalSize - users.size();
    }

    public User updateUser(int id, User updatedUser) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getId() == id) {
                users.set(i, updatedUser);
                return updatedUser;
            }
        }
        return null;
    }
}
