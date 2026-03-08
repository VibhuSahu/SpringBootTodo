package com.Narwhals.TODO.dto.user;

import lombok.Data;


/**
* Data Transfer Object (DTO) for User information in the TODO application.
* This class encapsulates the access and refresh tokens for a user, typically used in authentication and authorization processes.
* 
* Please see the {@link com.Narwhals.TODO.dto.user.userTokens} class for true identity
* @author polarbear
*/
@Data
public class userTokens {
    private String accessToken;
    private String refreshToken;
}
