package androidx.compose.runtime.changelist;

public final class u {
    public final int a;

    public u(int v) {
        super();
        this.a = v;
    }

    public static final u box-impl(int v) {
        return new u(v);
    }

    public static int constructor-impl(int v) [...] // Inlined contents

    @Override
    public boolean equals(Object object0) {
        return u.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(int v, Object object0) {
        return object0 instanceof u ? v == ((u)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(int v, int v1) {
        return v == v1;
    }

    public final int getOffset() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return u.hashCode-impl(this.a);
    }

    public static int hashCode-impl(int v) {
        return v;
    }

    @Override
    public String toString() {
        return u.toString-impl(this.a);
    }

    public static String toString-impl(int v) {
        return "IntParameter(offset=" + v + ')';
    }

    public final int unbox-impl() {
        return this.a;
    }
}

