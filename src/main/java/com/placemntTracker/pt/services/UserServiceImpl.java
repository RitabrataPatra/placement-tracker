package com.placemntTracker.pt.services;

import com.placemntTracker.pt.dtos.LoginRequest;
import com.placemntTracker.pt.dtos.UserRequest;
import com.placemntTracker.pt.dtos.UserResponse;
import com.placemntTracker.pt.models.User;
import com.placemntTracker.pt.repositories.UserRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor

public class UserServiceImpl implements UserService{
    private final UserRepository userRepository;

    @Override
    public List<UserResponse> getAllUsers(){
        List<User> allUsers =  userRepository.findAll();
        return allUsers
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public UserResponse createUser(UserRequest userRequest) {
        if (userRepository.existsByEmail(userRequest.getEmail())) {
            throw new RuntimeException("Email already exists");
        }
        User user = User.builder()
                .fullName(userRequest.getFullName())
                .email(userRequest.getEmail())

                .build();



        // Save to DB
        User savedUser = userRepository.save(user);

        return mapToResponse(savedUser);
    }
    @Override
    public UserResponse updateUser(Long id , UserRequest userRequest) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setFullName(userRequest.getFullName());
        user.setEmail(userRequest.getEmail());
//        user.setPassword(userRequest.getPassword());

        User savedUser = userRepository.save(user);
        return mapToResponse(savedUser);
    }
    @Override
   public String deleteUser(String email){
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("No such user exists to delete"));

        userRepository.delete(user);
        return ("User deleted with email : " + email);
    }

    @Override
    public String loginUser(LoginRequest loginRequest){
        User user = userRepository.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new RuntimeException("No such user exists"));



        return "Invalid password / email";
    }


    public UserResponse mapToResponse(User user) {
        return UserResponse.builder()
                .fullName(user.getFullName())
                .email(user.getEmail())
                .createdAt(user.getCreatedAt())
                .build();
    }
}
