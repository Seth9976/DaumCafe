package androidx.glance.text;

public final class i {
    public static final h Companion;
    public final int a;
    public static final int b;
    public static final int c;
    public static final int d;
    public static final int e;
    public static final int f;

    static {
        i.Companion = new h(null);
        i.b = 1;
        i.c = 2;
        i.d = 3;
        i.e = 4;
        i.f = 5;
    }

    public i(int v) {
        super();
        this.a = v;
    }

    public static final int access$getCenter$cp() {
        return i.d;
    }

    public static final int access$getEnd$cp() {
        return i.f;
    }

    public static final int access$getLeft$cp() {
        return i.b;
    }

    public static final int access$getRight$cp() {
        return i.c;
    }

    public static final int access$getStart$cp() {
        return i.e;
    }

    public static final i box-impl(int v) {
        return new i(v);
    }

    public static int constructor-impl(int v) [...] // Inlined contents

    @Override
    public boolean equals(Object object0) {
        return i.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(int v, Object object0) {
        return object0 instanceof i ? v == ((i)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(int v, int v1) {
        return v == v1;
    }

    @Override
    public int hashCode() {
        return i.hashCode-impl(this.a);
    }

    public static int hashCode-impl(int v) {
        return v;
    }

    @Override
    public String toString() {
        return i.toString-impl(this.a);
    }

    public static String toString-impl(int v) {
        if(i.equals-impl0(v, i.b)) {
            return "Left";
        }
        if(i.equals-impl0(v, i.c)) {
            return "Right";
        }
        if(i.equals-impl0(v, i.d)) {
            return "Center";
        }
        if(i.equals-impl0(v, i.e)) {
            return "Start";
        }
        return i.equals-impl0(v, i.f) ? "End" : "Invalid";
    }

    public final int unbox-impl() {
        return this.a;
    }
}

