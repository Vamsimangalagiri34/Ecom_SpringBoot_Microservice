package com.ecom.userservice.Service;

import com.ecom.userservice.Dto.LoginRequestDto;
import com.ecom.userservice.Dto.RegisterRequestDto;
import com.ecom.userservice.Dto.UserResponseDto;
import com.ecom.userservice.Entity.User;

public interface UserService {
    UserResponseDto registerUser(RegisterRequestDto requestDto);
    UserResponseDto loginUser(LoginRequestDto requestDto);
}
