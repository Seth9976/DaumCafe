package androidx.compose.animation.core;

public final class q {
    public static final p Companion;
    public final int a;
    public static final int b;
    public static final int c;
    public static final int d;

    static {
        q.Companion = new p(null);
        q.b = 5;
        q.c = 4;
        q.d = 0;
    }

    public q(int v) {
        super();
        this.a = v;
    }

    public static final int access$getArcAbove$cp() {
        return q.b;
    }

    public static final int access$getArcBelow$cp() {
        return q.c;
    }

    public static final int access$getArcLinear$cp() {
        return q.d;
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
        return "ArcMode(value=" + v + ')';
    }

    public final int unbox-impl() {
        return this.a;
    }
}

