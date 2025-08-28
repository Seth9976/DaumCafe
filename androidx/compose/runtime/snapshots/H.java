package androidx.compose.runtime.snapshots;

import kotlin.jvm.internal.s;

public final class h {
    public static final g Companion;
    public final int a;

    static {
        h.Companion = new g(null);
    }

    public h(int v) {
        super();
        this.a = v;
    }

    public static final h box-impl(int v) {
        return new h(v);
    }

    public static int constructor-impl(int v) [...] // Inlined contents

    public static int constructor-impl$default(int v, int v1, s s0) {
        return (v1 & 1) == 0 ? v : 0;
    }

    @Override
    public boolean equals(Object object0) {
        return h.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(int v, Object object0) {
        return object0 instanceof h ? v == ((h)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(int v, int v1) {
        return v == v1;
    }

    public final int getMask() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return h.hashCode-impl(this.a);
    }

    public static int hashCode-impl(int v) {
        return v;
    }

    public static final boolean isReadIn-h_f27i8(int v, int v1) {
        return (v & v1) != 0;
    }

    @Override
    public String toString() {
        return h.toString-impl(this.a);
    }

    public static String toString-impl(int v) {
        return "ReaderKind(mask=" + v + ')';
    }

    public final int unbox-impl() {
        return this.a;
    }

    public static final int withReadIn-3QSx2Dw(int v, int v1) {
        return v | v1;
    }
}

