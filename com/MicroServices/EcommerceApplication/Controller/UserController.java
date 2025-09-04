package com.MicroServices.EcommerceApplication.Controller;

import com.MicroServices.EcommerceApplication.Model.UserModel;
import com.MicroServices.EcommerceApplication.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping("/users")
    public ResponseEntity<List<UserModel>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/user/{id}")
    public Optional<UserModel> getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    @PostMapping("/addUser")
    public UserModel saveUser(@RequestBody UserModel user) {
        return userService.saveUser(user);
    }

    @PutMapping("/updateUser/{id}")
    public ResponseEntity<UserModel> updateUser(@PathVariable long id, @RequestBody UserModel updatedUser) {
        UserModel user = userService.updateUser(id, updatedUser);
        return ResponseEntity.ok(user);
    }

    @DeleteMapping("/user/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
}
