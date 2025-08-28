package com.google.firebase.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;

public final class p implements o {
    public volatile boolean b;
    public final Executor c;
    public final LinkedBlockingQueue d;

    public p(Executor executor0) {
        super();
        this.d = new LinkedBlockingQueue();
        this.b = false;
        this.c = executor0;
    }

    public final void a() {
        if(this.b) {
            return;
        }
        for(Runnable runnable0 = (Runnable)this.d.poll(); runnable0 != null; runnable0 = this.b ? null : ((Runnable)this.d.poll())) {
            this.c.execute(runnable0);
        }
    }

    @Override
    public void execute(Runnable runnable0) {
        this.d.offer(runnable0);
        this.a();
    }

    @Override  // com.google.firebase.concurrent.o
    public boolean isPaused() {
        return this.b;
    }

    @Override  // com.google.firebase.concurrent.o
    public void pause() {
        this.b = true;
    }

    @Override  // com.google.firebase.concurrent.o
    public void resume() {
        this.b = false;
        this.a();
    }
}

