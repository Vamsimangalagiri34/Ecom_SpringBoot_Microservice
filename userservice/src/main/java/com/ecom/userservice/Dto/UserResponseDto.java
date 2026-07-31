package com.ecom.userservice.Dto;

import com.ecom.userservice.Entity.Address;
import com.ecom.userservice.Enums.UserStatus;
import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
public class UserResponseDto {
    private UUID userId;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private UserStatus status;
    private List<Address> addresses;
}
