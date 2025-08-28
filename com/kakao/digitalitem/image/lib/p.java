package com.kakao.digitalitem.image.lib;

public final class p implements Runnable {
    public final int b;
    public final long c;
    public final t d;

    public p(t t0, int v, long v1) {
        super();
        this.d = t0;
        this.b = v;
        this.c = v1;
    }

    @Override
    public void run() {
        y y0;
        try {
            if(this.d.b == null) {
                return;
            }
            y0 = this.d.b.getFrame(this.b);
        }
        catch(FrameDecodeException unused_ex) {
            n n0 = new n(this);
            t.y.post(n0);
            y0 = null;
        }
        if(!Thread.interrupted() && y0 != null) {
            o o0 = new o(this, y0);
            t.y.post(o0);
        }
    }
}

