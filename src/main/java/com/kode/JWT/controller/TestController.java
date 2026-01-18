package com.kode.JWT.controller;

import com.kode.JWT.entity.UserEntity;
import com.kode.JWT.repository.UserRepo;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class TestController {

    private final UserRepo userRepo;

    @GetMapping("user/{name}")
    public UserEntity test(@PathVariable String name){
        return userRepo.findByName(name);
    }
}
