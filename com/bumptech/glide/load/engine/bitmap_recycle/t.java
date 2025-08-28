package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap.Config;

public final class t extends c {
    public s get(int v, Bitmap.Config bitmap$Config0) {
        q q0 = (q)this.a.poll();
        if(q0 == null) {
            q0 = new s(this);
        }
        ((s)q0).init(v, bitmap$Config0);
        return (s)q0;
    }
}

