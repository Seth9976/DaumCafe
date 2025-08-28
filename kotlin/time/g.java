package kotlin.time;

import U7.p;
import U7.q;
import U7.r;
import U7.s;
import W7.d;
import Z7.B;
import Z7.v;
import kotlin.jvm.internal.A;
import kotlin.text.T;

public final class g implements Comparable {
    public static final f Companion;
    public final long b;
    public static final long c;
    public static final long d;
    public static final long e;

    static {
        g.Companion = new f(null);
        g.c = g.constructor-impl(0L);
        g.d = i.access$durationOfMillis(0x3FFFFFFFFFFFFFFFL);
        g.e = i.access$durationOfMillis(0xC000000000000001L);
    }

    public g(long v) {
        super();
        this.b = v;
    }

    public static final long a(long v, long v1) {
        long v2 = v + v1 / 1000000L;
        return -4611686018426L > v2 || v2 >= 4611686018427L ? i.access$durationOfMillis(B.coerceIn(v2, 0xC000000000000001L, 0x3FFFFFFFFFFFFFFFL)) : i.access$durationOfNanos(v2 * 1000000L + (v1 - v1 / 1000000L * 1000000L));
    }

    public static final long access$getINFINITE$cp() {
        return g.d;
    }

    public static final long access$getNEG_INFINITE$cp() {
        return g.e;
    }

    public static final long access$getZERO$cp() {
        return g.c;
    }

    public static final void b(StringBuilder stringBuilder0, int v, int v1, int v2, String s, boolean z) {
        stringBuilder0.append(v);
        if(v1 != 0) {
            stringBuilder0.append('.');
            String s1 = T.padStart(String.valueOf(v1), v2, '0');
            int v3 = -1;
            int v4 = s1.length() - 1;
            if(v4 >= 0) {
                while(true) {
                    if(s1.charAt(v4) != 0x30) {
                        v3 = v4;
                        break;
                    }
                    if(v4 - 1 < 0) {
                        break;
                    }
                    --v4;
                }
            }
            if(z || v3 + 1 >= 3) {
                stringBuilder0.append(s1, 0, (v3 + 3) / 3 * 3);
            }
            else {
                stringBuilder0.append(s1, 0, v3 + 1);
            }
            A.checkNotNullExpressionValue(stringBuilder0, "append(...)");
        }
        stringBuilder0.append(s);
    }

    public static final g box-impl(long v) {
        return new g(v);
    }

    // 去混淆评级： 低(20)
    public static final DurationUnit c(long v) {
        return g.d(v) ? DurationUnit.NANOSECONDS : DurationUnit.MILLISECONDS;
    }

    @Override
    public int compareTo(Object object0) {
        return this.compareTo-LRDsOJo(((g)object0).unbox-impl());
    }

    public static int compareTo-LRDsOJo(long v, long v1) {
        if((v ^ v1) >= 0L && (((int)(v ^ v1)) & 1) != 0) {
            int v2 = (((int)v) & 1) - (((int)v1) & 1);
            return g.isNegative-impl(v) ? -v2 : v2;
        }
        return A.compare(v, v1);
    }

    public int compareTo-LRDsOJo(long v) {
        return g.compareTo-LRDsOJo(this.b, v);
    }

    public static long constructor-impl(long v) {
        return v;
    }

    public static final boolean d(long v) {
        return (((int)v) & 1) == 0;
    }

    public static final double div-LRDsOJo(long v, long v1) {
        DurationUnit durationUnit0 = (DurationUnit)M7.f.maxOf(g.c(v), g.c(v1));
        return g.toDouble-impl(v, durationUnit0) / g.toDouble-impl(v1, durationUnit0);
    }

    public static final long div-UwyO8pc(long v, double f) {
        int v1 = d.roundToInt(f);
        if(((double)v1) == f && v1 != 0) {
            return g.div-UwyO8pc(v, v1);
        }
        DurationUnit durationUnit0 = g.c(v);
        return i.toDuration(g.toDouble-impl(v, durationUnit0) / f, durationUnit0);
    }

    public static final long div-UwyO8pc(long v, int v1) {
        if(v1 == 0) {
            if(g.isPositive-impl(v)) {
                return g.d;
            }
            if(!g.isNegative-impl(v)) {
                throw new IllegalArgumentException("Dividing zero duration by zero yields an undefined result.");
            }
            return g.e;
        }
        if(g.d(v)) {
            return i.access$durationOfNanos((v >> 1) / ((long)v1));
        }
        if(g.isInfinite-impl(v)) {
            return g.times-UwyO8pc(v, d.getSign(v1));
        }
        long v2 = (v >> 1) / ((long)v1);
        return -4611686018426L > v2 || v2 >= 4611686018427L ? i.access$durationOfMillis(v2) : i.access$durationOfNanos(v2 * 1000000L + ((v >> 1) - v2 * ((long)v1)) * 1000000L / ((long)v1));
    }

    @Override
    public boolean equals(Object object0) {
        return g.equals-impl(this.b, object0);
    }

    public static boolean equals-impl(long v, Object object0) {
        return object0 instanceof g ? v == ((g)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(long v, long v1) {
        return v == v1;
    }

    // 去混淆评级： 低(20)
    public static final long getAbsoluteValue-UwyO8pc(long v) {
        return g.isNegative-impl(v) ? g.unaryMinus-UwyO8pc(v) : v;
    }

    public static void getHoursComponent$annotations() {
    }

    // 去混淆评级： 低(20)
    public static final int getHoursComponent-impl(long v) {
        return g.isInfinite-impl(v) ? 0 : ((int)(g.getInWholeHours-impl(v) % 24L));
    }

    public static final long getInWholeDays-impl(long v) {
        return g.toLong-impl(v, DurationUnit.DAYS);
    }

    public static final long getInWholeHours-impl(long v) {
        return g.toLong-impl(v, DurationUnit.HOURS);
    }

    public static final long getInWholeMicroseconds-impl(long v) {
        return g.toLong-impl(v, DurationUnit.MICROSECONDS);
    }

    public static final long getInWholeMilliseconds-impl(long v) {
        return (((int)v) & 1) != 1 || !g.isFinite-impl(v) ? g.toLong-impl(v, DurationUnit.MILLISECONDS) : v >> 1;
    }

    public static final long getInWholeMinutes-impl(long v) {
        return g.toLong-impl(v, DurationUnit.MINUTES);
    }

    public static final long getInWholeNanoseconds-impl(long v) {
        if(!g.d(v)) {
            if(v >> 1 > 0x8637BD05AF6L) {
                return 0x7FFFFFFFFFFFFFFFL;
            }
            return v >> 1 >= 0xFFFFF79C842FA50AL ? (v >> 1) * 1000000L : 0x8000000000000000L;
        }
        return v >> 1;
    }

    public static final long getInWholeSeconds-impl(long v) {
        return g.toLong-impl(v, DurationUnit.SECONDS);
    }

    public static void getMinutesComponent$annotations() {
    }

    // 去混淆评级： 低(20)
    public static final int getMinutesComponent-impl(long v) {
        return g.isInfinite-impl(v) ? 0 : ((int)(g.getInWholeMinutes-impl(v) % 60L));
    }

    public static void getNanosecondsComponent$annotations() {
    }

    public static final int getNanosecondsComponent-impl(long v) {
        if(!g.isInfinite-impl(v)) {
            return (((int)v) & 1) == 1 ? ((int)((v >> 1) % 1000L * 1000000L)) : ((int)((v >> 1) % 1000000000L));
        }
        return 0;
    }

    public static void getSecondsComponent$annotations() {
    }

    // 去混淆评级： 低(20)
    public static final int getSecondsComponent-impl(long v) {
        return g.isInfinite-impl(v) ? 0 : ((int)(g.getInWholeSeconds-impl(v) % 60L));
    }

    @Override
    public int hashCode() {
        return g.hashCode-impl(this.b);
    }

    public static int hashCode-impl(long v) {
        return Long.hashCode(v);
    }

    public static final boolean isFinite-impl(long v) {
        return !g.isInfinite-impl(v);
    }

    public static final boolean isInfinite-impl(long v) {
        return v == g.d || v == g.e;
    }

    public static final boolean isNegative-impl(long v) {
        return v < 0L;
    }

    public static final boolean isPositive-impl(long v) {
        return v > 0L;
    }

    public static final long minus-LRDsOJo(long v, long v1) {
        return g.plus-LRDsOJo(v, g.unaryMinus-UwyO8pc(v1));
    }

    public static final long plus-LRDsOJo(long v, long v1) {
        if(g.isInfinite-impl(v)) {
            if(!g.isFinite-impl(v1) && (v1 ^ v) < 0L) {
                throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
            }
            return v;
        }
        if(g.isInfinite-impl(v1)) {
            return v1;
        }
        if((((int)v) & 1) == (((int)v1) & 1)) {
            long v2 = (v >> 1) + (v1 >> 1);
            return g.d(v) ? i.access$durationOfNanosNormalized(v2) : i.access$durationOfMillisNormalized(v2);
        }
        return (((int)v) & 1) == 1 ? g.a(v >> 1, v1 >> 1) : g.a(v1 >> 1, v >> 1);
    }

    public static final long times-UwyO8pc(long v, double f) {
        int v1 = d.roundToInt(f);
        if(((double)v1) == f) {
            return g.times-UwyO8pc(v, v1);
        }
        DurationUnit durationUnit0 = g.c(v);
        return i.toDuration(g.toDouble-impl(v, durationUnit0) * f, durationUnit0);
    }

    public static final long times-UwyO8pc(long v, int v1) {
        if(g.isInfinite-impl(v)) {
            if(v1 == 0) {
                throw new IllegalArgumentException("Multiplying infinite duration by zero yields an undefined result.");
            }
            return v1 <= 0 ? g.unaryMinus-UwyO8pc(v) : v;
        }
        if(v1 == 0) {
            return g.c;
        }
        long v2 = (v >> 1) * ((long)v1);
        long v3 = g.e;
        long v4 = g.d;
        if(g.d(v)) {
            if(0xFFFFFFFF80000001L <= v >> 1 && v >> 1 < 0x80000000L) {
                return i.access$durationOfNanos(v2);
            }
            if(v2 / ((long)v1) == v >> 1) {
                return i.access$durationOfNanosNormalized(v2);
            }
            long v5 = (v >> 1) / 1000000L;
            long v6 = v5 * ((long)v1);
            long v7 = ((v >> 1) - v5 * 1000000L) * ((long)v1) / 1000000L + v6;
            if(v6 / ((long)v1) == v5 && (v7 ^ v6) >= 0L) {
                return i.access$durationOfMillis(B.coerceIn(v7, new v(0xC000000000000001L, 0x3FFFFFFFFFFFFFFFL)));
            }
            return d.getSign(v1) * d.getSign(v >> 1) <= 0 ? v3 : v4;
        }
        if(v2 / ((long)v1) == v >> 1) {
            return i.access$durationOfMillis(B.coerceIn(v2, new v(0xC000000000000001L, 0x3FFFFFFFFFFFFFFFL)));
        }
        return d.getSign(v1) * d.getSign(v >> 1) > 0 ? v4 : v3;
    }

    public static final Object toComponents-impl(long v, p p0) {
        A.checkNotNullParameter(p0, "action");
        return p0.invoke(g.getInWholeSeconds-impl(v), g.getNanosecondsComponent-impl(v));
    }

    public static final Object toComponents-impl(long v, q q0) {
        A.checkNotNullParameter(q0, "action");
        return q0.invoke(g.getInWholeMinutes-impl(v), g.getSecondsComponent-impl(v), g.getNanosecondsComponent-impl(v));
    }

    public static final Object toComponents-impl(long v, r r0) {
        A.checkNotNullParameter(r0, "action");
        return r0.invoke(g.getInWholeHours-impl(v), g.getMinutesComponent-impl(v), g.getSecondsComponent-impl(v), g.getNanosecondsComponent-impl(v));
    }

    public static final Object toComponents-impl(long v, s s0) {
        A.checkNotNullParameter(s0, "action");
        return s0.invoke(g.getInWholeDays-impl(v), g.getHoursComponent-impl(v), g.getMinutesComponent-impl(v), g.getSecondsComponent-impl(v), g.getNanosecondsComponent-impl(v));
    }

    public static final double toDouble-impl(long v, DurationUnit durationUnit0) {
        A.checkNotNullParameter(durationUnit0, "unit");
        if(v == g.d) {
            return Infinity;
        }
        return v == g.e ? -Infinity : k.convertDurationUnit(v >> 1, g.c(v), durationUnit0);
    }

    public static final int toInt-impl(long v, DurationUnit durationUnit0) {
        A.checkNotNullParameter(durationUnit0, "unit");
        return (int)B.coerceIn(g.toLong-impl(v, durationUnit0), 0xFFFFFFFF80000000L, 0x7FFFFFFFL);
    }

    public static final String toIsoString-impl(long v) {
        StringBuilder stringBuilder0 = new StringBuilder();
        if(g.isNegative-impl(v)) {
            stringBuilder0.append('-');
        }
        stringBuilder0.append("PT");
        long v1 = g.getAbsoluteValue-UwyO8pc(v);
        long v2 = g.getInWholeHours-impl(v1);
        int v3 = g.getMinutesComponent-impl(v1);
        int v4 = g.getSecondsComponent-impl(v1);
        int v5 = g.getNanosecondsComponent-impl(v1);
        if(g.isInfinite-impl(v)) {
            v2 = 0x9184E729FFFL;
        }
        boolean z = false;
        boolean z1 = Long.compare(v2, 0L) != 0;
        boolean z2 = v4 != 0 || v5 != 0;
        if(v3 != 0 || z2 && z1) {
            z = true;
        }
        if(z1) {
            stringBuilder0.append(v2);
            stringBuilder0.append('H');
        }
        if(z) {
            stringBuilder0.append(v3);
            stringBuilder0.append('M');
        }
        if(z2 || !z1 && !z) {
            g.b(stringBuilder0, v4, v5, 9, "S", true);
        }
        return stringBuilder0.toString();
    }

    public static final long toLong-impl(long v, DurationUnit durationUnit0) {
        A.checkNotNullParameter(durationUnit0, "unit");
        if(v == g.d) {
            return 0x7FFFFFFFFFFFFFFFL;
        }
        return v == g.e ? 0x8000000000000000L : k.convertDurationUnit(v >> 1, g.c(v), durationUnit0);
    }

    @Override
    public String toString() {
        return g.toString-impl(this.b);
    }

    public static String toString-impl(long v) {
        if(v == 0L) {
            return "0s";
        }
        if(v == g.d) {
            return "Infinity";
        }
        if(v == g.e) {
            return "-Infinity";
        }
        boolean z = g.isNegative-impl(v);
        StringBuilder stringBuilder0 = new StringBuilder();
        if(z) {
            stringBuilder0.append('-');
        }
        long v1 = g.getAbsoluteValue-UwyO8pc(v);
        long v2 = g.getInWholeDays-impl(v1);
        int v3 = g.getHoursComponent-impl(v1);
        int v4 = g.getMinutesComponent-impl(v1);
        int v5 = g.getSecondsComponent-impl(v1);
        int v6 = g.getNanosecondsComponent-impl(v1);
        int v7 = 0;
        boolean z1 = Long.compare(v2, 0L) != 0;
        boolean z2 = v5 != 0 || v6 != 0;
        if(z1) {
            stringBuilder0.append(v2);
            stringBuilder0.append('d');
            v7 = 1;
        }
        if(v3 != 0 || z1 && (v4 != 0 || z2)) {
            if(v7 > 0) {
                stringBuilder0.append(' ');
            }
            stringBuilder0.append(v3);
            stringBuilder0.append('h');
            ++v7;
        }
        if(v4 != 0 || z2 && (v3 != 0 || z1)) {
            if(v7 > 0) {
                stringBuilder0.append(' ');
            }
            stringBuilder0.append(v4);
            stringBuilder0.append('m');
            ++v7;
        }
        if(z2) {
            if(v7 > 0) {
                stringBuilder0.append(' ');
            }
            if(v5 != 0 || z1 || v3 != 0 || v4 != 0) {
                g.b(stringBuilder0, v5, v6, 9, "s", false);
            }
            else if(v6 >= 1000000) {
                g.b(stringBuilder0, v6 / 1000000, v6 % 1000000, 6, "ms", false);
            }
            else if(v6 >= 1000) {
                g.b(stringBuilder0, v6 / 1000, v6 % 1000, 3, "us", false);
            }
            else {
                stringBuilder0.append(v6);
                stringBuilder0.append("ns");
            }
            ++v7;
        }
        if(z && v7 > 1) {
            stringBuilder0.insert(1, '(').append(')');
        }
        return stringBuilder0.toString();
    }

    public static final String toString-impl(long v, DurationUnit durationUnit0, int v1) {
        A.checkNotNullParameter(durationUnit0, "unit");
        if(v1 < 0) {
            throw new IllegalArgumentException(("decimals must be not negative, but was " + v1).toString());
        }
        double f = g.toDouble-impl(v, durationUnit0);
        return Double.isInfinite(f) ? String.valueOf(f) : h.formatToExactDecimals(f, B.coerceAtMost(v1, 12)) + m.shortName(durationUnit0);
    }

    public static String toString-impl$default(long v, DurationUnit durationUnit0, int v1, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v1 = 0;
        }
        return g.toString-impl(v, durationUnit0, v1);
    }

    public static final long truncateTo-UwyO8pc$kotlin_stdlib(long v, DurationUnit durationUnit0) {
        A.checkNotNullParameter(durationUnit0, "unit");
        DurationUnit durationUnit1 = g.c(v);
        return durationUnit0.compareTo(durationUnit1) <= 0 || g.isInfinite-impl(v) ? v : i.toDuration((v >> 1) - (v >> 1) % k.convertDurationUnit(1L, durationUnit0, durationUnit1), durationUnit1);
    }

    public static final long unaryMinus-UwyO8pc(long v) {
        return i.access$durationOf(-(v >> 1), ((int)v) & 1);
    }

    public final long unbox-impl() {
        return this.b;
    }
}

