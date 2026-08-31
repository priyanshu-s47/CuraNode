package com.example.CuraNode.controller;

import com.example.CuraNode.entity.Users;
import com.example.CuraNode.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.stereotype.Controller;


@Controller
public class UserController {
    @Autowired
    private UserService service;

    public UserController(UserService service)
    {
        this.service = service;
    }

    @MutationMapping
    public String registerUser(@Argument String name,
                               @Argument String email,
                               @Argument String password,
                               @Argument String role)
    {
        Users newUser = new Users();
        newUser.setName(name);
        newUser.setEmail(email);
        newUser.setPassword(password);
        newUser.setRole(role);

        return service.registerUser(newUser);
    }

    @MutationMapping
    public String loginUser(@Argument String email , @Argument String password){
        return service.loginUser(email,password);
    }

}
