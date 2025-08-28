package com.google.android.gms.common.api;

import android.os.Looper;
import t4.a;
import t4.w;
import u4.s;

public final class l {
    public w a;
    public Looper b;

    public l() {
        super();
    }

    public m build() {
        if(this.a == null) {
            this.a = new a();
        }
        if(this.b == null) {
            this.b = Looper.getMainLooper();
        }
        return new m(this.a, this.b);
    }

    public l setLooper(Looper looper0) {
        s.checkNotNull(looper0, "Looper must not be null.");
        this.b = looper0;
        return this;
    }

    public l setMapper(w w0) {
        s.checkNotNull(w0, "StatusExceptionMapper must not be null.");
        this.a = w0;
        return this;
    }
}

