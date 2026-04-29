package com.gopi.user_service.service;

import com.gopi.user_service.dto.UserRequest;
import com.gopi.user_service.entity.User;

import java.util.List;

public interface UserService {
    User registerUser(UserRequest request);

    User getUserById(Long id);

    List<User> getAllUsers();
}
