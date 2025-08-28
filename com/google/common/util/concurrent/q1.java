package com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

public final class q1 implements Executor {
    public final Executor b;
    public final M0 c;

    public q1(Executor executor0, M0 m00) {
        super();
        this.b = executor0;
        this.c = m00;
    }

    @Override
    public void execute(Runnable runnable0) {
        try {
            this.b.execute(runnable0);
        }
        catch(RejectedExecutionException rejectedExecutionException0) {
            this.c.setException(rejectedExecutionException0);
        }
    }
}

