package kotlin;

import kotlin.jvm.internal.A;

public final class v implements Comparable {
    public static final u Companion = null;
    public static final byte MAX_VALUE = -1;
    public static final byte MIN_VALUE = 0;
    public static final int SIZE_BITS = 8;
    public static final int SIZE_BYTES = 1;
    public final byte b;

    static {
        v.Companion = new u(null);
    }

    public v(byte b) {
        super();
        this.b = b;
    }

    public static final v box-impl(byte b) {
        return new v(b);
    }

    @Override
    public int compareTo(Object object0) {
        return A.compare(this.unbox-impl() & 0xFF, ((v)object0).unbox-impl() & 0xFF);
    }

    public static byte constructor-impl(byte b) [...] // Inlined contents

    @Override
    public boolean equals(Object object0) {
        return v.equals-impl(this.b, object0);
    }

    public static boolean equals-impl(byte b, Object object0) {
        return object0 instanceof v ? b == ((v)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(byte b, byte b1) {
        return b == b1;
    }

    public static void getData$annotations() {
    }

    @Override
    public int hashCode() {
        return v.hashCode-impl(this.b);
    }

    public static int hashCode-impl(byte b) {
        return Byte.hashCode(b);
    }

    @Override
    public String toString() {
        return v.toString-impl(this.b);
    }

    public static String toString-impl(byte b) {
        return String.valueOf(b & 0xFF);
    }

    public final byte unbox-impl() {
        return this.b;
    }
}

