package com.kakao.digitalitem.image.lib;

import androidx.collection.K;
import java.io.File;

public final class f implements Runnable {
    public final K b;
    public final File c;
    public final c d;
    public final A e;
    public final AnimatedItemImage.Type f;
    public final int g;
    public final boolean h;
    public final int i;
    public final int j;

    public f(A a0, K k0, File file0, AnimatedItemImage.Type animatedItemImage$Type0, int v, boolean z, int v1, int v2, c c0) {
        super();
        this.e = a0;
        this.b = k0;
        this.c = file0;
        this.f = animatedItemImage$Type0;
        this.g = v;
        this.h = z;
        this.d = c0;
        this.i = v1;
        this.j = v2;
    }

    @Override
    public void run() {
        K k0 = this.b;
        A a0 = this.e;
        a a1 = (a)k0.get(a0);
        if(a1 == null) {
            try {
                a1 = ImageDecode.decodeImageFromPath(this.c.getAbsolutePath(), this.f, this.h, this.i, this.j);
            }
            catch(FrameDecodeException unused_ex) {
                return;
            }
            if(Thread.currentThread().isInterrupted()) {
                return;
            }
            if(a1 != null) {
                a1.setDensity(this.g);
                k0.put(a0, a1);
            }
        }
        this.d.onDecoded(a1);
    }
}

