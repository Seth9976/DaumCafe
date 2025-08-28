package com.google.firebase.concurrent;

public final class d implements Runnable {
    public final int b;
    public final e c;
    public final Runnable d;
    public final g e;

    public d(e e0, Runnable runnable0, g g0, int v) {
        this.b = v;
        this.c = e0;
        this.d = runnable0;
        this.e = g0;
        super();
    }

    @Override
    public final void run() {
        switch(this.b) {
            case 0: {
                this.c.getClass();
                b b1 = new b(this.d, this.e, 0);
                this.c.b.execute(b1);
                return;
            }
            case 1: {
                this.c.getClass();
                b b2 = new b(this.d, this.e, 2);
                this.c.b.execute(b2);
                return;
            }
            default: {
                this.c.getClass();
                b b0 = new b(this.d, this.e, 1);
                this.c.b.execute(b0);
            }
        }
    }
}

