package androidx.compose.material3.carousel;

public final class d {
    public static final c Companion;
    public final int a;
    public static final int b;
    public static final int c;

    static {
        d.Companion = new c(null);
        d.b = -1;
        d.c = 1;
    }

    public d(int v) {
        super();
        this.a = v;
    }

    public static final int access$getCenter$cp() [...] // Inlined contents

    public static final int access$getEnd$cp() {
        return d.c;
    }

    public static final int access$getStart$cp() {
        return d.b;
    }

    public static final d box-impl(int v) {
        return new d(v);
    }

    @Override
    public boolean equals(Object object0) {
        return d.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(int v, Object object0) {
        return object0 instanceof d ? v == ((d)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(int v, int v1) {
        return v == v1;
    }

    @Override
    public int hashCode() {
        return d.hashCode-impl(this.a);
    }

    public static int hashCode-impl(int v) {
        return v;
    }

    @Override
    public String toString() {
        return d.toString-impl(this.a);
    }

    public static String toString-impl(int v) {
        return "CarouselAlignment(value=" + v + ')';
    }

    public final int unbox-impl() {
        return this.a;
    }
}

