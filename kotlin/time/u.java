package kotlin.time;

import kotlin.jvm.internal.A;

public abstract class u {
    public static final long a(long v) {
        return v >= 0L ? g.Companion.getINFINITE-UwyO8pc() : g.Companion.getNEG_INFINITE-UwyO8pc$kotlin_stdlib();
    }

    public static final long b(long v, long v1, DurationUnit durationUnit0) {
        long v2 = v - v1;
        if(((v2 ^ v) & ~(v2 ^ v1)) < 0L) {
            DurationUnit durationUnit1 = DurationUnit.MILLISECONDS;
            if(durationUnit0.compareTo(durationUnit1) < 0) {
                long v3 = k.convertDurationUnit(1L, durationUnit1, durationUnit0);
                return g.plus-LRDsOJo(i.toDuration(v / v3 - v1 / v3, durationUnit1), i.toDuration(v % v3 - v1 % v3, durationUnit0));
            }
            return g.unaryMinus-UwyO8pc(u.a(v2));
        }
        return i.toDuration(v2, durationUnit0);
    }

    public static final boolean isSaturated(long v) {
        return (v - 1L | 1L) == 0x7FFFFFFFFFFFFFFFL;
    }

    public static final long saturatingAdd-NuflL3o(long v, DurationUnit durationUnit0, long v1) {
        A.checkNotNullParameter(durationUnit0, "unit");
        long v2 = g.toLong-impl(v1, durationUnit0);
        if(Long.compare(v - 1L | 1L, 0x7FFFFFFFFFFFFFFFL) == 0) {
            if(g.isInfinite-impl(v1) && (v ^ v2) < 0L) {
                throw new IllegalArgumentException("Summing infinities of different signs");
            }
            return v;
        }
        if((v2 - 1L | 1L) == 0x7FFFFFFFFFFFFFFFL) {
            long v3 = g.div-UwyO8pc(v1, 2);
            long v4 = g.toLong-impl(v3, durationUnit0);
            return (1L | v4 - 1L) == 0x7FFFFFFFFFFFFFFFL ? v4 : u.saturatingAdd-NuflL3o(u.saturatingAdd-NuflL3o(v, durationUnit0, v3), durationUnit0, g.minus-LRDsOJo(v1, v3));
        }
        long v5 = v + v2;
        if(((v2 ^ v5) & (v ^ v5)) < 0L) {
            return v >= 0L ? 0x7FFFFFFFFFFFFFFFL : 0x8000000000000000L;
        }
        return v5;
    }

    public static final long saturatingDiff(long v, long v1, DurationUnit durationUnit0) {
        A.checkNotNullParameter(durationUnit0, "unit");
        return (1L | v1 - 1L) == 0x7FFFFFFFFFFFFFFFL ? g.unaryMinus-UwyO8pc(u.a(v1)) : u.b(v, v1, durationUnit0);
    }

    public static final long saturatingOriginsDiff(long v, long v1, DurationUnit durationUnit0) {
        A.checkNotNullParameter(durationUnit0, "unit");
        if((v1 - 1L | 1L) == 0x7FFFFFFFFFFFFFFFL) {
            return v == v1 ? g.Companion.getZERO-UwyO8pc() : g.unaryMinus-UwyO8pc(u.a(v1));
        }
        return (1L | v - 1L) == 0x7FFFFFFFFFFFFFFFL ? u.a(v) : u.b(v, v1, durationUnit0);
    }
}

