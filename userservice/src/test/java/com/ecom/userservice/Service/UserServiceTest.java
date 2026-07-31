//package com.ecom.userservice.Service;
//
//import com.ecom.userservice.Dto.UserResponseDto;
//import com.ecom.userservice.Entity.Address;
//import com.ecom.userservice.Entity.User;
//import com.ecom.userservice.Enums.UserStatus;
//import com.ecom.userservice.Repository.UserRepository;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.junit.jupiter.MockitoExtension;
//
//import java.util.List;
// import java.util.Optional;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.junit.jupiter.api.Assertions.assertSame;
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.ArgumentMatchers.anyString;
//import static org.mockito.Mockito.verify;
//import static org.mockito.Mockito.when;
//
//@ExtendWith(MockitoExtension.class)
//class UserServiceTest {
//
//    @Mock
//    private UserRepository userRepository;
//
//    @InjectMocks
//    private UserServiceImpl userService;
//
//    @Test
//    void registerUser_shouldAttachAddressToUserBeforeSaving() {
//        // Issue: when a user was registered with an address in the request body,
//        // the address was not being linked to the user before JPA save, so it was
//        // not persisted correctly. This test ensures the fix stays covered.
//        User user = new User();
//        user.setFirstName("John");
//        user.setLastName("Doe");
//        user.setEmail("john@example.com");
//        user.setPhoneNumber("9876543210");
//        user.setPassword("securepass");
//        user.setStatus(UserStatus.ACTIVE);
//
//        Address address = new Address();
//        address.setCity("Mumbai");
//        address.setState("Maharashtra");
//        user.setAddresses(List.of(address));
//
//        when(userRepository.existsByEmail(anyString())).thenReturn(false);
//        when(userRepository.save(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));
//
//        UserResponseDto savedUser = userService.registerUser(user);
//
//        assertEquals(1, savedUser.getAddresses().size());
//        assertSame(savedUser, savedUser.getAddresses().get(0).getUser());
//        verify(userRepository).save(user);
//    }
//
//    @Test
//    void loginUser_shouldReturnUserWhenCredentialsMatch() {
//        User user = new User();
//        user.setEmail("john@example.com");
//        user.setPassword("securepass");
//        user.setStatus(UserStatus.ACTIVE);
//
//        when(userRepository.findByEmail("john@example.com")).thenReturn(Optional.of(user));
//
//        User loggedInUser = userService.loginUser("john@example.com", "securepass");
//
//        assertEquals(user, loggedInUser);
//    }
//}
