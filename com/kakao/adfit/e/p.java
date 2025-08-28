package com.kakao.adfit.e;

public final class p implements Runnable {
    public final int b;
    public final h c;

    public p(h h0, int v) {
        this.b = v;
        this.c = h0;
        super();
    }

    @Override
    public final void run() {
        if(this.b != 0) {
            h.c(this.c);
            return;
        }
        h.b(this.c);
    }
}

