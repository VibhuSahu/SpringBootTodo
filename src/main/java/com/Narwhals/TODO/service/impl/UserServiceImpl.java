package com.Narwhals.TODO.service.impl;


// Spring framework and java imports
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

// Project-specific imports
import com.Narwhals.TODO.dto.user.UserDto;
import com.Narwhals.TODO.dto.user.UserResponseDto;
import com.Narwhals.TODO.entity.UserEntity;
import com.Narwhals.TODO.repository.UserRepository;
import com.Narwhals.TODO.service.UserService;

// other imports
import java.util.Optional;
import java.util.UUID;
import java.util.List;
import java.util.ArrayList;
import lombok.RequiredArgsConstructor;


/**
 * Implementation of the UserService interface for managing users in the TODO application.
 * This class provides the actual logic for user-related operations, such as creating,
 * retrieving, updating, and deleting users. It interacts with the underlying data
 * storage (e.g., database) to perform these operations.
 * 
 * @author polarbear
 * Please see the {@link com.Narwhals.TODO.service.impl.UserServiceImpl} interface for true identity
 * @implSpec This class should be annotated with @Service to indicate that it's a service component in the Spring framework. 
 * It should also use @RequiredArgsConstructor to automatically generate a constructor for any final fields that are required for dependency injection.
 * @version 1.0
 * @since 2026-03-01
 */
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {


    private final UserRepository userRepository;


    /**
     * Creates a new user in the system based on the provided UserDto. This method takes care of converting the UserDto to a UserEntity, saving it to the database, and returning a UserResponseDto with the created user's details.
     *
     * @param userDto The data transfer object containing the information needed to create a new user.
     * @return A UserResponseDto containing the details of the created user.
     * @throws RuntimeException If there is an error during the user creation process, such as database issues or validation errors.
     */
    @Override
    public UserResponseDto createUser(UserDto userDto) {
        
        // The try-catch block is used to handle potential exceptions that may occur during the user creation process.
        try {
            // Creating a new UserEntity object and populating it with data from the UserDto.
            UserEntity user = new UserEntity();

            // Setting the properties of the UserEntity based on the data provided in the UserDto.
            user.setUsername(userDto.getUsername());
            user.setEmail(userDto.getEmail());
            user.setPassword(userDto.getPassword());

            // Saving the UserEntity to the database using the userRepository. 
            UserEntity savedUser = userRepository.save(user);

            // Creating a UserResponseDto to return the details of the created user. 
            UserResponseDto response = new UserResponseDto();
            response.setId(savedUser.getId());
            response.setUsername(savedUser.getUsername());
            response.setEmail(savedUser.getEmail());

            // Returning the UserResponseDto containing the details of the created user.
            return response;
            

        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Invalid user data: " + e.getMessage(), e);
        } catch (DataIntegrityViolationException e) {
            throw new RuntimeException("Data integrity violation: " + e.getMessage(), e);
        } catch (Exception e) {
            throw new RuntimeException("Error creating user: " + e.getMessage(), e);
        }
    }

    
    /**
     * Retrieves a user by their ID. This method uses the userRepository to find a UserEntity by its ID and converts it to a UserResponseDto to return the user's details.
     *
     * @param id The ID of the user to retrieve.
     * @return A UserResponseDto containing the details of the retrieved user.
     * @throws RuntimeException If there is an error during the retrieval process, such as if the user is not found or if there are database issues.
     */
    @Override
    public UserResponseDto getUserById(UUID id) {

        // The try-catch block is used to handle potential exceptions 
        try {
            // Using the userRepository to find a UserEntity by its ID.
            UserEntity user = userRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

            // Creating a UserResponseDto to return the details of the retrieved user. 
            UserResponseDto response = new UserResponseDto();
            response.setId(user.getId());
            response.setUsername(user.getUsername());
            response.setEmail(user.getEmail());

            // Returning the UserResponseDto containing the details of the retrieved user.
            return response;

        } catch (Exception e) {
            throw new RuntimeException("Error retrieving user: " + e.getMessage(), e);
        }
    }
    
    /**
     * Updates an existing user's information based on the provided UserDto. This method retrieves the user by ID, 
     * updates the user's details, saves the changes to the database, and returns a UserResponseDto with the updated user's details.
     * 
     * @param id The ID of the user to update.
     * @param userDto The data transfer object containing the updated information for the user.
     * @return A UserResponseDto containing the details of the updated user.
     * @throws RuntimeException If there is an error during the update process, such as if the user is not found, 
     *         if there are validation errors, or if there are database issues.
     */
    @Override
    public UserResponseDto updateUser(UUID id, UserDto userDto) {

        // The try-catch block is used to handle potential exceptions.
        try {

            // Retrieving the user by ID using the userRepository.
            UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

            // Updating the user's details based on the data provided in the UserDto. 
            user.setUsername(userDto.getUsername());
            user.setEmail(userDto.getEmail());
            user.setPassword(userDto.getPassword());

            // Saving the updated UserEntity to the database using the userRepository. 
            UserEntity updatedUser = userRepository.save(user);

            // Creating a UserResponseDto to return the details of the updated user. 
            UserResponseDto response = new UserResponseDto();
            response.setId(updatedUser.getId());
            response.setUsername(updatedUser.getUsername());
            response.setEmail(updatedUser.getEmail());

            // Returning the UserResponseDto containing the details of the updated user.
            return response;
        } catch (Exception e) {
            throw new RuntimeException("Error updating user: " + e.getMessage(), e);
        }
    

    }


    /**
     * Deletes a user by their ID. This method retrieves the user by ID, deletes the user from the database,
     *  and returns a boolean indicating whether the deletion was successful.
     *
     * @param id The ID of the user to delete.
     * @return true if the user was successfully deleted, false if the user was not found.
     * @throws RuntimeException If there is an error during the deletion process, such as if there are database issues.
     */
    @Override
    public boolean deleteUser(UUID id) {

        try {
            // Retrieving the user by ID using the userRepository.
            Optional<UserEntity> user = userRepository.findById(id);
            
            // Checking if the user exists. If the user is not found, return false to indicate that the deletion was unsuccessful.
            if (user.isEmpty()) {
                return false; // user not found
            }

            // Deleting the user from the database using the userRepository.
             userRepository.deleteById(id);

            // Returning true to indicate that the user was successfully deleted.
            return true;
        } catch (Exception e) {
            throw new RuntimeException("Error deleting user: " + e.getMessage(), e);
        }
        
    }


    @Override
    public List<UserResponseDto> getAllUsers() {
        try {
            // Retrieving all users from the database using the userRepository.
            List<UserEntity> users = userRepository.findAll();

            // Converting the list of UserEntity objects to a list of UserResponseDto objects.
            List<UserResponseDto> response = new ArrayList<>();
            for (UserEntity user : users) {
                UserResponseDto userResponse = new UserResponseDto();
                userResponse.setId(user.getId());
                userResponse.setUsername(user.getUsername());
                userResponse.setEmail(user.getEmail());
                response.add(userResponse);
            }

            // Returning the list of UserResponseDto objects containing the details of all users.
            return response;

        } catch (Exception e) {
            throw new RuntimeException("Error retrieving users: " + e.getMessage(), e);
        }
    }

    
}
