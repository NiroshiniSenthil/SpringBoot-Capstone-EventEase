package com.eventease.service.impl;
import java.util.List;
import org.springframework.stereotype.Service;

import com.eventease.dto.UserDTO;
import com.eventease.entity.User;
import com.eventease.repository.UserRepository;
import com.eventease.service.UserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public User createUser(UserDTO dto) {

        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());

        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}