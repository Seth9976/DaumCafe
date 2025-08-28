package com.google.common.util.concurrent;

public class UncheckedExecutionException extends RuntimeException {
    private static final long serialVersionUID;

    public UncheckedExecutionException() {
    }

    public UncheckedExecutionException(String s) {
        super(s);
    }

    public UncheckedExecutionException(String s, Throwable throwable0) {
        super(s, throwable0);
    }

    public UncheckedExecutionException(Throwable throwable0) {
        super(throwable0);
    }
}

