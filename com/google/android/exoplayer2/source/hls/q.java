package com.google.android.exoplayer2.source.hls;

public final class q implements Runnable {
    public final int b;
    public final u c;

    public q(u u0, int v) {
        this.b = v;
        this.c = u0;
        super();
    }

    @Override
    public final void run() {
        if(this.b != 0) {
            this.c.A = true;
            this.c.h();
            return;
        }
        this.c.h();
    }
}

