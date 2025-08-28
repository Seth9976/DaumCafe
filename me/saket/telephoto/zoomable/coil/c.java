package me.saket.telephoto.zoomable.coil;

public final class c {
    public final int a;

    public c(int v) {
        super();
        this.a = v;
    }

    public static final c box-impl(int v) {
        return new c(v);
    }

    public static int constructor-impl(int v) [...] // Inlined contents

    @Override
    public boolean equals(Object object0) {
        return c.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(int v, Object object0) {
        return object0 instanceof c ? v == ((c)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(int v, int v1) {
        return v == v1;
    }

    public final int getId() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return c.hashCode-impl(this.a);
    }

    public static int hashCode-impl(int v) {
        return v;
    }

    @Override
    public String toString() {
        return c.toString-impl(this.a);
    }

    public static String toString-impl(int v) {
        return "ResourceId(id=" + v + ")";
    }

    public final int unbox-impl() {
        return this.a;
    }
}

