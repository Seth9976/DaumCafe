package com.google.common.primitives;

import com.google.common.base.j0;
import java.util.Arrays;
import java.util.Comparator;

public abstract class r {
    public static final byte MAX_POWER_OF_TWO = 0x40;

    public static byte checkedCast(long v) {
        j0.checkArgument(((long)(((byte)(((int)v))))) == v, "Out of range: %s", v);
        return (byte)(((int)v));
    }

    public static int compare(byte b, byte b1) {
        return b - b1;
    }

    public static String join(String s, byte[] arr_b) {
        j0.checkNotNull(s);
        if(arr_b.length == 0) {
            return "";
        }
        StringBuilder stringBuilder0 = new StringBuilder(arr_b.length * 5);
        stringBuilder0.append(((int)arr_b[0]));
        for(int v = 1; v < arr_b.length; ++v) {
            stringBuilder0.append(s);
            stringBuilder0.append(((int)arr_b[v]));
        }
        return stringBuilder0.toString();
    }

    public static Comparator lexicographicalComparator() {
        return SignedBytes.LexicographicalComparator.INSTANCE;
    }

    public static byte max(byte[] arr_b) {
        j0.checkArgument(arr_b.length > 0);
        byte b = arr_b[0];
        for(int v = 1; v < arr_b.length; ++v) {
            byte b1 = arr_b[v];
            if(b1 > b) {
                b = b1;
            }
        }
        return b;
    }

    public static byte min(byte[] arr_b) {
        j0.checkArgument(arr_b.length > 0);
        byte b = arr_b[0];
        for(int v = 1; v < arr_b.length; ++v) {
            byte b1 = arr_b[v];
            if(b1 < b) {
                b = b1;
            }
        }
        return b;
    }

    public static byte saturatedCast(long v) {
        if(v > 0x7FL) {
            return 0x7F;
        }
        return v < 0xFFFFFFFFFFFFFF80L ? 0xFFFFFF80 : ((byte)(((int)v)));
    }

    public static void sortDescending(byte[] arr_b) {
        j0.checkNotNull(arr_b);
        r.sortDescending(arr_b, 0, arr_b.length);
    }

    public static void sortDescending(byte[] arr_b, int v, int v1) {
        j0.checkNotNull(arr_b);
        j0.checkPositionIndexes(v, v1, arr_b.length);
        Arrays.sort(arr_b, v, v1);
        b.reverse(arr_b, v, v1);
    }
}

