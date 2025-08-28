package kotlin.time;

import W7.d;
import Z7.B;
import kotlin.jvm.internal.A;
import kotlin.text.N;
import kotlin.text.T;
import kotlin.text.Y;

public abstract class i {
    public static final long MAX_MILLIS = 0x3FFFFFFFFFFFFFFFL;
    public static final long MAX_NANOS = 0x3FFFFFFFFFFA14BFL;
    public static final int NANOS_IN_MILLIS = 1000000;

    public static final long a(long v) {
        return -4611686018426L > v || v >= 4611686018427L ? g.constructor-impl((B.coerceIn(v, 0xC000000000000001L, 0x3FFFFFFFFFFFFFFFL) << 1) + 1L) : i.b(v * 1000000L);
    }

    public static final long access$durationOf(long v, int v1) {
        return g.constructor-impl((v << 1) + ((long)v1));
    }

    public static final long access$durationOfMillis(long v) {
        return g.constructor-impl((v << 1) + 1L);
    }

    public static final long access$durationOfMillisNormalized(long v) {
        return i.a(v);
    }

    public static final long access$durationOfNanos(long v) {
        return i.b(v);
    }

    public static final long access$durationOfNanosNormalized(long v) {
        return 0xC00000000005EB41L > v || v >= 0x3FFFFFFFFFFA14C0L ? g.constructor-impl((v / 1000000L << 1) + 1L) : i.b(v);
    }

    public static final long access$millisToNanos(long v) [...] // Inlined contents

    public static final long access$nanosToMillis(long v) [...] // Inlined contents

    public static final long access$parseDuration(String s, boolean z) {
        int v21;
        long v12;
        int v9;
        int v = s.length();
        if(v == 0) {
            throw new IllegalArgumentException("The string is empty");
        }
        f f0 = g.Companion;
        long v1 = f0.getZERO-UwyO8pc();
        int v2 = s.charAt(0) == 43 || s.charAt(0) == 45 ? 1 : 0;
        int v3 = v2 <= 0 ? 0 : 1;
        boolean z1 = v3 != 0 && T.startsWith$default(s, '-', false, 2, null);
        if(v <= v2) {
            throw new IllegalArgumentException("No components");
        }
        if(s.charAt(v2) == 80) {
            int v4 = v2 + 1;
            if(v4 != v) {
                Enum enum0 = null;
                boolean z2 = false;
                while(true) {
                    if(v4 >= v) {
                        return z1 ? g.unaryMinus-UwyO8pc(v1) : v1;
                    }
                    if(s.charAt(v4) == 84) {
                        if(!z2) {
                            ++v4;
                            if(v4 != v) {
                                z2 = true;
                                continue;
                            }
                        }
                        throw new IllegalArgumentException();
                    }
                    int v5;
                    for(v5 = v4; v5 < s.length(); ++v5) {
                        int v6 = s.charAt(v5);
                        if((0x30 > v6 || v6 >= 58) && !T.contains$default("+-.", ((char)v6), false, 2, null)) {
                            break;
                        }
                    }
                    A.checkNotNull(s, "null cannot be cast to non-null type java.lang.String");
                    String s1 = s.substring(v4, v5);
                    A.checkNotNullExpressionValue(s1, "substring(...)");
                    if(s1.length() == 0) {
                        throw new IllegalArgumentException();
                    }
                    int v7 = s1.length() + v4;
                    if(v7 < 0 || v7 >= s.length()) {
                        throw new IllegalArgumentException("Missing unit for value " + s1);
                    }
                    DurationUnit durationUnit0 = m.durationUnitByIsoChar(s.charAt(v7), z2);
                    if(enum0 != null && enum0.compareTo(durationUnit0) <= 0) {
                        throw new IllegalArgumentException("Unexpected order of duration components");
                    }
                    int v8 = T.indexOf$default(s1, '.', 0, false, 6, null);
                    if(durationUnit0 != DurationUnit.SECONDS || v8 <= 0) {
                        v9 = v7 + 1;
                        v1 = g.plus-LRDsOJo(v1, i.toDuration(i.c(s1), durationUnit0));
                    }
                    else {
                        A.checkNotNull(s1, "null cannot be cast to non-null type java.lang.String");
                        String s2 = s1.substring(0, v8);
                        A.checkNotNullExpressionValue(s2, "substring(...)");
                        v9 = v7 + 1;
                        long v10 = g.plus-LRDsOJo(v1, i.toDuration(i.c(s2), durationUnit0));
                        A.checkNotNull(s1, "null cannot be cast to non-null type java.lang.String");
                        String s3 = s1.substring(v8);
                        A.checkNotNullExpressionValue(s3, "substring(...)");
                        v1 = g.plus-LRDsOJo(v10, i.toDuration(Double.parseDouble(s3), durationUnit0));
                    }
                    v4 = v9;
                    enum0 = durationUnit0;
                }
            }
            throw new IllegalArgumentException();
        }
        if(z) {
            throw new IllegalArgumentException();
        }
        if(N.regionMatches(s, v2, "Infinity", 0, Math.max(v - v2, 8), true)) {
            v1 = f0.getINFINITE-UwyO8pc();
            return z1 ? g.unaryMinus-UwyO8pc(v1) : v1;
        }
        int v11 = v3 ^ 1;
        if(v3 == 0 || s.charAt(v2) != 40 || Y.last(s) != 41) {
            v12 = v1;
        }
        else {
            ++v2;
            --v;
            if(v2 == v) {
                throw new IllegalArgumentException("No components");
            }
            v12 = v1;
            v11 = 1;
        }
        Enum enum1 = null;
        for(boolean z3 = false; v2 < v; z3 = true) {
            if(z3 && v11 != 0) {
                while(v2 < s.length() && s.charAt(v2) == 0x20) {
                    ++v2;
                }
            }
            int v13;
            for(v13 = v2; v13 < s.length(); ++v13) {
                int v14 = s.charAt(v13);
                if((0x30 > v14 || v14 >= 58) && v14 != 46) {
                    break;
                }
            }
            A.checkNotNull(s, "null cannot be cast to non-null type java.lang.String");
            String s4 = s.substring(v2, v13);
            A.checkNotNullExpressionValue(s4, "substring(...)");
            if(s4.length() == 0) {
                throw new IllegalArgumentException();
            }
            int v15 = s4.length() + v2;
            int v16;
            for(v16 = v15; v16 < s.length(); ++v16) {
                int v17 = s.charAt(v16);
                if(97 > v17 || v17 >= 0x7B) {
                    break;
                }
            }
            A.checkNotNull(s, "null cannot be cast to non-null type java.lang.String");
            String s5 = s.substring(v15, v16);
            A.checkNotNullExpressionValue(s5, "substring(...)");
            int v18 = s5.length() + v15;
            DurationUnit durationUnit1 = m.durationUnitByShortName(s5);
            if(enum1 != null && enum1.compareTo(durationUnit1) <= 0) {
                throw new IllegalArgumentException("Unexpected order of duration components");
            }
            int v19 = T.indexOf$default(s4, '.', 0, false, 6, null);
            if(v19 > 0) {
                A.checkNotNull(s4, "null cannot be cast to non-null type java.lang.String");
                String s6 = s4.substring(0, v19);
                A.checkNotNullExpressionValue(s6, "substring(...)");
                long v20 = g.plus-LRDsOJo(v12, i.toDuration(Long.parseLong(s6), durationUnit1));
                A.checkNotNull(s4, "null cannot be cast to non-null type java.lang.String");
                String s7 = s4.substring(v19);
                A.checkNotNullExpressionValue(s7, "substring(...)");
                v12 = g.plus-LRDsOJo(v20, i.toDuration(Double.parseDouble(s7), durationUnit1));
                v21 = v18;
                if(v21 < v) {
                    throw new IllegalArgumentException("Fractional component must be last");
                }
            }
            else {
                v21 = v18;
                v12 = g.plus-LRDsOJo(v12, i.toDuration(Long.parseLong(s4), durationUnit1));
            }
            enum1 = durationUnit1;
            v2 = v21;
        }
        v1 = v12;
        return z1 ? g.unaryMinus-UwyO8pc(v1) : v1;
    }

    public static final long b(long v) {
        return g.constructor-impl(v << 1);
    }

    public static final long c(String s) {
        int v = s.length();
        int v1 = v <= 0 || !T.contains$default("+-", s.charAt(0), false, 2, null) ? 0 : 1;
        if(v - v1 > 16) {
            int v2 = v1;
            while(v1 < v) {
                int v3 = s.charAt(v1);
                if(v3 != 0x30) {
                    if(49 <= v3 && v3 < 58) {
                        goto label_11;
                    }
                    goto label_15;
                }
                else if(v2 == v1) {
                    ++v2;
                }
            label_11:
                ++v1;
            }
            if(v - v2 > 16) {
                return s.charAt(0) == 45 ? 0x8000000000000000L : 0x7FFFFFFFFFFFFFFFL;
            }
        }
    label_15:
        if(N.startsWith$default(s, "+", false, 2, null) && v > 1) {
            int v4 = s.charAt(1);
            if(0x30 <= v4 && v4 < 58) {
                s = Y.drop(s, 1);
            }
        }
        return Long.parseLong(s);
    }

    public static final long toDuration(double f, DurationUnit durationUnit0) {
        A.checkNotNullParameter(durationUnit0, "unit");
        double f1 = k.convertDurationUnit(f, durationUnit0, DurationUnit.NANOSECONDS);
        if(Double.isNaN(f1)) {
            throw new IllegalArgumentException("Duration value cannot be NaN.");
        }
        long v = d.roundToLong(f1);
        return 0xC00000000005EB41L > v || v >= 0x3FFFFFFFFFFA14C0L ? i.a(d.roundToLong(k.convertDurationUnit(f, durationUnit0, DurationUnit.MILLISECONDS))) : i.b(v);
    }

    public static final long toDuration(int v, DurationUnit durationUnit0) {
        A.checkNotNullParameter(durationUnit0, "unit");
        return durationUnit0.compareTo(DurationUnit.SECONDS) > 0 ? i.toDuration(v, durationUnit0) : i.b(k.convertDurationUnitOverflow(v, durationUnit0, DurationUnit.NANOSECONDS));
    }

    public static final long toDuration(long v, DurationUnit durationUnit0) {
        A.checkNotNullParameter(durationUnit0, "unit");
        long v1 = k.convertDurationUnitOverflow(0x3FFFFFFFFFFA14BFL, DurationUnit.NANOSECONDS, durationUnit0);
        return -v1 > v || v > v1 ? g.constructor-impl((B.coerceIn(k.convertDurationUnit(v, durationUnit0, DurationUnit.MILLISECONDS), 0xC000000000000001L, 0x3FFFFFFFFFFFFFFFL) << 1) + 1L) : i.b(k.convertDurationUnitOverflow(v, durationUnit0, DurationUnit.NANOSECONDS));
    }
}

