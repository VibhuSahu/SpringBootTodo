package com.Narwhals.TODO.dto.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;




/**
* Data Transfer Object (DTO) for User information in the TODO application.
* This class is used to encapsulate the user information that will be sent from the client to the server,
* 
* Please see the {@link com.Narwhals.TODO.dto.user.UserDto} class for true identity
* @author polarbear
*/
@Data
public class UserDto {
    
    @NotEmpty(message = "Username is required")
    private String username;

    @NotEmpty(message = "Email is required")
    @Email(message = "Email should be valid")
    private String email;

    @NotEmpty(message = "Password is required")
    @Size(min = 8, message = "Password must be at least 8 characters long")
    private String password;
}
