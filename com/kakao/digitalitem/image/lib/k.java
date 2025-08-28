package com.kakao.digitalitem.image.lib;

public final class k implements Runnable {
    public final int b;
    public final long c;
    public final l d;

    public k(l l0, int v, long v1) {
        super();
        this.d = l0;
        this.b = v;
        this.c = v1;
    }

    @Override
    public void run() {
        y y0;
        try {
            if(this.d.c == null) {
                return;
            }
            y0 = this.d.c.getFrame(this.b);
        }
        catch(FrameDecodeException unused_ex) {
            i i0 = new i(this);
            l.B.post(i0);
            y0 = null;
        }
        if(!Thread.interrupted() && y0 != null) {
            j j0 = new j(this, y0);
            l.B.post(j0);
        }
    }
}

