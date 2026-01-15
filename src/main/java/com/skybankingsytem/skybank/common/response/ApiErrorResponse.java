package com.skybankingsytem.skybank.common.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
@AllArgsConstructor
@NoArgsConstructor
@Getter
public class ApiErrorResponse {
    private String errorCode;
    private String message;
    private int status;
    private List<Object> errors;
}
