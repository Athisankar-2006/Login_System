package com.example.Login.system.Service;


import com.example.Login.system.DTO.RegisterRequest;
import com.example.Login.system.Entity.User;
import com.example.Login.system.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {


    private final PasswordEncoder encoder;
    private final UserRepo repo;

//    @Autowired
//    UserRepo repo;
    

    public  UserService(UserRepo repo, PasswordEncoder encoder){
        this.repo=repo;
        this.encoder=encoder;
    }


    public String registerRequest(RegisterRequest request) {

        User user=new User();

        user.setUsername(request.getUsername());
        user.setPassword(encoder.encode(request.getPassword()));
       repo.save(user);

       return "Registered successfully";
    }
}
