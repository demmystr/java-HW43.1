package com.example.Spring_Boot_Security.service;

import com.example.Spring_Boot_Security.dto.UserRegistrationDto;
import com.example.Spring_Boot_Security.entity.User;

import java.util.List;

public interface UserService {
    User register(UserRegistrationDto dto);
    List<User> findAll();
}


