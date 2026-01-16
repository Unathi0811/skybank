package com.skybankingsytem.skybank.common.exception;

import org.springframework.http.HttpStatus;

public class BankException extends RuntimeException{
    HttpStatus httpStatus;
    String message;
    public BankException(HttpStatus httpStatus, String message){
        this.message = message;
        this.httpStatus = httpStatus;
    }

    public HttpStatus getStatus() {
        return httpStatus;
    }
}
