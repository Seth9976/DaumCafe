package com.kakao.digitalitem.image.lib;

public final class h implements Runnable {
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final l g;

    public h(l l0, int v, int v1, int v2, int v3, int v4) {
        super();
        this.g = l0;
        this.c = v1;
        this.d = v2;
        this.e = v3;
        this.f = v4;
        this.b = v;
    }

    @Override
    public void run() {
        this.g.e(this.c, this.d, this.e, this.f);
    }
}

