package com.ecom.userservice.Service;

import com.ecom.userservice.Dto.LoginRequestDto;
import com.ecom.userservice.Dto.RegisterRequestDto;
import com.ecom.userservice.Dto.UserResponseDto;
import com.ecom.userservice.Entity.User;
import com.ecom.userservice.Exception.CustomException;
import com.ecom.userservice.Repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserServiceImpl(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @Override
    public UserResponseDto registerUser(RegisterRequestDto requestDto) {
        if (userRepository.existsByEmail(requestDto.getEmail())) {
            throw new CustomException("Email already exists");
        }

        User user = userMapper.toEntity(requestDto);
        if (user.getAddresses() != null) {
            user.getAddresses().forEach(address -> address.setUser(user));
        }

        User savedUser = userRepository.save(user);
        return userMapper.toResponseDto(savedUser);
    }


    @Override
    public UserResponseDto loginUser(LoginRequestDto requestDto) {
        User user = userRepository.findByEmail(requestDto.getEmail())
                .orElseThrow(() -> new CustomException("Invalid email or password"));

        if (!requestDto.getPassword().equals(user.getPassword())) {
            throw new CustomException("Invalid email or password");
        }

        return userMapper.toResponseDto(user);
    }



}
