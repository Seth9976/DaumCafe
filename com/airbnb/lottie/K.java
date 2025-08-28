package com.airbnb.lottie;

import android.content.Context;
import java.util.concurrent.Callable;
import java.util.zip.ZipInputStream;

public final class k implements Callable {
    public final int b;
    public final Context c;
    public final ZipInputStream d;
    public final String e;

    public k(Context context0, ZipInputStream zipInputStream0, String s, int v) {
        this.b = v;
        this.c = context0;
        this.d = zipInputStream0;
        this.e = s;
        super();
    }

    @Override
    public final Object call() {
        return r.fromZipStreamSync(this.c, this.d, this.e);
    }
}

