package androidx.compose.animation.core;

import kotlin.jvm.internal.s;

public final class o0 {
    public final long a;

    public o0(long v) {
        super();
        this.a = v;
    }

    public static final o0 box-impl(long v) {
        return new o0(v);
    }

    public static long constructor-impl(int v, int v1) [...] // Inlined contents

    public static long constructor-impl$default(int v, int v1, int v2, s s0) {
        if((v2 & 2) != 0) {
            v1 = q0.Companion.getDelay-Eo1U57Q();
        }
        return (long)(v * v1);
    }

    @Override
    public boolean equals(Object object0) {
        return o0.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(long v, Object object0) {
        return object0 instanceof o0 ? v == ((o0)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(long v, long v1) {
        return v == v1;
    }

    public static final int getOffsetMillis-impl(long v) {
        return Math.abs(((int)v));
    }

    // 去混淆评级： 低(30)
    public static final int getOffsetType-Eo1U57Q(long v) {
        return Long.compare(v, 0L) <= 0 ? q0.Companion.getFastForward-Eo1U57Q() : q0.Companion.getDelay-Eo1U57Q();
    }

    @Override
    public int hashCode() {
        return o0.hashCode-impl(this.a);
    }

    public static int hashCode-impl(long v) {
        return Long.hashCode(v);
    }

    @Override
    public String toString() {
        return o0.toString-impl(this.a);
    }

    public static String toString-impl(long v) {
        return "StartOffset(value=" + v + ')';
    }

    public final long unbox-impl() {
        return this.a;
    }
}

