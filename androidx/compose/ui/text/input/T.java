package androidx.compose.ui.text.input;

public final class t {
    public static final s Companion;
    public final int a;
    public static final int b;
    public static final int c;
    public static final int d;
    public static final int e;
    public static final int f;
    public static final int g;
    public static final int h;
    public static final int i;

    static {
        t.Companion = new s(null);
        t.b = -1;
        t.c = 1;
        t.d = 2;
        t.e = 3;
        t.f = 4;
        t.g = 5;
        t.h = 6;
        t.i = 7;
    }

    public t(int v) {
        super();
        this.a = v;
    }

    public static final int access$getDefault$cp() {
        return t.c;
    }

    public static final int access$getDone$cp() {
        return t.i;
    }

    public static final int access$getGo$cp() {
        return t.d;
    }

    public static final int access$getNext$cp() {
        return t.h;
    }

    public static final int access$getNone$cp() [...] // Inlined contents

    public static final int access$getPrevious$cp() {
        return t.g;
    }

    public static final int access$getSearch$cp() {
        return t.e;
    }

    public static final int access$getSend$cp() {
        return t.f;
    }

    public static final int access$getUnspecified$cp() {
        return t.b;
    }

    public static final t box-impl(int v) {
        return new t(v);
    }

    @Override
    public boolean equals(Object object0) {
        return t.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(int v, Object object0) {
        return object0 instanceof t ? v == ((t)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(int v, int v1) {
        return v == v1;
    }

    @Override
    public int hashCode() {
        return t.hashCode-impl(this.a);
    }

    public static int hashCode-impl(int v) {
        return v;
    }

    @Override
    public String toString() {
        return t.toString-impl(this.a);
    }

    public static String toString-impl(int v) {
        if(t.equals-impl0(v, t.b)) {
            return "Unspecified";
        }
        if(t.equals-impl0(v, 0)) {
            return "None";
        }
        if(t.equals-impl0(v, t.c)) {
            return "Default";
        }
        if(t.equals-impl0(v, t.d)) {
            return "Go";
        }
        if(t.equals-impl0(v, t.e)) {
            return "Search";
        }
        if(t.equals-impl0(v, t.f)) {
            return "Send";
        }
        if(t.equals-impl0(v, t.g)) {
            return "Previous";
        }
        if(t.equals-impl0(v, t.h)) {
            return "Next";
        }
        return t.equals-impl0(v, t.i) ? "Done" : "Invalid";
    }

    public final int unbox-impl() {
        return this.a;
    }
}

