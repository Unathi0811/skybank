package com.skybankingsytem.skybank.common.errors;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public final class ErrorCode {

    public static final String AUTH_INVALID_CREDENTIALS = "AUTH_001";
    public static final String AUTH_TOKEN_EXPIRED = "AUTH_002";
    public static final String AUTH_ACCESS_DENIED = "AUTH_003";

    public static final String ACCOUNT_NOT_FOUND = "ACC_001";
    public static final String INSUFFICIENT_FUNDS = "ACC_002";

    public static final String VALIDATION_ERROR = "VAL_001";

    public static final String SYSTEM_ERROR = "SYS_001";
}
