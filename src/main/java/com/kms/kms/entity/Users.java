package com.kms.kms.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "users")
public class Users {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String fullName;
    @Column(unique = true,nullable = false,length = 50)
    private String username;
    @Column(nullable = false)
    private String password;
    @Column(unique = true)
    private String email;

    private String phone;

    @ManyToOne
    @JoinColumn(name = "role_id",nullable = false)
    private Role role;

    private Boolean active=true;
    private LocalDateTime lastLogin;

    @PrePersist
    protected void onCreated(){
        createdAt=LocalDateTime.now();
        updateAt=LocalDateTime.now();

    }

    private LocalDateTime createdAt;
    private LocalDateTime updateAt;

}
