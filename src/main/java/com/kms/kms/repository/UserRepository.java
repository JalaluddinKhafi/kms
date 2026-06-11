package com.kms.kms.repository;

import com.kms.kms.entity.Users;
import jakarta.persistence.Id;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface UserRepository extends JpaRepository<Users, Id> {

    Optional<Users> findByFullName(String name);
}
