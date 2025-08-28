package com.google.common.primitives;

import com.google.common.base.j0;
import java.util.Arrays;
import java.util.Comparator;

public abstract class u {
    public static final byte MAX_POWER_OF_TWO = (byte)0x80;
    public static final byte MAX_VALUE = -1;

    public static byte checkedCast(long v) {
        j0.checkArgument(v >> 8 == 0L, "out of range: %s", v);
        return (byte)(((int)v));
    }

    public static int compare(byte b, byte b1) {
        return (b & 0xFF) - (b1 & 0xFF);
    }

    public static String join(String s, byte[] arr_b) {
        j0.checkNotNull(s);
        if(arr_b.length == 0) {
            return "";
        }
        StringBuilder stringBuilder0 = new StringBuilder((s.length() + 3) * arr_b.length);
        stringBuilder0.append(u.toInt(arr_b[0]));
        for(int v = 1; v < arr_b.length; ++v) {
            stringBuilder0.append(s);
            stringBuilder0.append(u.toString(arr_b[v]));
        }
        return stringBuilder0.toString();
    }

    public static Comparator lexicographicalComparator() {
        return t.a;
    }

    public static byte max(byte[] arr_b) {
        j0.checkArgument(arr_b.length > 0);
        int v1 = u.toInt(arr_b[0]);
        for(int v = 1; v < arr_b.length; ++v) {
            int v2 = u.toInt(arr_b[v]);
            if(v2 > v1) {
                v1 = v2;
            }
        }
        return (byte)v1;
    }

    public static byte min(byte[] arr_b) {
        j0.checkArgument(arr_b.length > 0);
        int v1 = u.toInt(arr_b[0]);
        for(int v = 1; v < arr_b.length; ++v) {
            int v2 = u.toInt(arr_b[v]);
            if(v2 < v1) {
                v1 = v2;
            }
        }
        return (byte)v1;
    }

    public static byte parseUnsignedByte(String s) {
        return u.parseUnsignedByte(s, 10);
    }

    public static byte parseUnsignedByte(String s, int v) {
        int v1 = Integer.parseInt(((String)j0.checkNotNull(s)), v);
        if(v1 >> 8 != 0) {
            throw new NumberFormatException("out of range: " + v1);
        }
        return (byte)v1;
    }

    public static byte saturatedCast(long v) {
        if(v > 0xFFL) {
            return -1;
        }
        return v >= 0L ? ((byte)(((int)v))) : 0;
    }

    public static void sort(byte[] arr_b) {
        j0.checkNotNull(arr_b);
        u.sort(arr_b, 0, arr_b.length);
    }

    public static void sort(byte[] arr_b, int v, int v1) {
        j0.checkNotNull(arr_b);
        j0.checkPositionIndexes(v, v1, arr_b.length);
        for(int v2 = v; v2 < v1; ++v2) {
            arr_b[v2] = (byte)(arr_b[v2] ^ 0x80);
        }
        Arrays.sort(arr_b, v, v1);
        while(v < v1) {
            arr_b[v] = (byte)(arr_b[v] ^ 0x80);
            ++v;
        }
    }

    public static void sortDescending(byte[] arr_b) {
        j0.checkNotNull(arr_b);
        u.sortDescending(arr_b, 0, arr_b.length);
    }

    public static void sortDescending(byte[] arr_b, int v, int v1) {
        j0.checkNotNull(arr_b);
        j0.checkPositionIndexes(v, v1, arr_b.length);
        for(int v2 = v; v2 < v1; ++v2) {
            arr_b[v2] = (byte)(arr_b[v2] ^ 0x7F);
        }
        Arrays.sort(arr_b, v, v1);
        while(v < v1) {
            arr_b[v] = (byte)(arr_b[v] ^ 0x7F);
            ++v;
        }
    }

    public static int toInt(byte b) [...] // Inlined contents

    public static String toString(byte b) {
        return u.toString(b, ((byte)10));
    }

    public static String toString(byte b, int v) {
        j0.checkArgument(v >= 2 && v <= 36, "radix (%s) must be between Character.MIN_RADIX and Character.MAX_RADIX", v);
        return Integer.toString(b & 0xFF, v);
    }
}

