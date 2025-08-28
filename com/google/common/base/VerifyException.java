package com.google.common.base;

public class VerifyException extends RuntimeException {
    public VerifyException() {
    }

    public VerifyException(String s) {
        super(s);
    }

    public VerifyException(String s, Throwable throwable0) {
        super(s, throwable0);
    }

    public VerifyException(Throwable throwable0) {
        super(throwable0);
    }
}

