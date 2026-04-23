package com.internal.chms.services.impl;

import com.internal.chms.Exceptions.UsernameNotFoundException;
import com.internal.chms.entities.Users;
import com.internal.chms.payloads.AuthRequestDto;
import com.internal.chms.repositories.UsersRepo;
import com.internal.chms.services.AuthService;
import com.internal.chms.utils.JWTUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UsersRepo usersRepo;

    @Autowired
    private JWTUtil jwtUtil;

    @Override
    public String login(AuthRequestDto authRequestDto) {
        Users users = this.usersRepo.findByUsername(authRequestDto.getUsername()).orElseThrow(() -> new UsernameNotFoundException(authRequestDto.getUsername()));

        if(!users.getPassword().equals(authRequestDto.getPassword())){
            throw new RuntimeException("invalid exception");
        }

        return jwtUtil.generateToken(users.getUsername(), users.getRole());
    }
}
