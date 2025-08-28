package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap.Config;

public final class s implements q {
    public final t a;
    public int b;
    public Bitmap.Config c;

    public s(t t0) {
        super();
        this.a = t0;
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof s && this.b == ((s)object0).b && W2.t.bothNullOrEqual(this.c, ((s)object0).c);
    }

    @Override
    public int hashCode() {
        int v = this.b * 0x1F;
        return this.c == null ? v : v + this.c.hashCode();
    }

    public void init(int v, Bitmap.Config bitmap$Config0) {
        this.b = v;
        this.c = bitmap$Config0;
    }

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.q
    public void offer() {
        this.a.offer(this);
    }

    @Override
    public String toString() {
        return "[" + this.b + "](" + this.c + ")";
    }
}

