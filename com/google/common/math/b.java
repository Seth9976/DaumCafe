package com.google.common.math;

import com.bumptech.glide.h;
import com.google.common.base.j0;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.Iterator;
import kotlin.jvm.internal.z;

public abstract class b {
    public static final double a;
    public static final double[] b;

    static {
        b.a = 0.693147;
        b.b = new double[]{1.0, 20922789888000.0, 2.631308E+35, 1.241392E+61, 1.268869E+89, 7.156946E+118, 9.916779E+149, 1.974507E+182, 3.856205E+215, 5.550294E+249, 4.714724E+284};
    }

    public static double a(double f, RoundingMode roundingMode0) {
        if(z.isFinite(f)) {
            switch(a.a[roundingMode0.ordinal()]) {
                case 1: {
                    h.t(b.isMathematicalInteger(f));
                    return f;
                }
                case 2: {
                    return f >= 0.0 || b.isMathematicalInteger(f) ? f : ((double)(((long)f) - 1L));
                }
                case 3: {
                    return f <= 0.0 || b.isMathematicalInteger(f) ? f : ((double)(((long)f) + 1L));
                }
                case 4: {
                    return f;
                }
                case 5: {
                    if(b.isMathematicalInteger(f)) {
                        return f;
                    }
                    return f > 0.0 ? ((double)(((long)f) + 1L)) : ((double)(((long)f) - 1L));
                }
                case 6: {
                    return Math.rint(f);
                }
                case 7: {
                    double f1 = Math.rint(f);
                    return Math.abs(f - f1) == 0.5 ? Math.copySign(0.5, f) + f : f1;
                }
                case 8: {
                    double f2 = Math.rint(f);
                    return Math.abs(f - f2) == 0.5 ? f : f2;
                }
                default: {
                    throw new AssertionError();
                }
            }
        }
        throw new ArithmeticException("input is infinite or NaN");
    }

    public static double factorial(int v) {
        h.p(v, "n");
        if(v > 170) {
            return Infinity;
        }
        int v1 = (v & -16) + 1;
        double f = 1.0;
        while(v1 <= v) {
            f *= (double)v1;
            ++v1;
        }
        return f * b.b[v >> 4];
    }

    public static int fuzzyCompare(double f, double f1, double f2) {
        if(b.fuzzyEquals(f, f1, f2)) {
            return 0;
        }
        if(f < f1) {
            return -1;
        }
        return f > f1 ? 1 : com.google.common.primitives.a.compare(Double.isNaN(f), Double.isNaN(f1));
    }

    public static boolean fuzzyEquals(double f, double f1, double f2) {
        if(f2 < 0.0) {
            throw new IllegalArgumentException("tolerance (" + f2 + ") must be >= 0");
        }
        return Math.copySign(f - f1, 1.0) <= f2 || f == f1 || Double.isNaN(f) && Double.isNaN(f1);
    }

    public static boolean isMathematicalInteger(double f) {
        return z.isFinite(f) && (f == 0.0 || 52 - Long.numberOfTrailingZeros(z.s(f)) <= Math.getExponent(f));
    }

    public static boolean isPowerOfTwo(double f) {
        if(Double.compare(f, 0.0) > 0 && z.isFinite(f)) {
            long v = z.s(f);
            return (v & v - 1L) == 0L;
        }
        return false;
    }

    public static double log2(double f) {
        return Math.log(f) / b.a;
    }

    public static int log2(double f, RoundingMode roundingMode0) {
        int v = 0;
        j0.checkArgument(Double.compare(f, 0.0) > 0 && z.isFinite(f), "x must be positive and finite");
        int v1 = Math.getExponent(f);
        if(Math.getExponent(f) >= 0xFFFFFC02) {
            switch(a.a[roundingMode0.ordinal()]) {
                case 1: {
                    h.t(b.isPowerOfTwo(f));
                    break;
                }
                case 2: {
                    break;
                }
                case 3: {
                    return !b.isPowerOfTwo(f) == 0 ? v1 : v1 + 1;
                }
                case 4: {
                    if(v1 < 0) {
                        v = 1;
                    }
                    return (v & !b.isPowerOfTwo(f)) == 0 ? v1 : v1 + 1;
                }
                case 5: {
                    if(v1 >= 0) {
                        v = 1;
                    }
                    return (v & !b.isPowerOfTwo(f)) == 0 ? v1 : v1 + 1;
                }
                case 6: 
                case 7: 
                case 8: {
                    double f1 = Double.longBitsToDouble(Double.doubleToRawLongBits(f) & 0xFFFFFFFFFFFFFL | 0x3FF0000000000000L);
                    return f1 * f1 > 2.0 ? v1 + 1 : v1;
                }
                default: {
                    throw new AssertionError();
                }
            }
            return v1;
        }
        return b.log2(f * 4503599627370496.0, roundingMode0) - 52;
    }

    @Deprecated
    public static double mean(Iterable iterable0) {
        return b.mean(iterable0.iterator());
    }

    @Deprecated
    public static double mean(Iterator iterator0) {
        j0.checkArgument(iterator0.hasNext(), "Cannot take mean of 0 values");
        Object object0 = iterator0.next();
        double f = ((Number)object0).doubleValue();
        j0.checkArgument(z.isFinite(f));
        long v = 1L;
        while(iterator0.hasNext()) {
            Object object1 = iterator0.next();
            double f1 = ((Number)object1).doubleValue();
            j0.checkArgument(z.isFinite(f1));
            ++v;
            f += (f1 - f) / ((double)v);
        }
        return f;
    }

    @Deprecated
    public static double mean(double[] arr_f) {
        j0.checkArgument(arr_f.length > 0, "Cannot take mean of 0 values");
        double f = arr_f[0];
        j0.checkArgument(z.isFinite(f));
        long v1 = 1L;
        for(int v = 1; v < arr_f.length; ++v) {
            j0.checkArgument(z.isFinite(arr_f[v]));
            ++v1;
            f += (arr_f[v] - f) / ((double)v1);
        }
        return f;
    }

    @Deprecated
    public static double mean(int[] arr_v) {
        j0.checkArgument(arr_v.length > 0, "Cannot take mean of 0 values");
        long v1 = 0L;
        for(int v = 0; v < arr_v.length; ++v) {
            v1 += (long)arr_v[v];
        }
        return ((double)v1) / ((double)arr_v.length);
    }

    @Deprecated
    public static double mean(long[] arr_v) {
        j0.checkArgument(arr_v.length > 0, "Cannot take mean of 0 values");
        double f = (double)arr_v[0];
        long v1 = 1L;
        for(int v = 1; v < arr_v.length; ++v) {
            ++v1;
            f += (((double)arr_v[v]) - f) / ((double)v1);
        }
        return f;
    }

    public static BigInteger roundToBigInteger(double f, RoundingMode roundingMode0) {
        double f1 = b.a(f, roundingMode0);
        int v = 0;
        int v1 = Double.compare(-9223372036854776000.0 - f1, 1.0) >= 0 ? 0 : 1;
        if(f1 < 9223372036854776000.0) {
            v = 1;
        }
        if((v1 & v) != 0) {
            return BigInteger.valueOf(((long)f1));
        }
        BigInteger bigInteger0 = BigInteger.valueOf(z.s(f1)).shiftLeft(Math.getExponent(f1) - 52);
        return f1 < 0.0 ? bigInteger0.negate() : bigInteger0;
    }

    public static int roundToInt(double f, RoundingMode roundingMode0) {
        double f1 = b.a(f, roundingMode0);
        int v = 0;
        int v1 = Double.compare(f1, -2147483649.0) <= 0 ? 0 : 1;
        if(f1 < 2147483648.0) {
            v = 1;
        }
        h.m(((boolean)(v1 & v)), f, roundingMode0);
        return (int)f1;
    }

    public static long roundToLong(double f, RoundingMode roundingMode0) {
        double f1 = b.a(f, roundingMode0);
        int v = 0;
        int v1 = Double.compare(-9223372036854776000.0 - f1, 1.0) >= 0 ? 0 : 1;
        if(f1 < 9223372036854776000.0) {
            v = 1;
        }
        h.m(((boolean)(v1 & v)), f, roundingMode0);
        return (long)f1;
    }
}

