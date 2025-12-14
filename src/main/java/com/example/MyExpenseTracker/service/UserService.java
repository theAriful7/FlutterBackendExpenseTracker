package com.example.MyExpenseTracker.service;

import com.example.MyExpenseTracker.dtos.requestdto.UserRequestDto;
import com.example.MyExpenseTracker.dtos.responsedto.UserResponseDto;

import java.util.List;

public interface UserService {


    UserResponseDto createUser(UserRequestDto dto);

    UserResponseDto getUserById(Long id);

    List<UserResponseDto> getAllUsers();

    UserResponseDto updateUser(Long id, UserRequestDto dto);

    void deleteUser(Long id);
}
