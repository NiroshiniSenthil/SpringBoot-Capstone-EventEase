package com.eventease.service;

import java.util.List;
import com.eventease.dto.UserDTO;
import com.eventease.entity.User;

public interface UserService {
    User createUser(UserDTO userDTO);
    List<User> getAllUsers();
}