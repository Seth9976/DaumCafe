package com.google.common.math;

import com.bumptech.glide.h;
import com.google.common.base.j0;
import com.google.common.primitives.n;
import java.math.RoundingMode;
import kotlin.jvm.internal.z;

public abstract class k {
    public static final byte[] a;
    public static final long[] b;
    public static final long[] c;
    public static final long[] d;
    public static final int[] e;
    public static final int[] f;
    public static final long[][] g;

    static {
        k.a = new byte[]{19, 18, 18, 18, 18, 17, 17, 17, 16, 16, 16, 15, 15, 15, 15, 14, 14, 14, 13, 13, 13, 12, 12, 12, 12, 11, 11, 11, 10, 10, 10, 9, 9, 9, 9, 8, 8, 8, 7, 7, 7, 6, 6, 6, 6, 5, 5, 5, 4, 4, 4, 3, 3, 3, 3, 2, 2, 2, 1, 1, 1, 0, 0, 0};
        k.b = new long[]{1L, 10L, 100L, 1000L, 10000L, 100000L, 1000000L, 10000000L, 100000000L, 1000000000L, 10000000000L, 100000000000L, 1000000000000L, 10000000000000L, 100000000000000L, 1000000000000000L, 10000000000000000L, 100000000000000000L, 1000000000000000000L};
        k.c = new long[]{3L, 0x1FL, 316L, 0xC5AL, 0x7B86L, 0x4D343L, 0x3040A5L, 0x1E28678L, 0x12D940B6L, 3162277660L, 31622776601L, 0x49A0A4C700L, 0x2E0466FC608L, 0x1CC2C05DBC53L, 0x11F9B83A95B45L, 0xB3C13249D90BBL, 0x7058BF6E27A751L, 0x463777A4D8C892DL, 0x2BE2AAC7077D5BC3L};
        k.d = new long[]{1L, 1L, 2L, 6L, 24L, 120L, 720L, 5040L, 40320L, 0x58980L, 0x375F00L, 0x2611500L, 479001600L, 6227020800L, 0x144C3B2800L, 1307674368000L, 0x130777758000L, 355687428096000L, 6402373705728000L, 0x1B02B9306890000L, 2432902008176640000L};
        k.e = new int[]{0x7FFFFFFF, 0x7FFFFFFF, 0x7FFFFFFF, 3810779, 0x1DC79, 0x3F2F, 0x10F1, 0x6C5, 887, 534, 361, 0x109, 206, 0xA9, 0x8F, 0x7D, 0x6F, 101, 94, 88, 83, 0x4F, 76, 74, 72, 70, 69, 68, 67, 67, 66, 66, 66, 66};
        k.f = new int[]{0x7FFFFFFF, 0x7FFFFFFF, 0x7FFFFFFF, 0x285146, 0x150EB, 0x2DCC, 0xC92, 0x521, 684, 419, 0x11F, 0xD6, 0xA9, 0x8B, 0x77, 105, 0x5F, 87, 81, 76, 73, 70, 68, 66, 0x40, 0x3F, 62, 62, 61, 61, 61};
        k.g = new long[][]{new long[]{0x473F6L, 0x1C1111ACD0B9428L}, new long[]{0x34C91838L, 0xA10AD7D5C6610C1L, 0x318A8C12CE9C70E7L}, new long[]{0x3FC6E038E0L, 15L, 7363882082L, 992620450144556L}, new long[]{0x2B5343FD6A30L, 2L, 2570940L, 211991001L, 0xDF8286CCL}, new long[]{0x1C6B470864F682L, 2L, 4130806001517L, 0x2142E2E3F22DE5CL, 0x297105B6B7B29DDL, 0x370EB221A5F176DDL}, new long[]{0x81F23F390AFFE88L, 2L, 123635709730000L, 9233062284813009L, 0x9BBC940C751630L, 0xA90404784BFCB4DL, 0x1189B3F265C2B0C7L}, new long[]{0x7FFFFFFFFFFFFFFFL, 2L, 325L, 0x249FL, 0x6E12L, 0x6E0D7L, 9780504L, 0x6B0191FEL}};
    }

    public static long binomial(int v, int v1) {
        long v11;
        h.p(v, "n");
        h.p(v1, "k");
        j0.checkArgument(v1 <= v, "k (%s) > n (%s)", v1, v);
        if(v1 > v >> 1) {
            v1 = v - v1;
        }
        int v2 = 2;
        switch(v1) {
            case 0: {
                return 1L;
            }
            case 1: {
                return (long)v;
            }
            default: {
                if(v < 21) {
                    return k.d[v] / (k.d[v1] * k.d[v - v1]);
                }
                if(v1 < 34 && v <= k.e[v1]) {
                    if(v1 < 0x1F && v <= k.f[v1]) {
                        int v3 = v - 1;
                        long v4 = (long)v;
                        while(v2 <= v1) {
                            v4 = v4 * ((long)v3) / ((long)v2);
                            --v3;
                            ++v2;
                        }
                        return v4;
                    }
                    long v5 = (long)v;
                    int v6 = k.log2(v5, RoundingMode.CEILING);
                    int v7 = v - 1;
                    int v8 = v6;
                    long v9 = 1L;
                    long v10 = 1L;
                    while(v2 <= v1) {
                        v8 += v6;
                        if(v8 < 0x3F) {
                            v5 *= (long)v7;
                            v10 *= (long)v2;
                        }
                        else {
                            if(v9 == 1L) {
                                v11 = v5 / v10;
                            }
                            else {
                                long v12 = k.gcd(v9, v10);
                                v11 = v5 / (v10 / v12) * (v9 / v12);
                            }
                            v9 = v11;
                            v5 = (long)v7;
                            v10 = (long)v2;
                            v8 = v6;
                        }
                        ++v2;
                        --v7;
                    }
                    if(v9 == 1L) {
                        return v5 / v10;
                    }
                    long v13 = k.gcd(v9, v10);
                    return v5 / (v10 / v13) * (v9 / v13);
                }
                return 0x7FFFFFFFFFFFFFFFL;
            }
        }
    }

    public static long ceilingPowerOfTwo(long v) {
        h.s(v);
        if(v > 0x4000000000000000L) {
            throw new ArithmeticException("ceilingPowerOfTwo(" + v + ") is not representable as a long");
        }
        return 1L << -Long.numberOfLeadingZeros(v - 1L);
    }

    public static long checkedAdd(long v, long v1) {
        long v2 = v + v1;
        int v3 = 0;
        int v4 = Long.compare(v ^ v1, 0L) >= 0 ? 0 : 1;
        if((v ^ v2) >= 0L) {
            v3 = 1;
        }
        h.o(((boolean)(v4 | v3)), "checkedAdd", v, v1);
        return v2;
    }

    public static long checkedMultiply(long v, long v1) {
        int v2 = Long.numberOfLeadingZeros(~v1) + (Long.numberOfLeadingZeros(v1) + (Long.numberOfLeadingZeros(~v) + Long.numberOfLeadingZeros(v)));
        if(v2 > 65) {
            return v * v1;
        }
        h.o(v2 >= 0x40, "checkedMultiply", v, v1);
        int v3 = Long.compare(v, 0L);
        h.o(((boolean)((v3 < 0 ? 0 : 1) | (v1 == 0x8000000000000000L ? 0 : 1))), "checkedMultiply", v, v1);
        long v4 = v * v1;
        h.o(v3 == 0 || v4 / v == v1, "checkedMultiply", v, v1);
        return v4;
    }

    public static long checkedPow(long v, int v1) {
        h.p(v1, "exponent");
        long v2 = 1L;
        if(((Long.compare(v, -2L) < 0 ? 0 : 1) & (v > 2L ? 0 : 1)) != 0) {
            if(((int)v) != -2) {
                switch(((int)v)) {
                    case -1: {
                        return (v1 & 1) == 0 ? 1L : -1L;
                    }
                    case 0: {
                        return v1 == 0 ? 1L : 0L;
                    }
                    case 1: {
                        return 1L;
                    }
                    default: {
                        if(((int)v) != 2) {
                            throw new AssertionError();
                        }
                        h.o(v1 < 0x3F, "checkedPow", v, ((long)v1));
                        return 1L << v1;
                    }
                }
            }
            h.o(v1 < 0x40, "checkedPow", v, ((long)v1));
            return (v1 & 1) == 0 ? 1L << v1 : -1L << v1;
        }
        long v3 = v;
        int v4 = v1;
        while(true) {
            switch(v4) {
                case 0: {
                    return v2;
                }
                case 1: {
                    return k.checkedMultiply(v2, v3);
                label_20:
                    if((v4 & 1) != 0) {
                        v2 = k.checkedMultiply(v2, v3);
                    }
                    if(v4 >> 1 > 0) {
                        h.o(-3037000499L <= v3 && v3 <= 3037000499L, "checkedPow", v3, ((long)(v4 >> 1)));
                        v3 *= v3;
                    }
                    v4 >>= 1;
                    break;
                }
                default: {
                    goto label_20;
                }
            }
        }
    }

    public static long checkedSubtract(long v, long v1) {
        long v2 = v - v1;
        int v3 = 0;
        int v4 = Long.compare(v ^ v1, 0L) < 0 ? 0 : 1;
        if((v ^ v2) >= 0L) {
            v3 = 1;
        }
        h.o(((boolean)(v4 | v3)), "checkedSubtract", v, v1);
        return v2;
    }

    public static long divide(long v, long v1, RoundingMode roundingMode0) {
        j0.checkNotNull(roundingMode0);
        long v2 = v / v1;
        long v3 = v - v1 * v2;
        if(Long.compare(v3, 0L) == 0) {
            return v2;
        }
        int v4 = ((int)((v ^ v1) >> 0x3F)) | 1;
        switch(j.a[roundingMode0.ordinal()]) {
            case 1: {
                h.t(false);
                break;
            }
            case 2: {
                break;
            }
            case 3: {
                return v4 >= 0 ? v2 : v2 + ((long)v4);
            }
            case 4: {
                return v2 + ((long)v4);
            }
            case 5: {
                return v4 <= 0 ? v2 : v2 + ((long)v4);
            }
            case 6: 
            case 7: 
            case 8: {
                long v5 = Math.abs(v3);
                int v6 = Long.compare(v5 - (Math.abs(v1) - v5), 0L);
                if(v6 == 0) {
                    return roundingMode0 != RoundingMode.HALF_UP && (roundingMode0 != RoundingMode.HALF_EVEN || (1L & v2) == 0L) ? v2 : v2 + ((long)v4);
                }
                return v6 <= 0 ? v2 : v2 + ((long)v4);
            }
            default: {
                throw new AssertionError();
            }
        }
        return v2;
    }

    public static long factorial(int v) {
        h.p(v, "n");
        return v >= 21 ? 0x7FFFFFFFFFFFFFFFL : k.d[v];
    }

    public static long floorPowerOfTwo(long v) {
        h.s(v);
        return 1L << 0x3F - Long.numberOfLeadingZeros(v);
    }

    public static long gcd(long v, long v1) {
        h.q(v, "a");
        h.q(v1, "b");
        if(v == 0L) {
            return v1;
        }
        if(v1 == 0L) {
            return v;
        }
        int v2 = Long.numberOfTrailingZeros(v);
        long v3 = v >> v2;
        int v4 = Long.numberOfTrailingZeros(v1);
        long v5 = v1 >> v4;
        while(v3 != v5) {
            long v6 = v3 - v5;
            long v7 = v6 >> 0x3F & v6;
            long v8 = v6 - v7 - v7;
            v5 += v7;
            v3 = v8 >> Long.numberOfTrailingZeros(v8);
        }
        return v3 << Math.min(v2, v4);
    }

    public static boolean isPowerOfTwo(long v) {
        int v1 = 0;
        int v2 = Long.compare(v, 0L) <= 0 ? 0 : 1;
        if((v & v - 1L) == 0L) {
            v1 = 1;
        }
        return v2 & v1;
    }

    public static boolean isPrime(long v) {
        if(Long.compare(v, 2L) < 0) {
            h.q(v, "n");
            return false;
        }
        if(Long.compare(v, 66L) < 0) {
            return (0xA08228828228A2BL >> ((int)v) - 2 & 1L) != 0L;
        }
        if((1 << ((int)(v % 30L)) & 0xDF75D77D) != 0) {
            return false;
        }
        if(v % 7L != 0L && v % 11L != 0L && v % 13L != 0L) {
            if(v < 289L) {
                return true;
            }
            long[][] arr2_v = k.g;
            for(int v1 = 0; v1 < 7; ++v1) {
                long[] arr_v = arr2_v[v1];
                if(v <= arr_v[0]) {
                    for(int v2 = 1; v2 < arr_v.length; ++v2) {
                        if(!LongMath.MillerRabinTester.test(arr_v[v2], v)) {
                            return false;
                        }
                    }
                    return true;
                }
            }
            throw new AssertionError();
        }
        return false;
    }

    public static int log10(long v, RoundingMode roundingMode0) {
        h.s(v);
        int v1 = k.a[Long.numberOfLeadingZeros(v)];
        int v2 = v1 - ((int)(v - k.b[v1] >>> 0x3F));
        long v3 = k.b[v2];
        switch(j.a[roundingMode0.ordinal()]) {
            case 1: {
                h.t(v == v3);
                break;
            }
            case 2: 
            case 3: {
                break;
            }
            case 4: 
            case 5: {
                return ((int)(v3 - v >>> 0x3F)) + v2;
            }
            case 6: 
            case 7: 
            case 8: {
                return ((int)(k.c[v2] - v >>> 0x3F)) + v2;
            }
            default: {
                throw new AssertionError();
            }
        }
        return v2;
    }

    public static int log2(long v, RoundingMode roundingMode0) {
        h.s(v);
        switch(j.a[roundingMode0.ordinal()]) {
            case 1: {
                h.t(k.isPowerOfTwo(v));
                break;
            }
            case 2: 
            case 3: {
                break;
            }
            case 4: 
            case 5: {
                return 0x40 - Long.numberOfLeadingZeros(v - 1L);
            }
            case 6: 
            case 7: 
            case 8: {
                int v1 = Long.numberOfLeadingZeros(v);
                return ((int)((0xB504F333F9DE6484L >>> v1) - v >>> 0x3F)) + (0x3F - v1);
            }
            default: {
                throw new AssertionError("impossible");
            }
        }
        return 0x3F - Long.numberOfLeadingZeros(v);
    }

    public static long mean(long v, long v1) {
        return (v & v1) + ((v ^ v1) >> 1);
    }

    public static int mod(long v, int v1) {
        return (int)k.mod(v, v1);
    }

    public static long mod(long v, long v1) {
        if(v1 <= 0L) {
            throw new ArithmeticException("Modulus must be positive");
        }
        long v2 = v % v1;
        return v2 >= 0L ? v2 : v2 + v1;
    }

    public static long pow(long v, int v1) {
        h.p(v1, "exponent");
        if(Long.compare(-2L, v) <= 0 && v <= 2L) {
            if(((int)v) != -2) {
                switch(((int)v)) {
                    case -1: {
                        return (v1 & 1) == 0 ? 1L : -1L;
                    }
                    case 0: {
                        return v1 == 0 ? 1L : 0L;
                    }
                    case 1: {
                        return 1L;
                    }
                    default: {
                        if(((int)v) != 2) {
                            throw new AssertionError();
                        }
                        return v1 >= 0x40 ? 0L : 1L << v1;
                    }
                }
            }
            if(v1 < 0x40) {
                return (v1 & 1) == 0 ? 1L << v1 : -(1L << v1);
            }
            return 0L;
        }
        long v2 = 1L;
        while(true) {
            switch(v1) {
                case 0: {
                    return v2;
                }
                case 1: {
                    return v2 * v;
                }
                default: {
                    v2 *= ((v1 & 1) == 0 ? 1L : v);
                    v *= v;
                    v1 >>= 1;
                    break;
                }
            }
        }
    }

    public static double roundToDouble(long v, RoundingMode roundingMode0) {
        long v3;
        double f1;
        double f = (double)v;
        long v1 = (long)f;
        int v2 = v1 == 0x7FFFFFFFFFFFFFFFL ? -1 : n.compare(v, v1);
        int[] arr_v = j.a;
        switch(arr_v[roundingMode0.ordinal()]) {
            case 1: {
                h.t(v2 == 0);
                return f;
            }
            case 2: {
                if(v >= 0L) {
                    return v2 >= 0 ? f : -Math.nextUp(-f);
                }
                return v2 <= 0 ? f : Math.nextUp(f);
            }
            case 3: {
                return v2 >= 0 ? f : -Math.nextUp(-f);
            }
            case 4: {
                if(v >= 0L) {
                    return v2 <= 0 ? f : Math.nextUp(f);
                }
                return v2 >= 0 ? f : -Math.nextUp(-f);
            }
            case 5: {
                return v2 <= 0 ? f : Math.nextUp(f);
            }
            case 6: 
            case 7: 
            case 8: {
                if(v2 >= 0) {
                    f1 = Math.nextUp(f);
                    v3 = (long)Math.ceil(f1);
                }
                else {
                    double f2 = Math.nextUp(-f);
                    long v4 = v1;
                    v1 = (long)Math.floor(-f2);
                    f1 = f;
                    f = -f2;
                    v3 = v4;
                }
                int v5 = n.compare(v - v1, (Long.compare(v3, 0x7FFFFFFFFFFFFFFFL) == 0 ? v3 - v + 1L : v3 - v));
                if(v5 < 0) {
                    return f;
                }
                if(v5 > 0) {
                    return f1;
                }
                switch(arr_v[roundingMode0.ordinal()]) {
                    case 6: {
                        return v >= 0L ? f : f1;
                    }
                    case 7: {
                        return v < 0L ? f : f1;
                    }
                    case 8: {
                        return (z.s(f) & 1L) == 0L ? f : f1;
                    }
                    default: {
                        throw new AssertionError("impossible");
                    }
                }
            }
            default: {
                throw new AssertionError("impossible");
            }
        }
    }

    public static long saturatedAdd(long v, long v1) {
        long v2 = v + v1;
        int v3 = 0;
        int v4 = Long.compare(v1 ^ v, 0L) >= 0 ? 0 : 1;
        if((v ^ v2) >= 0L) {
            v3 = 1;
        }
        return (v4 | v3) == 0 ? (v2 >>> 0x3F ^ 1L) + 0x7FFFFFFFFFFFFFFFL : v2;
    }

    public static long saturatedMultiply(long v, long v1) {
        int v2 = Long.numberOfLeadingZeros(~v1) + (Long.numberOfLeadingZeros(v1) + (Long.numberOfLeadingZeros(~v) + Long.numberOfLeadingZeros(v)));
        if(v2 > 65) {
            return v * v1;
        }
        long v3 = ((v ^ v1) >>> 0x3F) + 0x7FFFFFFFFFFFFFFFL;
        int v4 = 0;
        int v5 = Long.compare(v, 0L);
        if(v1 == 0x8000000000000000L) {
            v4 = 1;
        }
        if(((v2 >= 0x40 ? 0 : 1) | v4 & (v5 >= 0 ? 0 : 1)) != 0) {
            return v3;
        }
        long v6 = v * v1;
        return v5 == 0 || v6 / v == v1 ? v6 : v3;
    }

    public static long saturatedPow(long v, int v1) {
        h.p(v1, "exponent");
        long v2 = 1L;
        if(((Long.compare(v, -2L) < 0 ? 0 : 1) & (v > 2L ? 0 : 1)) != 0) {
            if(((int)v) != -2) {
                switch(((int)v)) {
                    case -1: {
                        return (v1 & 1) == 0 ? 1L : -1L;
                    }
                    case 0: {
                        return v1 == 0 ? 1L : 0L;
                    }
                    case 1: {
                        return 1L;
                    }
                    default: {
                        if(((int)v) != 2) {
                            throw new AssertionError();
                        }
                        return v1 < 0x3F ? 1L << v1 : 0x7FFFFFFFFFFFFFFFL;
                    }
                }
            }
            if(v1 >= 0x40) {
                return ((long)(v1 & 1)) + 0x7FFFFFFFFFFFFFFFL;
            }
            return (v1 & 1) == 0 ? 1L << v1 : -1L << v1;
        }
        long v3 = (v >>> 0x3F & ((long)(v1 & 1))) + 0x7FFFFFFFFFFFFFFFL;
        while(true) {
            switch(v1) {
                case 0: {
                    return v2;
                }
                case 1: {
                    return k.saturatedMultiply(v2, v);
                label_19:
                    if((v1 & 1) != 0) {
                        v2 = k.saturatedMultiply(v2, v);
                    }
                    v1 >>= 1;
                    if(v1 <= 0) {
                        break;
                    }
                    if(((-3037000499L <= v ? 0 : 1) | (v <= 3037000499L ? 0 : 1)) != 0) {
                        return v3;
                    }
                    v *= v;
                    break;
                }
                default: {
                    goto label_19;
                }
            }
        }
    }

    public static long saturatedSubtract(long v, long v1) {
        long v2 = v - v1;
        int v3 = 0;
        int v4 = Long.compare(v1 ^ v, 0L) < 0 ? 0 : 1;
        if((v ^ v2) >= 0L) {
            v3 = 1;
        }
        return (v4 | v3) == 0 ? (v2 >>> 0x3F ^ 1L) + 0x7FFFFFFFFFFFFFFFL : v2;
    }

    public static long sqrt(long v, RoundingMode roundingMode0) {
        h.q(v, "x");
        if(((long)(((int)v))) == v) {
            return (long)d.sqrt(((int)v), roundingMode0);
        }
        long v1 = (long)Math.sqrt(v);
        long v2 = v1 * v1;
        int v3 = 0;
        switch(j.a[roundingMode0.ordinal()]) {
            case 1: {
                if(v2 == v) {
                    v3 = 1;
                }
                h.t(((boolean)v3));
                return v1;
            }
            case 2: 
            case 3: {
                return v >= v2 ? v1 : v1 - 1L;
            }
            case 4: 
            case 5: {
                return v <= v2 ? v1 : v1 + 1L;
            }
            case 6: 
            case 7: 
            case 8: {
                if(v < v2) {
                    v3 = 1;
                }
                long v4 = v1 - ((long)v3);
                return v4 + ((long)(((int)(v4 * v4 + v4 - v >>> 0x3F))));
            }
            default: {
                throw new AssertionError();
            }
        }
    }
}

