package com.google.android.gms.common.api;

import android.os.Looper;
import t4.w;

public final class m {
    public static final m DEFAULT_SETTINGS;
    public final w zaa;
    public final Looper zab;

    static {
        m.DEFAULT_SETTINGS = new l().build();
    }

    public m(w w0, Looper looper0) {
        super();
        this.zaa = w0;
        this.zab = looper0;
    }
}

