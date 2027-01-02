package com.example.demo.controller;
// adding a comment, just to check the working tree of temp branch
// added onother line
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

// adding another comment in main branch
import com.example.demo.dto.UserPatchRequest;
import com.example.demo.dto.UserRequest;
import com.example.demo.model.User;
import com.example.demo.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    // GET 
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getUserById(@PathVariable int id) {
        User user = userService.getUserById(id);
        return ResponseEntity.ok(user);
    }

    // POST
    @PostMapping
    public ResponseEntity<User> addUser(
            @Valid @RequestBody UserRequest userRequest) {

        User user = new User();
        user.setName(userRequest.getName());
        user.setEmail(userRequest.getEmail());

        User savedUser = userService.addUser(user);

        return ResponseEntity
                .created(URI.create("/users/" + savedUser.getId()))
                .body(savedUser);
    }

    // PATCH
    @PatchMapping("/{id}")
    public ResponseEntity<User> patchUser(@PathVariable int id, @Valid @RequestBody UserPatchRequest userPatchRequest) {
        User user = new User();
        user.setName(userPatchRequest.getName());
        user.setEmail(userPatchRequest.getEmail());
        User updatedUser = userService.patchUser(id, user);
        return ResponseEntity.ok(updatedUser);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable int id) {
        userService.deleteUser(id);
        // below will function will not return any message in case of success while it will also handle exception case
        return ResponseEntity.noContent().build();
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

    // PUT
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser( @PathVariable int id, @Valid @RequestBody UserRequest userRequest) {
        User user = new User();
        user.setName(userRequest.getName());
        user.setEmail(userRequest.getEmail());
        User updatedUser = userService.updateUser(id, user);
        return ResponseEntity.ok(updatedUser);
    }

    // temporary function just for the purpose of testing
    @GetMapping("/test-error")
    public String testError() {
        throw new RuntimeException("Something went wrong on the server while Testing global exception handler");
    }
}
