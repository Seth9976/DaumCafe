package com.google.firebase.concurrent;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public final class t extends e implements s {
    public final q d;

    public t(q q0, ScheduledExecutorService scheduledExecutorService0) {
        super(q0, scheduledExecutorService0);
        this.d = q0;
    }

    @Override  // com.google.firebase.concurrent.s
    public boolean isPaused() {
        return this.d.isPaused();
    }

    @Override  // com.google.firebase.concurrent.s
    public void pause() {
        this.d.pause();
    }

    @Override  // com.google.firebase.concurrent.s
    public void resume() {
        this.d.resume();
    }

    @Override  // com.google.firebase.concurrent.e
    public ScheduledFuture scheduleAtFixedRate(Runnable runnable0, long v, long v1, TimeUnit timeUnit0) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.firebase.concurrent.e
    public ScheduledFuture scheduleWithFixedDelay(Runnable runnable0, long v, long v1, TimeUnit timeUnit0) {
        throw new UnsupportedOperationException();
    }
}

