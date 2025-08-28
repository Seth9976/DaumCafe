package com.kakao.digitalitem.image.lib;

import android.graphics.Bitmap;

public final class o implements Runnable {
    public final y b;
    public final p c;

    public o(p p0, y y0) {
        super();
        this.c = p0;
        this.b = y0;
    }

    @Override
    public void run() {
        p p0 = this.c;
        y y0 = this.b;
        Bitmap bitmap0 = p0.d.b(y0);
        t t0 = p0.d;
        t0.getClass();
        if(bitmap0 != null) {
            t0.setImageBitmap(bitmap0);
        }
        if(t0.c && (t0.d != null && t0.d.b == p0.b)) {
            int v = y0.getDuration() - ((int)(System.currentTimeMillis() - p0.c));
            if(v <= 10) {
                v = 0;
            }
            t.y.postDelayed(t0.d, ((long)v));
        }
    }
}

