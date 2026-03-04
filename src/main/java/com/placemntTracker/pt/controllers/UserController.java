package com.placemntTracker.pt.controllers;

import com.placemntTracker.pt.dtos.LoginRequest;
import com.placemntTracker.pt.dtos.UserRequest;
import com.placemntTracker.pt.dtos.UserResponse;
import com.placemntTracker.pt.repositories.UserRepository;
import com.placemntTracker.pt.services.UserService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@AllArgsConstructor
public class UserController {
private final UserService userService;

@PostMapping
public ResponseEntity<UserResponse> createUser(@RequestBody UserRequest userRequest){
    return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(userRequest));
}

@GetMapping
    public ResponseEntity<List<UserResponse>> getAllUsers(){
        List<UserResponse> allUsers = userService.getAllUsers();
        return ResponseEntity.ok(allUsers);
}
@PutMapping("/{id}")
public ResponseEntity<UserResponse> updateUser(@PathVariable Long id, @RequestBody UserRequest userRequest){
    return ResponseEntity.status(HttpStatus.ACCEPTED).body(userService.updateUser(id, userRequest));
}

@PostMapping("/login")
public ResponseEntity<String> loginUser(@RequestBody LoginRequest loginRequest){
    return ResponseEntity.status(HttpStatus.ACCEPTED).body(userService.loginUser(loginRequest));
}

@DeleteMapping
    public String deleteUser(@RequestParam String email){
        return userService.deleteUser(email);
    }

}
