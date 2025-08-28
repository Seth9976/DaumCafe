package com.kakao.digitalitem.image.lib;

public final class d implements Runnable {
    public final g b;
    public final b c;
    public final A d;
    public final int e;
    public final b f;
    public final a g;
    public final boolean h;

    public d(g g0, b b0, A a0, int v, b b1, a a1, boolean z) {
        super();
        this.b = g0;
        this.c = b0;
        this.d = a0;
        this.e = v;
        this.f = b1;
        this.g = a1;
        this.h = z;
    }

    @Override
    public final void run() {
        g g0 = this.b;
        g0.getClass();
        Object object0 = this.c.getAsyncTaskTagObject();
        if(object0 instanceof String) {
            int v = this.e;
            B b0 = g0.d;
            if(this.d.getFilePath().equals(object0)) {
                g.a(this.f, this.g, this.h);
                if(b0 != null) {
                    b0.remove(v);
                }
            }
            else if(b0 != null) {
                b0.remove(v);
            }
        }
    }
}

