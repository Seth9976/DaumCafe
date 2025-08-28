package kotlin;

import U7.q;
import kotlin.coroutines.m;

public final class d implements kotlin.coroutines.d {
    public final m b;
    public final e c;
    public final q d;
    public final kotlin.coroutines.d e;

    public d(m m0, e e0, q q0, kotlin.coroutines.d d0) {
        this.b = m0;
        this.c = e0;
        this.d = q0;
        this.e = d0;
        super();
    }

    @Override  // kotlin.coroutines.d
    public m getContext() {
        return this.b;
    }

    @Override  // kotlin.coroutines.d
    public void resumeWith(Object object0) {
        e.access$setFunction$p(this.c, this.d);
        e.access$setCont$p(this.c, this.e);
        e.access$setResult$p(this.c, object0);
    }
}

