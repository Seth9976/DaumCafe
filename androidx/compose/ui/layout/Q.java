package androidx.compose.ui.layout;

public final class q {
    public static final p Companion;
    public final int a;
    public static final int b;
    public static final int c;
    public static final int d;
    public static final int e;
    public static final int f;
    public static final int g;

    static {
        q.Companion = new p(null);
        q.b = 1;
        q.c = 2;
        q.d = 3;
        q.e = 4;
        q.f = 5;
        q.g = 6;
    }

    public q(int v) {
        super();
        this.a = v;
    }

    public static final int access$getAbove$cp() {
        return q.f;
    }

    public static final int access$getAfter$cp() {
        return q.c;
    }

    public static final int access$getBefore$cp() {
        return q.b;
    }

    public static final int access$getBelow$cp() {
        return q.g;
    }

    public static final int access$getLeft$cp() {
        return q.d;
    }

    public static final int access$getRight$cp() {
        return q.e;
    }

    public static final q box-impl(int v) {
        return new q(v);
    }

    public static int constructor-impl(int v) [...] // Inlined contents

    @Override
    public boolean equals(Object object0) {
        return q.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(int v, Object object0) {
        return object0 instanceof q ? v == ((q)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(int v, int v1) {
        return v == v1;
    }

    @Override
    public int hashCode() {
        return q.hashCode-impl(this.a);
    }

    public static int hashCode-impl(int v) {
        return v;
    }

    @Override
    public String toString() {
        return q.toString-impl(this.a);
    }

    public static String toString-impl(int v) {
        if(q.equals-impl0(v, q.b)) {
            return "Before";
        }
        if(q.equals-impl0(v, q.c)) {
            return "After";
        }
        if(q.equals-impl0(v, q.d)) {
            return "Left";
        }
        if(q.equals-impl0(v, q.e)) {
            return "Right";
        }
        if(q.equals-impl0(v, q.f)) {
            return "Above";
        }
        return q.equals-impl0(v, q.g) ? "Below" : "invalid LayoutDirection";
    }

    public final int unbox-impl() {
        return this.a;
    }
}

