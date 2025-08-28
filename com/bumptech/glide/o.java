package com.bumptech.glide;

import R2.a;
import W2.k;
import java.util.List;
import kotlin.jvm.internal.z;

public final class o implements k {
    public boolean a;
    public final c b;
    public final List c;
    public final a d;

    public o(c c0, List list0, a a0) {
        super();
        this.b = c0;
        this.c = list0;
        this.d = a0;
    }

    public n get() {
        n n0;
        if(this.a) {
            throw new IllegalStateException("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you\'re using the provided Registry rather calling glide.getRegistry()!");
        }
        androidx.tracing.a.beginSection("Glide registry");
        this.a = true;
        try {
            n0 = z.n(this.b, this.c, this.d);
        }
        catch(Throwable throwable0) {
            this.a = false;
            androidx.tracing.a.endSection();
            throw throwable0;
        }
        this.a = false;
        androidx.tracing.a.endSection();
        return n0;
    }

    @Override  // W2.k
    public Object get() {
        return this.get();
    }
}

