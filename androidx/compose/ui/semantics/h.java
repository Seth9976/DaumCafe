package androidx.compose.ui.semantics;

public final class h {
    public static final g Companion;
    public final int a;
    public static final int b;

    static {
        h.Companion = new g(null);
        h.b = 1;
    }

    public h(int v) {
        super();
        this.a = v;
    }

    public static final int access$getAssertive$cp() {
        return h.b;
    }

    public static final int access$getPolite$cp() [...] // Inlined contents

    public static final h box-impl(int v) {
        return new h(v);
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

    @Override
    public int hashCode() {
        return h.hashCode-impl(this.a);
    }

    public static int hashCode-impl(int v) {
        return v;
    }

    @Override
    public String toString() {
        return h.toString-impl(this.a);
    }

    public static String toString-impl(int v) {
        if(h.equals-impl0(v, 0)) {
            return "Polite";
        }
        return h.equals-impl0(v, h.b) ? "Assertive" : "Unknown";
    }

    public final int unbox-impl() {
        return this.a;
    }
}

