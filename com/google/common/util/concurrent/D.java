package com.google.common.util.concurrent;

public final class d {
    public final boolean a;
    public final RuntimeException b;
    public static final d c;
    public static final d d;

    static {
        if(r.e) {
            d.d = null;
            d.c = null;
            return;
        }
        d.d = new d(false, null);
        d.c = new d(true, null);
    }

    public d(boolean z, RuntimeException runtimeException0) {
        super();
        this.a = z;
        this.b = runtimeException0;
    }
}

