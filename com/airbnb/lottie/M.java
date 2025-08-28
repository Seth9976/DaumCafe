package com.airbnb.lottie;

import java.util.zip.ZipInputStream;
import w2.j;

public final class m implements Runnable {
    public final int b;
    public final ZipInputStream c;

    public m(ZipInputStream zipInputStream0, int v) {
        this.b = v;
        this.c = zipInputStream0;
        super();
    }

    @Override
    public final void run() {
        if(this.b != 0) {
            j.closeQuietly(this.c);
            return;
        }
        j.closeQuietly(this.c);
    }
}

