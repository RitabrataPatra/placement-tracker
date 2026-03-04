package com.placemntTracker.pt.services;

import com.placemntTracker.pt.dtos.DsaTrackerResponse;
import com.placemntTracker.pt.dtos.LoginRequest;
import com.placemntTracker.pt.dtos.UserRequest;
import com.placemntTracker.pt.dtos.UserResponse;
import com.placemntTracker.pt.models.User;

import java.util.List;

public interface UserService {
List<UserResponse> getAllUsers();
UserResponse createUser(UserRequest userRequest);

String deleteUser(String email);


UserResponse updateUser(Long id , UserRequest userRequest);

String loginUser(LoginRequest loginRequest);
}
