package com.msbackendappbook.customerservice.exception;

public class EmailAllreadyExistException extends RuntimeException{
    public EmailAllreadyExistException(String message){
        super(message);
    }
}
