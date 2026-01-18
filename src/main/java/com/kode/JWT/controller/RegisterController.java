package com.kode.JWT.controller;

import com.kode.JWT.entity.UserEntity;
import com.kode.JWT.repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class RegisterController {

    private final UserRepo userRepo;

    @PostMapping("register")
    public UserEntity register(@RequestBody UserEntity user){
        user.setPassword(new BCryptPasswordEncoder(12).encode(user.getPassword()));
        return  userRepo.save(user);

    }
}
