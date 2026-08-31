package com.example.CuraNode.service;

import com.example.CuraNode.repository.UserRepository;
import com.example.CuraNode.entity.Users;
import com.example.CuraNode.config.SecurityConfig;
import com.example.CuraNode.security.JwtUtil;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.Optional;


@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    public String registerUser(Users user)
    {
        Users newUser = new Users();
        newUser.setName(user.getName());
        newUser.setEmail(user.getEmail());
        newUser.setPassword(passwordEncoder.encode(user.getPassword()));
        newUser.setRole(user.getRole());
        userRepository.save(newUser);
        return "User Added Successfully";
    }

    public String loginUser(String email , String password)
    {
        Optional<Users> userOptional = userRepository.findByEmail(email);

        if(userOptional.isPresent()) {
            Users user = userOptional.get();
           // cryptographic check : macthing user's raw pasword and hashed password of database
            if(passwordEncoder.matches(password,user.getPassword()))
            {
                //if the password is correct then the JwtUtill will generate a new token
                return jwtUtil.generateToken(email);
            } else{
                return "Error : Invalid Password !";
            }
        }
        return "Error: User not found with this email!";
    }


}
