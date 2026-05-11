package com.tekup.sdia_s_rev.controller;



import com.tekup.sdia_s_rev.model.User;
import com.tekup.sdia_s_rev.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RequestMapping("/api/users")
@RestController
public class UserController {

    private final UserService userService;


    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PreAuthorize("hasRole('ADMIN')")
    // Get All Users
    @GetMapping("/all")
    public List<User> getAllUsers(){
        return userService.getAll();
    }

    // Get User By ID
    @GetMapping("/get/{id}")
    public User getUserById(@PathVariable Long id){
        return userService.getById(id);
    }

    // Delete User
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id){
        return userService.deleteUser(id);
    }

    @PutMapping("/update")
    public User update(@RequestBody User user){
        return userService.updateUser(user);
    }
}
