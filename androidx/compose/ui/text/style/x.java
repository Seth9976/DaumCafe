package androidx.compose.ui.text.style;

public final class x {
    public static final w Companion;
    public final int a;
    public static final int b;
    public static final int c;
    public static final int d;
    public static final int e;
    public static final int f;
    public static final int g;
    public static final int h;

    static {
        x.Companion = new w(null);
        x.b = 1;
        x.c = 2;
        x.d = 3;
        x.e = 4;
        x.f = 5;
        x.g = 6;
        x.h = 0x80000000;
    }

    public x(int v) {
        super();
        this.a = v;
    }

    public static final int access$getCenter$cp() {
        return x.d;
    }

    public static final int access$getEnd$cp() {
        return x.g;
    }

    public static final int access$getJustify$cp() {
        return x.e;
    }

    public static final int access$getLeft$cp() {
        return x.b;
    }

    public static final int access$getRight$cp() {
        return x.c;
    }

    public static final int access$getStart$cp() {
        return x.f;
    }

    public static final int access$getUnspecified$cp() {
        return x.h;
    }

    public static final x box-impl(int v) {
        return new x(v);
    }

    public static int constructor-impl(int v) [...] // Inlined contents

    @Override
    public boolean equals(Object object0) {
        return x.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(int v, Object object0) {
        return object0 instanceof x ? v == ((x)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(int v, int v1) {
        return v == v1;
    }

    @Override
    public int hashCode() {
        return x.hashCode-impl(this.a);
    }

    public static int hashCode-impl(int v) {
        return v;
    }

    @Override
    public String toString() {
        return x.toString-impl(this.a);
    }

    public static String toString-impl(int v) {
        if(x.equals-impl0(v, x.b)) {
            return "Left";
        }
        if(x.equals-impl0(v, x.c)) {
            return "Right";
        }
        if(x.equals-impl0(v, x.d)) {
            return "Center";
        }
        if(x.equals-impl0(v, x.e)) {
            return "Justify";
        }
        if(x.equals-impl0(v, x.f)) {
            return "Start";
        }
        if(x.equals-impl0(v, x.g)) {
            return "End";
        }
        return x.equals-impl0(v, x.h) ? "Unspecified" : "Invalid";
    }

    public final int unbox-impl() {
        return this.a;
    }
}

