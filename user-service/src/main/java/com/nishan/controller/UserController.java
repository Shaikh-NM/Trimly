package com.nishan.controller;

import com.nishan.exception.UserException;
import com.nishan.model.User;
import com.nishan.repository.UserRepository;
import com.nishan.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/users")
public class UserController {
    private final UserService userService;

    @PostMapping("/")
    public ResponseEntity<User> createUser(@RequestBody @Valid User user) {
        return null;
    }

    @GetMapping("/")
    public List<User> getUser() {
        return null;
    }

    @GetMapping("/{userId}")
    public User getUserById(@PathVariable("userId") Long id) {
        return null;
    }

    @PutMapping("/{userId}")
    public User updateUser(@PathVariable("userId") Long id, @RequestBody User user)
            throws Exception {
        return null;
    }

    @DeleteMapping("/{userId}")
    public User deleteUserById(@PathVariable("userId") Long id) throws Exception {
        return null;
    }
}
