package com.kakao.digitalitem.image.lib;

public final class m implements Runnable {
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final t g;

    public m(t t0, int v, int v1, int v2, int v3, int v4) {
        super();
        this.g = t0;
        this.c = v1;
        this.d = v2;
        this.e = v3;
        this.f = v4;
        this.b = v;
    }

    @Override
    public void run() {
        this.g.d(this.c, this.d, this.e, this.f);
    }
}

