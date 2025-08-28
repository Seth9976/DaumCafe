package kotlin.time;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class f {
    public f(s s0) {
        super();
    }

    public final double convert(double f, DurationUnit durationUnit0, DurationUnit durationUnit1) {
        A.checkNotNullParameter(durationUnit0, "sourceUnit");
        A.checkNotNullParameter(durationUnit1, "targetUnit");
        return k.convertDurationUnit(f, durationUnit0, durationUnit1);
    }

    public static void getDays-UwyO8pc$annotations(double f) {
    }

    public static void getDays-UwyO8pc$annotations(int v) {
    }

    public static void getDays-UwyO8pc$annotations(long v) {
    }

    public static void getHours-UwyO8pc$annotations(double f) {
    }

    public static void getHours-UwyO8pc$annotations(int v) {
    }

    public static void getHours-UwyO8pc$annotations(long v) {
    }

    public final long getINFINITE-UwyO8pc() {
        return g.access$getINFINITE$cp();
    }

    public static void getMicroseconds-UwyO8pc$annotations(double f) {
    }

    public static void getMicroseconds-UwyO8pc$annotations(int v) {
    }

    public static void getMicroseconds-UwyO8pc$annotations(long v) {
    }

    public static void getMilliseconds-UwyO8pc$annotations(double f) {
    }

    public static void getMilliseconds-UwyO8pc$annotations(int v) {
    }

    public static void getMilliseconds-UwyO8pc$annotations(long v) {
    }

    public static void getMinutes-UwyO8pc$annotations(double f) {
    }

    public static void getMinutes-UwyO8pc$annotations(int v) {
    }

    public static void getMinutes-UwyO8pc$annotations(long v) {
    }

    public final long getNEG_INFINITE-UwyO8pc$kotlin_stdlib() {
        return g.access$getNEG_INFINITE$cp();
    }

    public static void getNanoseconds-UwyO8pc$annotations(double f) {
    }

    public static void getNanoseconds-UwyO8pc$annotations(int v) {
    }

    public static void getNanoseconds-UwyO8pc$annotations(long v) {
    }

    public static void getSeconds-UwyO8pc$annotations(double f) {
    }

    public static void getSeconds-UwyO8pc$annotations(int v) {
    }

    public static void getSeconds-UwyO8pc$annotations(long v) {
    }

    public final long getZERO-UwyO8pc() {
        return g.access$getZERO$cp();
    }

    public final long parse-UwyO8pc(String s) {
        A.checkNotNullParameter(s, "value");
        try {
            return i.access$parseDuration(s, false);
        }
        catch(IllegalArgumentException illegalArgumentException0) {
            throw new IllegalArgumentException("Invalid duration string format: \'" + s + "\'.", illegalArgumentException0);
        }
    }

    public final long parseIsoString-UwyO8pc(String s) {
        A.checkNotNullParameter(s, "value");
        try {
            return i.access$parseDuration(s, true);
        }
        catch(IllegalArgumentException illegalArgumentException0) {
            throw new IllegalArgumentException("Invalid ISO duration string format: \'" + s + "\'.", illegalArgumentException0);
        }
    }

    public final g parseIsoStringOrNull-FghU774(String s) {
        A.checkNotNullParameter(s, "value");
        try {
            return g.box-impl(i.access$parseDuration(s, true));
        }
        catch(IllegalArgumentException unused_ex) {
            return null;
        }
    }

    public final g parseOrNull-FghU774(String s) {
        A.checkNotNullParameter(s, "value");
        try {
            return g.box-impl(i.access$parseDuration(s, false));
        }
        catch(IllegalArgumentException unused_ex) {
            return null;
        }
    }
}

