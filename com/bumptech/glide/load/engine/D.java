package com.bumptech.glide.load.engine;

import D2.m;
import W2.r;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

public final class d extends WeakReference {
    public final m a;
    public final boolean b;
    public X c;

    public d(m m0, Q q0, ReferenceQueue referenceQueue0, boolean z) {
        super(q0, referenceQueue0);
        this.a = (m)r.checkNotNull(m0);
        this.c = !q0.b || !z ? null : ((X)r.checkNotNull(q0.d));
        this.b = q0.b;
    }
}

