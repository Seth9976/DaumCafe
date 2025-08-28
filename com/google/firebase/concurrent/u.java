package com.google.firebase.concurrent;

public final class u implements Runnable {
    public final Runnable b;

    public u(Runnable runnable0) {
        super();
        this.b = runnable0;
    }

    @Override
    public void run() {
        this.b.run();
    }

    @Override
    public String toString() {
        return this.b.toString();
    }
}

