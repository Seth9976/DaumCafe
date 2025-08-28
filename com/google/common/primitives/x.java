package com.google.common.primitives;

import com.google.common.base.j0;
import java.util.Arrays;
import java.util.Comparator;

public abstract class x {
    public static final long MAX_VALUE = -1L;

    public static int compare(long v, long v1) {
        return n.compare(v ^ 0x8000000000000000L, v1 ^ 0x8000000000000000L);
    }

    public static long decode(String s) {
        o o0 = o.a(s);
        try {
            return x.parseUnsignedLong(o0.a, o0.b);
        }
        catch(NumberFormatException numberFormatException0) {
            NumberFormatException numberFormatException1 = new NumberFormatException((s.length() == 0 ? new String("Error parsing value: ") : "Error parsing value: " + s));
            numberFormatException1.initCause(numberFormatException0);
            throw numberFormatException1;
        }
    }

    public static long divide(long v, long v1) {
        if(v1 < 0L) {
            return x.compare(v, v1) >= 0 ? 1L : 0L;
        }
        if(v >= 0L) {
            return v / v1;
        }
        int v2 = 1;
        long v3 = (v >>> 1) / v1 << 1;
        if(x.compare(v - v3 * v1, v1) < 0) {
            v2 = 0;
        }
        return v3 + ((long)v2);
    }

    public static String join(String s, long[] arr_v) {
        j0.checkNotNull(s);
        if(arr_v.length == 0) {
            return "";
        }
        StringBuilder stringBuilder0 = new StringBuilder(arr_v.length * 5);
        stringBuilder0.append(x.toString(arr_v[0]));
        for(int v = 1; v < arr_v.length; ++v) {
            stringBuilder0.append(s);
            stringBuilder0.append(x.toString(arr_v[v]));
        }
        return stringBuilder0.toString();
    }

    public static Comparator lexicographicalComparator() {
        return UnsignedLongs.LexicographicalComparator.INSTANCE;
    }

    public static long max(long[] arr_v) {
        j0.checkArgument(arr_v.length > 0);
        long v1 = arr_v[0] ^ 0x8000000000000000L;
        for(int v = 1; v < arr_v.length; ++v) {
            long v2 = arr_v[v] ^ 0x8000000000000000L;
            if(v2 > v1) {
                v1 = v2;
            }
        }
        return v1 ^ 0x8000000000000000L;
    }

    public static long min(long[] arr_v) {
        j0.checkArgument(arr_v.length > 0);
        long v1 = arr_v[0] ^ 0x8000000000000000L;
        for(int v = 1; v < arr_v.length; ++v) {
            long v2 = arr_v[v] ^ 0x8000000000000000L;
            if(v2 < v1) {
                v1 = v2;
            }
        }
        return v1 ^ 0x8000000000000000L;
    }

    public static long parseUnsignedLong(String s) {
        return x.parseUnsignedLong(s, 10);
    }

    public static long parseUnsignedLong(String s, int v) {
        j0.checkNotNull(s);
        if(s.length() == 0) {
            throw new NumberFormatException("empty string");
        }
        if(v < 2 || v > 36) {
            throw new NumberFormatException("illegal radix: " + v);
        }
        int v1 = w.c[v] - 1;
        long v3 = 0L;
        for(int v2 = 0; v2 < s.length(); ++v2) {
            int v4 = Character.digit(s.charAt(v2), v);
            if(v4 == -1) {
                throw new NumberFormatException(s);
            }
            if(v2 > v1) {
                if(v3 < 0L) {
                    throw new NumberFormatException((s.length() == 0 ? new String("Too large for unsigned long: ") : "Too large for unsigned long: " + s));
                }
                int v5 = Long.compare(v3, w.a[v]);
                if(v5 >= 0 && (v5 > 0 || v4 > w.b[v])) {
                    throw new NumberFormatException((s.length() == 0 ? new String("Too large for unsigned long: ") : "Too large for unsigned long: " + s));
                }
            }
            v3 = v3 * ((long)v) + ((long)v4);
        }
        return v3;
    }

    public static long remainder(long v, long v1) {
        if(v1 < 0L) {
            return x.compare(v, v1) >= 0 ? v - v1 : v;
        }
        if(v >= 0L) {
            return v % v1;
        }
        long v2 = v - ((v >>> 1) / v1 << 1) * v1;
        if(x.compare(v2, v1) < 0) {
            v1 = 0L;
        }
        return v2 - v1;
    }

    public static void sort(long[] arr_v) {
        j0.checkNotNull(arr_v);
        x.sort(arr_v, 0, arr_v.length);
    }

    public static void sort(long[] arr_v, int v, int v1) {
        j0.checkNotNull(arr_v);
        j0.checkPositionIndexes(v, v1, arr_v.length);
        for(int v2 = v; v2 < v1; ++v2) {
            arr_v[v2] ^= 0x8000000000000000L;
        }
        Arrays.sort(arr_v, v, v1);
        while(v < v1) {
            arr_v[v] ^= 0x8000000000000000L;
            ++v;
        }
    }

    public static void sortDescending(long[] arr_v) {
        j0.checkNotNull(arr_v);
        x.sortDescending(arr_v, 0, arr_v.length);
    }

    public static void sortDescending(long[] arr_v, int v, int v1) {
        j0.checkNotNull(arr_v);
        j0.checkPositionIndexes(v, v1, arr_v.length);
        for(int v2 = v; v2 < v1; ++v2) {
            arr_v[v2] ^= 0x7FFFFFFFFFFFFFFFL;
        }
        Arrays.sort(arr_v, v, v1);
        while(v < v1) {
            arr_v[v] ^= 0x7FFFFFFFFFFFFFFFL;
            ++v;
        }
    }

    public static String toString(long v) {
        return x.toString(v, 10);
    }

    public static String toString(long v, int v1) {
        j0.checkArgument(v1 >= 2 && v1 <= 36, "radix (%s) must be between Character.MIN_RADIX and Character.MAX_RADIX", v1);
        int v2 = Long.compare(v, 0L);
        if(v2 == 0) {
            return "0";
        }
        if(v2 > 0) {
            return Long.toString(v, v1);
        }
        int v3 = 0x40;
        char[] arr_c = new char[0x40];
        if((v1 & v1 - 1) == 0) {
            int v4 = Integer.numberOfTrailingZeros(v1);
            do {
                --v3;
                arr_c[v3] = Character.forDigit(((int)v) & v1 - 1, v1);
                v >>>= v4;
            }
            while(v != 0L);
            return new String(arr_c, v3, 0x40 - v3);
        }
        long v5 = (v1 & 1) == 0 ? (v >>> 1) / ((long)(v1 >>> 1)) : x.divide(v, v1);
        int v6 = 0x3F;
        arr_c[0x3F] = Character.forDigit(((int)(v - v5 * ((long)v1))), v1);
        while(v5 > 0L) {
            --v6;
            arr_c[v6] = Character.forDigit(((int)(v5 % ((long)v1))), v1);
            v5 /= (long)v1;
        }
        return new String(arr_c, v6, 0x40 - v6);
    }
}

