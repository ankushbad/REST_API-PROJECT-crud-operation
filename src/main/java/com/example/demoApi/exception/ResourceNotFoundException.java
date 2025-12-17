package com.example.demoApi.exception;

public class ResourceNotFoundException extends RuntimeException{
    public ResourceNotFoundException(String msg){

        super(msg);
    }
}
