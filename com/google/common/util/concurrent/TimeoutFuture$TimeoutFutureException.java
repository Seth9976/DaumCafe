package com.google.common.util.concurrent;

import java.util.concurrent.TimeoutException;

final class TimeoutFuture.TimeoutFutureException extends TimeoutException {
    private TimeoutFuture.TimeoutFutureException(String s) {
        super(s);
    }

    public TimeoutFuture.TimeoutFutureException(String s, F1 f10) {
        this(s);
    }

    @Override
    public Throwable fillInStackTrace() {
        __monitor_enter(this);
        try {
            this.setStackTrace(new StackTraceElement[0]);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return this;
    }
}

