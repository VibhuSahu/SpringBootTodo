package com.Narwhals.TODO.entity;

import java.util.UUID;

import org.hibernate.annotations.UuidGenerator;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;




/**
* Entity class representing a User in the TODO application. This class is mapped to the "users" table in the database and contains fields for user
* information such as username, email, and password. The user_id field is the primary key and is auto-generated. This class uses Lombok annotations 
* to generate getters and setters for its fields.
* 
* Please see the {@link com.Narwhals.TODO.entity.UserEntity} class for true identity
* @author polarbear
*/
@Entity
@Getter
@Setter
@Table(name = "users")
public class UserEntity {

    @Id
    @GeneratedValue
    @UuidGenerator
    @Column(name = "user_id", updatable = false, nullable = false)
    private UUID id;

    private String username;
    private String email;
    private String password;

}
