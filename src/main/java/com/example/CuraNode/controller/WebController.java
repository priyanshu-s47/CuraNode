package com.example.CuraNode.controller;

import com.example.CuraNode.entity.Users;
import com.example.CuraNode.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WebController {

    @Autowired
    private UserService userService;

    @GetMapping("/auth")
    public String showAuthPage() {
        return "auth";
    }

    //HTML Form Registration Controller
    @PostMapping("/web-register")
    @ResponseBody // printing the repsonce directly on the browser for testing
    public String handleWebRegistration(@RequestParam String name,
                                        @RequestParam String email,
                                        @RequestParam String password,
                                        @RequestParam String role)
    {
        // creating a new object to pack the data coming from the Form
        Users newUser = new Users();
        newUser.setName(name);
        newUser.setEmail(email);
        newUser.setPassword(password);
        newUser.setRole(role);

        // saving the data by our old method from Service class
        return userService.registerUser(newUser);
    }

    // HTML Form Login Controller
    @PostMapping("/web-login")
    @ResponseBody
    public String handleWebLogin(@RequestParam String email,
                                 @RequestParam String password)
    {

        // using old service method which verify login and generates the token
        return userService.loginUser(email,password);
    }



}
