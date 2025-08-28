package com.google.firebase.crashlytics.internal.common;

import I5.g;

public final class y implements Runnable {
    public final long b;
    public final Throwable c;
    public final Thread d;
    public final B e;

    public y(B b0, long v, Throwable throwable0, Thread thread0) {
        super();
        this.e = b0;
        this.b = v;
        this.c = throwable0;
        this.d = thread0;
    }

    @Override
    public void run() {
        B b0 = this.e;
        if(b0.n == null || !b0.n.e.get()) {
            long v = this.b / 1000L;
            String s = b0.f();
            if(s == null) {
                g.getLogger().w("Tried to write a non-fatal exception while no session was open.");
                return;
            }
            b0.m.persistNonFatalEvent(this.c, this.d, s, v);
        }
    }
}

