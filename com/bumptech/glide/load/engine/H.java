package com.bumptech.glide.load.engine;

import D2.a;
import D2.r;
import F2.b;
import java.io.File;

public final class h implements b {
    public final a a;
    public final Object b;
    public final r c;

    public h(a a0, Object object0, r r0) {
        super();
        this.a = a0;
        this.b = object0;
        this.c = r0;
    }

    @Override  // F2.b
    public boolean write(File file0) {
        return this.a.encode(this.b, file0, this.c);
    }
}

