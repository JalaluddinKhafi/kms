package com.kms.kms.repository;

import com.kms.kms.entity.User;
import jakarta.persistence.Id;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface UserRepository extends JpaRepository<User, Id> {

    Optional<User> findByFullName(String name);
    Optional<User> findByUsername(String username);
    boolean existsByEmail(String email);
    List<User> findByActiveTrue();
}
