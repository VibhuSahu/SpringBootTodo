package com.Narwhals.TODO.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Narwhals.TODO.entity.UserEntity;

/**
 * Repository interface for managing UserEntity persistence.
 * Provides built-in CRUD operations through JpaRepository.
 *
 * Example operations:
 * save()
 * findById()
 * findAll()
 * deleteById()
 * existsById()
 *
 * @author polarbear
 */
@Repository
public interface UserRepository extends JpaRepository<UserEntity, UUID> {

}