package com.google.common.util.concurrent;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

public final class r1 implements Runnable {
    public final ExecutorService b;
    public final long c;
    public final TimeUnit d;

    public r1(ExecutorService executorService0, long v, TimeUnit timeUnit0) {
        super();
        this.b = executorService0;
        this.c = v;
        this.d = timeUnit0;
    }

    @Override
    public void run() {
        try {
            this.b.shutdown();
            this.b.awaitTermination(this.c, this.d);
        }
        catch(InterruptedException unused_ex) {
        }
    }
}

