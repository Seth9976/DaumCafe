package com.google.common.primitives;

import com.google.common.base.j0;
import java.util.Arrays;
import java.util.Comparator;

public abstract class v {
    public static int checkedCast(long v) {
        j0.checkArgument(v >> 0x20 == 0L, "out of range: %s", v);
        return (int)v;
    }

    public static int compare(int v, int v1) {
        return l.compare(v ^ 0x80000000, v1 ^ 0x80000000);
    }

    public static int decode(String s) {
        o o0 = o.a(s);
        try {
            return v.parseUnsignedInt(o0.a, o0.b);
        }
        catch(NumberFormatException numberFormatException0) {
            NumberFormatException numberFormatException1 = new NumberFormatException((s.length() == 0 ? new String("Error parsing value: ") : "Error parsing value: " + s));
            numberFormatException1.initCause(numberFormatException0);
            throw numberFormatException1;
        }
    }

    public static int divide(int v, int v1) {
        return (int)((((long)v) & 0xFFFFFFFFL) / (((long)v1) & 0xFFFFFFFFL));
    }

    public static String join(String s, int[] arr_v) {
        j0.checkNotNull(s);
        if(arr_v.length == 0) {
            return "";
        }
        StringBuilder stringBuilder0 = new StringBuilder(arr_v.length * 5);
        stringBuilder0.append(v.toString(arr_v[0]));
        for(int v = 1; v < arr_v.length; ++v) {
            stringBuilder0.append(s);
            stringBuilder0.append(v.toString(arr_v[v]));
        }
        return stringBuilder0.toString();
    }

    public static Comparator lexicographicalComparator() {
        return UnsignedInts.LexicographicalComparator.INSTANCE;
    }

    public static int max(int[] arr_v) {
        j0.checkArgument(arr_v.length > 0);
        int v1 = arr_v[0] ^ 0x80000000;
        for(int v = 1; v < arr_v.length; ++v) {
            int v2 = arr_v[v] ^ 0x80000000;
            if(v2 > v1) {
                v1 = v2;
            }
        }
        return v1 ^ 0x80000000;
    }

    public static int min(int[] arr_v) {
        j0.checkArgument(arr_v.length > 0);
        int v1 = arr_v[0] ^ 0x80000000;
        for(int v = 1; v < arr_v.length; ++v) {
            int v2 = arr_v[v] ^ 0x80000000;
            if(v2 < v1) {
                v1 = v2;
            }
        }
        return v1 ^ 0x80000000;
    }

    public static int parseUnsignedInt(String s) {
        return v.parseUnsignedInt(s, 10);
    }

    public static int parseUnsignedInt(String s, int v) {
        j0.checkNotNull(s);
        long v1 = Long.parseLong(s, v);
        if((0xFFFFFFFFL & v1) != v1) {
            throw new NumberFormatException("Input " + s + " in base " + v + " is not in the range of an unsigned integer");
        }
        return (int)v1;
    }

    public static int remainder(int v, int v1) {
        return (int)((((long)v) & 0xFFFFFFFFL) % (((long)v1) & 0xFFFFFFFFL));
    }

    public static int saturatedCast(long v) {
        if(v <= 0L) {
            return 0;
        }
        return v < 0x100000000L ? ((int)v) : -1;
    }

    public static void sort(int[] arr_v) {
        j0.checkNotNull(arr_v);
        v.sort(arr_v, 0, arr_v.length);
    }

    public static void sort(int[] arr_v, int v, int v1) {
        j0.checkNotNull(arr_v);
        j0.checkPositionIndexes(v, v1, arr_v.length);
        for(int v2 = v; v2 < v1; ++v2) {
            arr_v[v2] ^= 0x80000000;
        }
        Arrays.sort(arr_v, v, v1);
        while(v < v1) {
            arr_v[v] ^= 0x80000000;
            ++v;
        }
    }

    public static void sortDescending(int[] arr_v) {
        j0.checkNotNull(arr_v);
        v.sortDescending(arr_v, 0, arr_v.length);
    }

    public static void sortDescending(int[] arr_v, int v, int v1) {
        j0.checkNotNull(arr_v);
        j0.checkPositionIndexes(v, v1, arr_v.length);
        for(int v2 = v; v2 < v1; ++v2) {
            arr_v[v2] ^= 0x7FFFFFFF;
        }
        Arrays.sort(arr_v, v, v1);
        while(v < v1) {
            arr_v[v] ^= 0x7FFFFFFF;
            ++v;
        }
    }

    public static long toLong(int v) [...] // Inlined contents

    public static String toString(int v) {
        return v.toString(v, 10);
    }

    public static String toString(int v, int v1) {
        return Long.toString(((long)v) & 0xFFFFFFFFL, v1);
    }
}

