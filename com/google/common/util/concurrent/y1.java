package com.google.common.util.concurrent;

public final class y1 implements Runnable {
    public final Runnable b;

    public y1(Runnable runnable0) {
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

