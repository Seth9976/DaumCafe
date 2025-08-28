package androidx.compose.ui.focus;

public final class e {
    public static final d Companion;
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
        e.Companion = new d(null);
        e.b = 1;
        e.c = 2;
        e.d = 3;
        e.e = 4;
        e.f = 5;
        e.g = 6;
        e.h = 7;
        e.i = 8;
    }

    public e(int v) {
        super();
        this.a = v;
    }

    public static final int access$getDown$cp() {
        return e.g;
    }

    public static final int access$getEnter$cp() {
        return e.h;
    }

    public static final int access$getExit$cp() {
        return e.i;
    }

    public static final int access$getLeft$cp() {
        return e.d;
    }

    public static final int access$getNext$cp() {
        return e.b;
    }

    public static final int access$getPrevious$cp() {
        return e.c;
    }

    public static final int access$getRight$cp() {
        return e.e;
    }

    public static final int access$getUp$cp() {
        return e.f;
    }

    public static final e box-impl(int v) {
        return new e(v);
    }

    public static int constructor-impl(int v) [...] // Inlined contents

    @Override
    public boolean equals(Object object0) {
        return e.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(int v, Object object0) {
        return object0 instanceof e ? v == ((e)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(int v, int v1) {
        return v == v1;
    }

    @Override
    public int hashCode() {
        return e.hashCode-impl(this.a);
    }

    public static int hashCode-impl(int v) {
        return v;
    }

    @Override
    public String toString() {
        return e.toString-impl(this.a);
    }

    public static String toString-impl(int v) {
        if(e.equals-impl0(v, e.b)) {
            return "Next";
        }
        if(e.equals-impl0(v, e.c)) {
            return "Previous";
        }
        if(e.equals-impl0(v, e.d)) {
            return "Left";
        }
        if(e.equals-impl0(v, e.e)) {
            return "Right";
        }
        if(e.equals-impl0(v, e.f)) {
            return "Up";
        }
        if(e.equals-impl0(v, e.g)) {
            return "Down";
        }
        if(e.equals-impl0(v, e.h)) {
            return "Enter";
        }
        return e.equals-impl0(v, e.i) ? "Exit" : "Invalid FocusDirection";
    }

    public final int unbox-impl() {
        return this.a;
    }
}

