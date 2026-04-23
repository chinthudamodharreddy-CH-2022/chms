package com.internal.chms.services;

import com.internal.chms.payloads.AuthRequestDto;
import com.internal.chms.repositories.UsersRepo;
import org.springframework.beans.factory.annotation.Autowired;

public interface AuthService {

    public String login(AuthRequestDto authRequestDto);


}
