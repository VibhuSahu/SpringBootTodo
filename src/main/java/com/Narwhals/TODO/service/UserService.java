package com.Narwhals.TODO.service;

import java.util.List;
import java.util.UUID;

import com.Narwhals.TODO.dto.user.UserDto;
import com.Narwhals.TODO.dto.user.UserResponseDto;



/**
 * Service interface for managing users in the TODO application.
 * This interface defines the contract for user-related operations, including
 * creating, retrieving, updating, and deleting users.
 * 
 * @author Vibhu sahu
 * Please see the {@link com.Narwhals.TODO.service.UserService} class for true identity
 * @implSpec This interface should be implemented by a class that provides the actual logic for user management, such as interacting with a database or an external API.
 * @version 1.0
 * @since 2026-03-01
 */
public interface UserService {

    // CRUD operations

    // Retrieve all users
    List<UserResponseDto> getAllUsers();

    // Creating a new user
    UserResponseDto createUser(UserDto userDto);

    // Retrieving a user by ID
    UserResponseDto getUserById(UUID id);

    // Updating an existing user
    UserResponseDto updateUser(UUID id, UserDto userDto);

    // Deleting a user by ID
    boolean deleteUser(UUID id);

    

    // // generateAccess And RefereshTokens
    // userTokens generateAccessAndRefreshTokens(UserEntity user);

    // // Creating a new user
    // UserResponseDto userRegister(UserEntity user);

    // // Retrieving a user by ID
    // UserResponseDto userLogin(Integer id);

    // // Updating an existing user
    // UserResponseDto userLogout(Integer id, UserEntity user);

    // // Deleting a user by ID
    // boolean userDelete(Integer id);

    // // Refreshing the access token using the refresh token
    // userTokens refreshAccessToken(String refreshToken);

    // // Changing the current password of a user
    // String changeCurrentPassword(Integer id, String oldPassword, String newPassword);

    // // Getting the current user details
    // UserDto getCurrentUser(Integer id);

    // // Updating the account details of a user
    // UserDto updateAccountDetails(Integer id, userDto userDto);

    // // Updating the avatar of a user
    // UserDto updateUserAvatar(Integer id, String avatarUrl);

    // // Getting the profile of a user
    // UserDto getUserProfile(Integer id);

    // // Getting the watch history of a user
    // String getWatchHistory(Integer id);


}
