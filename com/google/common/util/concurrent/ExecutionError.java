package com.google.common.util.concurrent;

public class ExecutionError extends Error {
    private static final long serialVersionUID;

    public ExecutionError() {
        super();
    }

    public ExecutionError(Error error0) {
        super(error0);
    }

    public ExecutionError(String s) {
        super(s);
    }

    public ExecutionError(String s, Error error0) {
        super(s, error0);
    }
}

