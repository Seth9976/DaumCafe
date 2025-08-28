package com.google.firebase.concurrent;

import Bd.e;
import G5.v;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;

public class k implements Executor {
    public final Executor b;
    public final Semaphore c;
    public final LinkedBlockingQueue d;

    public k(Executor executor0, int v) {
        super();
        this.d = new LinkedBlockingQueue();
        v.checkArgument(v > 0, "concurrency must be positive.");
        this.b = executor0;
        this.c = new Semaphore(v, true);
    }

    public final void a() {
        while(true) {
            Semaphore semaphore0 = this.c;
            if(!semaphore0.tryAcquire()) {
                break;
            }
            Runnable runnable0 = (Runnable)this.d.poll();
            if(runnable0 == null) {
                semaphore0.release();
                break;
            }
            e e0 = new e(23, this, runnable0);
            this.b.execute(e0);
        }
    }

    @Override
    public void execute(Runnable runnable0) {
        this.d.offer(runnable0);
        this.a();
    }
}

