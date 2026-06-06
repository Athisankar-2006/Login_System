package com.example.Login.system.Controller;


import com.example.Login.system.DTO.RegisterRequest;
import com.example.Login.system.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final UserService service;

    @Autowired
    UserService userService;

    public AuthController(UserService service){
     this.service=service;
    }

    @PostMapping("/register")
    public String registerUser(@RequestBody RegisterRequest request){
        return userService.registerRequest(request);
    }
}
