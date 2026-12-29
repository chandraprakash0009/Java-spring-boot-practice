package com.example.demo.controller;

import java.net.URI;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.User;
import com.example.demo.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable int id) {
        User user = userService.getUserById(id);
        if (user != null) {
            return ResponseEntity.ok(user);
        }
        return ResponseEntity.notFound().build();
    }

    // @PostMapping
    // public ResponseEntity<User> addUser(@RequestBody User user) {
    //     User newuser = userService.addUser(user);
    //     if(newuser!=null)   return ResponseEntity.status(HttpStatus.CREATED).body(newuser);
    //     return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
    // }
    @PostMapping
    public ResponseEntity<User> addUser(@RequestBody User user) {
        User savedUser = userService.addUser(user);
        return ResponseEntity.created(URI.create("/users/" + savedUser.getId())).body(savedUser);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<User> patchUser( @PathVariable int id, @RequestBody User user) {
        User updatedUser = userService.patchUser(id, user);
        if (updatedUser != null) {
            return ResponseEntity.ok(updatedUser);
        }
        return ResponseEntity.notFound().build();
    }

    // delete by id
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable int id) {
        boolean deleted = userService.deleteUser(id);
        if (deleted) {
            return ResponseEntity.status(HttpStatus.OK).body("deleted");
        }
        return ResponseEntity.notFound().build();
    }

    // delete multiple user by id
    @DeleteMapping
    public ResponseEntity<String> deleteManyUsers(@RequestParam List<Integer> ids) {
        int deleted = userService.deleteMultipleUsers(ids);
        if(deleted==0){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No matching users found");
        }
        if (deleted != ids.size()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Some users could not found");
        }
        return ResponseEntity.ok(deleted + " users deleted successfully");
    }

    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser( @PathVariable int id, @RequestBody User user) {
        User updatedUser = userService.updateUser(id, user);
        if (updatedUser != null) {
            return ResponseEntity.ok(updatedUser);
        }
        return ResponseEntity.notFound().build();
    }
}
