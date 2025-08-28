package com.google.common.util.concurrent;

public final class h implements Runnable {
    public final r b;
    public final l1 c;

    public h(r r0, l1 l10) {
        super();
        this.b = r0;
        this.c = l10;
    }

    @Override
    public void run() {
        if(this.b.b != this) {
            return;
        }
        Object object0 = r.g(this.c);
        if(r.g.j(this.b, this, object0)) {
            r.d(this.b);
        }
    }
}

