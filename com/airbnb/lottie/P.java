package com.airbnb.lottie;

import java.io.InputStream;
import java.util.concurrent.Callable;

public final class p implements Callable {
    public final InputStream b;
    public final String c;
    public final boolean d;

    public p(InputStream inputStream0, String s, boolean z) {
        super();
        this.b = inputStream0;
        this.c = s;
        this.d = z;
    }

    @Override
    public final Object call() {
        return r.fromJsonInputStreamSync(this.b, this.c, this.d);
    }
}

