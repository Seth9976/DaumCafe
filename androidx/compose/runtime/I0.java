package androidx.compose.runtime;

public final class i0 {
    public static final h0 Companion;
    public final int a;
    public static final int b;
    public static final int c;

    static {
        i0.Companion = new h0(null);
        i0.b = 1;
        i0.c = 2;
    }

    public i0(int v) {
        super();
        this.a = v;
    }

    public static final int access$getGroup$cp() [...] // Inlined contents

    public static final int access$getNode$cp() {
        return i0.b;
    }

    public static final int access$getReusableNode$cp() {
        return i0.c;
    }

    public static final i0 box-impl(int v) {
        return new i0(v);
    }

    @Override
    public boolean equals(Object object0) {
        return i0.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(int v, Object object0) {
        return object0 instanceof i0 ? v == ((i0)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(int v, int v1) {
        return v == v1;
    }

    public final int getValue() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return i0.hashCode-impl(this.a);
    }

    public static int hashCode-impl(int v) {
        return v;
    }

    public static final boolean isNode-impl(int v) {
        return v != i0.Companion.getGroup-ULZAiWs();
    }

    public static final boolean isReusable-impl(int v) {
        return v != i0.Companion.getNode-ULZAiWs();
    }

    @Override
    public String toString() {
        return i0.toString-impl(this.a);
    }

    public static String toString-impl(int v) {
        return "GroupKind(value=" + v + ')';
    }

    public final int unbox-impl() {
        return this.a;
    }
}

