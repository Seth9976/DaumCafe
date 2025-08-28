package com.google.firebase.concurrent;

public final class b implements Runnable {
    public final int b;
    public final Runnable c;
    public final g d;

    public b(Runnable runnable0, g g0, int v) {
        this.b = v;
        this.c = runnable0;
        this.d = g0;
        super();
    }

    @Override
    public final void run() {
        g g0;
        switch(this.b) {
            case 0: {
                try {
                    this.c.run();
                    return;
                }
                catch(Exception exception1) {
                    ((f)this.d).setException(exception1);
                    throw exception1;
                }
            }
            case 1: {
                try {
                    this.c.run();
                }
                catch(Exception exception2) {
                    ((f)this.d).setException(exception2);
                }
                return;
            }
            default: {
                try {
                    g0 = this.d;
                    this.c.run();
                    ((f)g0).set(null);
                }
                catch(Exception exception0) {
                    ((f)g0).setException(exception0);
                }
            }
        }
    }
}

