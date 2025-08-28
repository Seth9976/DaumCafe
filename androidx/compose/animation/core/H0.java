package androidx.compose.animation.core;

import kotlin.jvm.internal.s;

public final class h0 implements C {
    public static final int $stable;
    public final int a;

    public h0() {
        this(0, 1, null);
    }

    public h0(int v) {
        super();
        this.a = v;
    }

    public h0(int v, int v1, s s0) {
        if((v1 & 1) != 0) {
            v = 0;
        }
        this(v);
    }

    @Override
    public boolean equals(Object object0) {
        return object0 instanceof h0 && ((h0)object0).a == this.a;
    }

    public final int getDelay() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a;
    }

    @Override  // androidx.compose.animation.core.C
    public I0 vectorize(F0 f00) {
        return this.vectorize(f00);
    }

    @Override  // androidx.compose.animation.core.C
    public N0 vectorize(F0 f00) {
        return new X0(this.a);
    }

    @Override  // androidx.compose.animation.core.C
    public O0 vectorize(F0 f00) {
        return this.vectorize(f00);
    }
}

