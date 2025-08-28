package kotlin.time;

import kotlin.jvm.internal.A;

public final class z implements e {
    public final long b;

    public z(long v) {
        super();
        this.b = v;
    }

    public static final z box-impl(long v) {
        return new z(v);
    }

    @Override
    public int compareTo(Object object0) {
        return this.compareTo(((e)object0));
    }

    @Override  // kotlin.time.e
    public int compareTo(e e0) {
        return d.compareTo(this, e0);
    }

    public static final int compareTo-6eNON_k(long v, long v1) {
        return g.compareTo-LRDsOJo(z.minus-6eNON_k(v, v1), g.Companion.getZERO-UwyO8pc());
    }

    public static int compareTo-impl(long v, e e0) {
        A.checkNotNullParameter(e0, "other");
        return z.box-impl(v).compareTo(e0);
    }

    public static long constructor-impl(long v) [...] // Inlined contents

    public static long elapsedNow-UwyO8pc(long v) {
        return v.INSTANCE.elapsedFrom-6eNON_k(v);
    }

    @Override  // kotlin.time.e
    public long elapsedNow-UwyO8pc() {
        return z.elapsedNow-UwyO8pc(this.b);
    }

    @Override  // kotlin.time.e
    public boolean equals(Object object0) {
        return z.equals-impl(this.b, object0);
    }

    public static boolean equals-impl(long v, Object object0) {
        return object0 instanceof z ? v == ((z)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(long v, long v1) {
        return v == v1;
    }

    @Override  // kotlin.time.e
    public boolean hasNotPassedNow() {
        return z.hasNotPassedNow-impl(this.b);
    }

    public static boolean hasNotPassedNow-impl(long v) {
        return g.isNegative-impl(z.elapsedNow-UwyO8pc(v));
    }

    @Override  // kotlin.time.e
    public boolean hasPassedNow() {
        return z.hasPassedNow-impl(this.b);
    }

    public static boolean hasPassedNow-impl(long v) {
        return !g.isNegative-impl(z.elapsedNow-UwyO8pc(v));
    }

    @Override  // kotlin.time.e
    public int hashCode() {
        return z.hashCode-impl(this.b);
    }

    public static int hashCode-impl(long v) {
        return Long.hashCode(v);
    }

    public static final long minus-6eNON_k(long v, long v1) {
        return v.INSTANCE.differenceBetween-fRLX17w(v, v1);
    }

    public static long minus-LRDsOJo(long v, long v1) {
        long v2 = g.unaryMinus-UwyO8pc(v1);
        return v.INSTANCE.adjustReading-6QKq23U(v, v2);
    }

    public long minus-LRDsOJo(long v) {
        return z.minus-LRDsOJo(this.b, v);
    }

    @Override  // kotlin.time.e
    public e minus-LRDsOJo(long v) {
        return z.box-impl(this.minus-LRDsOJo(v));
    }

    @Override  // kotlin.time.e
    public x minus-LRDsOJo(long v) {
        return z.box-impl(this.minus-LRDsOJo(v));
    }

    public static long minus-UwyO8pc(long v, e e0) {
        A.checkNotNullParameter(e0, "other");
        if(!(e0 instanceof z)) {
            throw new IllegalArgumentException("Subtracting or comparing time marks from different time sources is not possible: " + z.toString-impl(v) + " and " + e0);
        }
        return z.minus-6eNON_k(v, ((z)e0).unbox-impl());
    }

    @Override  // kotlin.time.e
    public long minus-UwyO8pc(e e0) {
        A.checkNotNullParameter(e0, "other");
        return z.minus-UwyO8pc(this.b, e0);
    }

    public static long plus-LRDsOJo(long v, long v1) {
        return v.INSTANCE.adjustReading-6QKq23U(v, v1);
    }

    public long plus-LRDsOJo(long v) {
        return z.plus-LRDsOJo(this.b, v);
    }

    @Override  // kotlin.time.e
    public e plus-LRDsOJo(long v) {
        return z.box-impl(this.plus-LRDsOJo(v));
    }

    @Override  // kotlin.time.e
    public x plus-LRDsOJo(long v) {
        return z.box-impl(this.plus-LRDsOJo(v));
    }

    @Override
    public String toString() {
        return z.toString-impl(this.b);
    }

    public static String toString-impl(long v) {
        return "ValueTimeMark(reading=" + v + ')';
    }

    public final long unbox-impl() {
        return this.b;
    }
}

