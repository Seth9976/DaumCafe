package androidx.compose.foundation.gestures.snapping;

public final class e {
    public static final d Companion;
    public final int a;
    public static final int b;
    public static final int c;
    public static final int d;

    static {
        e.Companion = new d(null);
        e.b = 0;
        e.c = 1;
        e.d = 2;
    }

    public e(int v) {
        super();
        this.a = v;
    }

    public static final int access$getClosestItem$cp() {
        return e.b;
    }

    public static final int access$getNextItem$cp() {
        return e.c;
    }

    public static final int access$getPreviousItem$cp() {
        return e.d;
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
        return "FinalSnappingItem(value=" + v + ')';
    }

    public final int unbox-impl() {
        return this.a;
    }
}

