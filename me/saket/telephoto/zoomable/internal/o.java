package me.saket.telephoto.zoomable.internal;

import g0.J;
import kotlin.jvm.internal.s;

public final class o extends p {
    public static final int $stable;
    public final long a;

    public o(long v, s s0) {
        super(null);
        this.a = v;
    }

    public final long component1-9UxMQ8M() {
        return this.a;
    }

    public final o copy-TH1AsA0(long v) {
        return new o(v, null);
    }

    public static o copy-TH1AsA0$default(o o0, long v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = o0.a;
        }
        return o0.copy-TH1AsA0(v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof o ? J.equals-impl0(this.a, ((o)object0).a) : false;
    }

    public final long getVelocity-9UxMQ8M() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return J.hashCode-impl(this.a);
    }

    @Override
    public String toString() {
        return "TransformStopped(velocity=" + J.toString-impl(this.a) + ")";
    }
}

