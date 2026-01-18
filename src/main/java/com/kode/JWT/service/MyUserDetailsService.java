package com.kode.JWT.service;

import com.kode.JWT.entity.UserEntity;
import com.kode.JWT.repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MyUserDetailsService implements UserDetailsService {

    private final UserRepo userRepo;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        UserEntity user = userRepo.findByName(username);
        if(user == null){
            throw new UsernameNotFoundException("username "+username+" not found");
        }
        return new UserDetailsImpl(user);
    }
}
