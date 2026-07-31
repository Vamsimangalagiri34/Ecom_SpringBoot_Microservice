package com.ecom.userservice.Service;

import com.ecom.userservice.Dto.RegisterRequestDto;
import com.ecom.userservice.Dto.UserResponseDto;
import com.ecom.userservice.Entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User toEntity(RegisterRequestDto requestDto) {
        User user = new User();
        user.setFirstName(requestDto.getFirstName());
        user.setLastName(requestDto.getLastName());
        user.setEmail(requestDto.getEmail());
        user.setPhoneNumber(requestDto.getPhoneNumber());
        user.setPassword(requestDto.getPassword());
        user.setStatus(requestDto.getStatus());
        user.setAddresses(requestDto.getAddresses());
        return user;
    }

    public UserResponseDto toResponseDto(User user) {
        UserResponseDto responseDto = new UserResponseDto();
        responseDto.setUserId(user.getUserId());
        responseDto.setFirstName(user.getFirstName());
        responseDto.setLastName(user.getLastName());
        responseDto.setEmail(user.getEmail());
        responseDto.setPhoneNumber(user.getPhoneNumber());
        responseDto.setStatus(user.getStatus());
        responseDto.setAddresses(user.getAddresses());
        return responseDto;
    }
}
