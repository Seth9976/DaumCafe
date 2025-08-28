package com.google.common.util.concurrent;

class AbstractFuture.Failure.1 extends Throwable {
    public AbstractFuture.Failure.1(String s) {
        super(s);
    }

    @Override
    public Throwable fillInStackTrace() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this;
    }
}

