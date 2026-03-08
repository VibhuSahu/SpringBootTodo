package com.Narwhals.TODO.dto.user;

import java.util.UUID;

import lombok.Data;


/**
* Data Transfer Object (DTO) for User information in the TODO application.
* This class is used to encapsulate the user information that will be sent as a response to the client, 
* typically after a user has been created or retrieved from the database. It includes fields such as id, username, 
* and email, which are essential for identifying the user without exposing sensitive information like passwords.
* 
* Please see the {@link com.Narwhals.TODO.dto.user.UserResponseDto} class for true identity
* @author polarbear
*/
@Data
public class UserResponseDto {
    private UUID id;
    private String username;
    private String email;
}
