package androidx.compose.ui.input.pointer;

public final class p {
    public static final o Companion;
    public final int a;
    public static final int b;
    public static final int c;
    public static final int d;
    public static final int e;
    public static final int f;
    public static final int g;

    static {
        p.Companion = new o(null);
        p.b = 1;
        p.c = 2;
        p.d = 3;
        p.e = 4;
        p.f = 5;
        p.g = 6;
    }

    public p(int v) {
        super();
        this.a = v;
    }

    public static final int access$getEnter$cp() {
        return p.e;
    }

    public static final int access$getExit$cp() {
        return p.f;
    }

    public static final int access$getMove$cp() {
        return p.d;
    }

    public static final int access$getPress$cp() {
        return p.b;
    }

    public static final int access$getRelease$cp() {
        return p.c;
    }

    public static final int access$getScroll$cp() {
        return p.g;
    }

    public static final int access$getUnknown$cp() [...] // Inlined contents

    public static final p box-impl(int v) {
        return new p(v);
    }

    @Override
    public boolean equals(Object object0) {
        return p.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(int v, Object object0) {
        return object0 instanceof p ? v == ((p)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(int v, int v1) {
        return v == v1;
    }

    @Override
    public int hashCode() {
        return p.hashCode-impl(this.a);
    }

    public static int hashCode-impl(int v) {
        return v;
    }

    @Override
    public String toString() {
        return p.toString-impl(this.a);
    }

    public static String toString-impl(int v) {
        if(p.equals-impl0(v, p.b)) {
            return "Press";
        }
        if(p.equals-impl0(v, p.c)) {
            return "Release";
        }
        if(p.equals-impl0(v, p.d)) {
            return "Move";
        }
        if(p.equals-impl0(v, p.e)) {
            return "Enter";
        }
        if(p.equals-impl0(v, p.f)) {
            return "Exit";
        }
        return p.equals-impl0(v, p.g) ? "Scroll" : "Unknown";
    }

    public final int unbox-impl() {
        return this.a;
    }
}

