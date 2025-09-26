package com.example.demo.exception;

public enum ErrorCode {
    UNCATEGORIZED_EXCEPTION(999,"uncategorized_exception"),
    USER_EXISTED(1001,"User existed"),
    USERNAME_INVLID(1002,"Username must at least 3 character"),
    USER_NOT_EXISTED(1003,"User not existed"),
    UNAUTHENTICATED(1006,"unauthenticated")
    ;

    ErrorCode(int code,String message) {
        this.code = code;
        this.message = message;

    }

    private int code;
    private String message;

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
