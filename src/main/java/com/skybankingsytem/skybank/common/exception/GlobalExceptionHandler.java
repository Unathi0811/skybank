package com.skybankingsytem.skybank.common.exception;


import com.skybankingsytem.skybank.common.errors.ErrorCode;
import com.skybankingsytem.skybank.common.response.ApiErrorResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler extends RuntimeException {


    @ExceptionHandler(BankException.class)
    public ResponseEntity<ApiErrorResponse> handleBankException(BankException e) {
        ApiErrorResponse response = new ApiErrorResponse(ErrorCode.SYSTEM_ERROR, e.message, e.httpStatus.value(), new ArrayList<>());

        return ResponseEntity.status(e.httpStatus.value()).body(response);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiErrorResponse> handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {



        ApiErrorResponse response = new ApiErrorResponse(ErrorCode.SYSTEM_ERROR, "Some of the fields are not valid.", HttpStatus.BAD_REQUEST.value(), Collections.singletonList(e.getAllErrors()));

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiErrorResponse> handleUnexpectedException() {
        log.error(getMessage(), getCause());
        ApiErrorResponse response = new ApiErrorResponse(ErrorCode.SYSTEM_ERROR, "An unexpected error occurred", HttpStatus.INTERNAL_SERVER_ERROR.value(), new ArrayList<>() );

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
}
