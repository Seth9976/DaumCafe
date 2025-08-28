package com.google.common.util.concurrent;

public class UncheckedTimeoutException extends RuntimeException {
    private static final long serialVersionUID;

    public UncheckedTimeoutException() {
    }

    public UncheckedTimeoutException(String s) {
        super(s);
    }

    public UncheckedTimeoutException(String s, Throwable throwable0) {
        super(s, throwable0);
    }

    public UncheckedTimeoutException(Throwable throwable0) {
        super(throwable0);
    }
}

