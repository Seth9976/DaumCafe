package androidx.compose.runtime;

import java.util.List;

public final class x0 {
    public static final int $stable = 8;
    public final v0 a;
    public final Object b;
    public final N c;
    public final x1 d;
    public final d e;
    public List f;
    public final S0 g;

    public x0(v0 v00, Object object0, N n0, x1 x10, d d0, List list0, S0 s00) {
        super();
        this.a = v00;
        this.b = object0;
        this.c = n0;
        this.d = x10;
        this.e = d0;
        this.f = list0;
        this.g = s00;
    }

    public final d getAnchor$runtime_release() {
        return this.e;
    }

    public final N getComposition$runtime_release() {
        return this.c;
    }

    public final v0 getContent$runtime_release() {
        return this.a;
    }

    public final List getInvalidations$runtime_release() {
        return this.f;
    }

    public final S0 getLocals$runtime_release() {
        return this.g;
    }

    public final Object getParameter$runtime_release() {
        return this.b;
    }

    public final x1 getSlotTable$runtime_release() {
        return this.d;
    }

    public final void setInvalidations$runtime_release(List list0) {
        this.f = list0;
    }
}

