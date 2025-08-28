package com.kakao.digitalitem.image.lib;

import android.graphics.Bitmap;

public final class j implements Runnable {
    public final y b;
    public final k c;

    public j(k k0, y y0) {
        super();
        this.c = k0;
        this.b = y0;
    }

    @Override
    public void run() {
        k k0 = this.c;
        y y0 = this.b;
        Bitmap bitmap0 = k0.d.b(y0);
        l l0 = k0.d;
        l0.getClass();
        if(bitmap0 != null) {
            l0.setImageBitmap(bitmap0);
        }
        if(l0.d && (l0.e != null && l0.e.b == k0.b)) {
            int v = y0.getDuration() - ((int)(System.currentTimeMillis() - k0.c));
            if(v <= 10) {
                v = 0;
            }
            l.B.postDelayed(l0.e, ((long)v));
        }
    }
}

