package androidx.compose.ui.text.style;

public final class j {
    public static final i Companion;
    public final int a;
    public static final int b;
    public static final int c;
    public static final int d;
    public static final int e;

    static {
        j.Companion = new i(null);
        j.b = 1;
        j.c = 2;
        j.d = 3;
        j.e = 0;
    }

    public j(int v) {
        super();
        this.a = v;
    }

    public static final int access$getBalanced$cp() {
        return j.d;
    }

    public static final int access$getHighQuality$cp() {
        return j.c;
    }

    public static final int access$getSimple$cp() {
        return j.b;
    }

    public static final int access$getUnspecified$cp() {
        return j.e;
    }

    public static final j box-impl(int v) {
        return new j(v);
    }

    public static int constructor-impl(int v) [...] // Inlined contents

    @Override
    public boolean equals(Object object0) {
        return j.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(int v, Object object0) {
        return object0 instanceof j ? v == ((j)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(int v, int v1) {
        return v == v1;
    }

    @Override
    public int hashCode() {
        return j.hashCode-impl(this.a);
    }

    public static int hashCode-impl(int v) {
        return v;
    }

    @Override
    public String toString() {
        return j.toString-impl(this.a);
    }

    public static String toString-impl(int v) {
        if(j.equals-impl0(v, j.b)) {
            return "Strategy.Simple";
        }
        if(j.equals-impl0(v, j.c)) {
            return "Strategy.HighQuality";
        }
        if(j.equals-impl0(v, j.d)) {
            return "Strategy.Balanced";
        }
        return j.equals-impl0(v, j.e) ? "Strategy.Unspecified" : "Invalid";
    }

    public final int unbox-impl() {
        return this.a;
    }
}

