package com.airbnb.lottie.compose;

public final class o implements q {
    public final int a;

    public o(int v) {
        super();
        this.a = v;
    }

    public static final o box-impl(int v) {
        return new o(v);
    }

    public static int constructor-impl(int v) [...] // Inlined contents

    @Override
    public boolean equals(Object object0) {
        return o.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(int v, Object object0) {
        return object0 instanceof o ? v == ((o)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(int v, int v1) {
        return v == v1;
    }

    public final int getResId() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return o.hashCode-impl(this.a);
    }

    public static int hashCode-impl(int v) {
        return v;
    }

    @Override
    public String toString() {
        return o.toString-impl(this.a);
    }

    public static String toString-impl(int v) {
        return "RawRes(resId=" + v + ")";
    }

    public final int unbox-impl() {
        return this.a;
    }
}

