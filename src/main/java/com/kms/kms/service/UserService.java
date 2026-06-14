package com.kms.kms.service;

import com.kms.kms.entity.Role;
import com.kms.kms.entity.User;
import com.kms.kms.repository.RoleRepository;
import com.kms.kms.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    //Add or save new user
    public User registerUser(User user, String roleName){

        // st 1: check username exist or not
        if(userRepository.findByUsername(user.getUsername()).isPresent()){
            throw new RuntimeException("Username Already Exist: "+user.getUsername());
        }

        // st 2: find the role by name
        Role role=roleRepository.findByName(roleName).orElseThrow(() -> new RuntimeException("Role Not Found: "+roleName));
        // st 3: set the role
        user.setRole(role);
        // st 4: set the default value
        user.setActive(true);
        // st 5: save to database
        return userRepository.save(user);

    }

    //find user by username
    public User findByUsername(String username){
        return userRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("User Not Found!: "+username));
    }

    // update user last login time

    public void updateLastLogin(String username){
        User user=findByUsername(username);
        user.setLastLogin(LocalDateTime.now());
        userRepository.save(user);
    }


    // get all users
    public List<User> findAllUsers(){
        return userRepository.findAll();
    }
}
