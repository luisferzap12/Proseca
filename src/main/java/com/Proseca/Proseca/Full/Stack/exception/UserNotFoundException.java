package com.Proseca.Proseca.Full.Stack.exception;

public class UserNotFoundException extends RuntimeException{
    public UserNotFoundException(Long id){
        super("No se encontro el usuario " + id);
    }
}
