package com.internal.chms.Exceptions;

public class UsernameNotFoundException extends RuntimeException{
    String username;
    public UsernameNotFoundException(String username){
        super(String.format("username %s not found", username));
        this.username = username;
    }

}
