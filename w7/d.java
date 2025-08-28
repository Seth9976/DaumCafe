package W7;

public class d extends c {
    public d() {
        super();
    }

    public static final double acosh(double f) {
        if(f < 1.0) {
            return NaN;
        }
        if(f > a.upper_taylor_2_bound) {
            return Math.log(f) + a.LN2;
        }
        if(f - 1.0 >= a.taylor_n_bound) {
            return Math.log(Math.sqrt(f * f - 1.0) + f);
        }
        double f1 = Math.sqrt(f - 1.0);
        return (f1 >= a.taylor_2_bound ? f1 - f1 * f1 * f1 / 12.0 : Math.sqrt(f - 1.0)) * 1.414214;
    }

    public static final double asinh(double f) {
        double f1 = a.taylor_n_bound;
        if(f >= f1) {
            if(Double.compare(f, a.upper_taylor_n_bound) > 0) {
                return f > a.upper_taylor_2_bound ? Math.log(f) + a.LN2 : Math.log(1.0 / (f * 2.0) + f * 2.0);
            }
            return Math.log(Math.sqrt(f * f + 1.0) + f);
        }
        if(f <= -f1) {
            return -d.asinh(-f);
        }
        return Math.abs(f) >= a.taylor_2_bound ? f - f * f * f / 6.0 : f;
    }

    public static final double atanh(double f) {
        if(Math.abs(f) < a.taylor_n_bound) {
            return Math.abs(f) > a.taylor_2_bound ? f + f * f * f / 3.0 : f;
        }
        return Math.log((f + 1.0) / (1.0 - f)) / 2.0;
    }

    public static void getAbsoluteValue$annotations(double f) {
    }

    public static void getAbsoluteValue$annotations(float f) {
    }

    public static void getAbsoluteValue$annotations(int v) {
    }

    public static void getAbsoluteValue$annotations(long v) {
    }

    public static int getSign(int v) {
        return Integer.signum(v);
    }

    public static int getSign(long v) {
        return Long.signum(v);
    }

    public static void getSign$annotations(double f) {
    }

    public static void getSign$annotations(float f) {
    }

    public static void getSign$annotations(int v) {
    }

    public static void getSign$annotations(long v) {
    }

    public static void getUlp$annotations(double f) {
    }

    public static void getUlp$annotations(float f) {
    }

    public static final double log(double f, double f1) {
        return f1 <= 0.0 || f1 == 1.0 ? NaN : Math.log(f) / Math.log(f1);
    }

    public static final float log(float f, float f1) {
        return f1 <= 0.0f || f1 == 1.0f ? NaNf : ((float)(Math.log(f) / Math.log(f1)));
    }

    public static final double log2(double f) {
        return Math.log(f) / a.LN2;
    }

    public static final float log2(float f) {
        return (float)(Math.log(f) / a.LN2);
    }

    public static int roundToInt(double f) {
        if(Double.isNaN(f)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        if(f > 2147483647.0) {
            return 0x7FFFFFFF;
        }
        return f < -2147483648.0 ? 0x80000000 : ((int)Math.round(f));
    }

    public static int roundToInt(float f) {
        if(Float.isNaN(f)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(f);
    }

    public static long roundToLong(double f) {
        if(Double.isNaN(f)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(f);
    }

    public static long roundToLong(float f) {
        return d.roundToLong(f);
    }

    public static final double truncate(double f) {
        if(!Double.isNaN(f) && !Double.isInfinite(f)) {
            return f > 0.0 ? Math.floor(f) : Math.ceil(f);
        }
        return f;
    }

    public static final float truncate(float f) {
        if(!Float.isNaN(f) && !Float.isInfinite(f)) {
            return f > 0.0f ? ((float)Math.floor(f)) : ((float)Math.ceil(f));
        }
        return f;
    }
}

