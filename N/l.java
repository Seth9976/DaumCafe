package N;

public final class l {
    public static final k Companion;
    public final int a;
    public static final int b;
    public static final int c;
    public static final int d;
    public static final int e;
    public static final int f;

    static {
        l.Companion = new k(null);
        l.b = 1;
        l.c = 3;
        l.d = 4;
        l.e = 2;
        l.f = 0;
    }

    public l(int v) {
        super();
        this.a = v;
    }

    public static final l box-impl(int v) {
        return new l(v);
    }

    public static int constructor-impl(int v) [...] // Inlined contents

    @Override
    public boolean equals(Object object0) {
        return l.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(int v, Object object0) {
        return object0 instanceof l ? v == ((l)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(int v, int v1) {
        return v == v1;
    }

    public final int getDataType() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return l.hashCode-impl(this.a);
    }

    public static int hashCode-impl(int v) {
        return v;
    }

    @Override
    public String toString() {
        return l.toString-impl(this.a);
    }

    public static String toString-impl(int v) {
        return "ContentDataType(dataType=" + v + ')';
    }

    public final int unbox-impl() {
        return this.a;
    }
}

