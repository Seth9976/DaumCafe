package com.google.common.primitives;

import com.google.common.base.N;
import com.google.common.base.j0;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public abstract class n {
    public static final int BYTES = 8;
    public static final long MAX_POWER_OF_TWO = 0x4000000000000000L;

    public static int a(long[] arr_v, long v, int v1, int v2) {
        while(v1 < v2) {
            if(arr_v[v1] == v) {
                return v1;
            }
            ++v1;
        }
        return -1;
    }

    public static List asList(long[] arr_v) {
        return arr_v.length == 0 ? Collections.emptyList() : new Longs.LongArrayAsList(arr_v);
    }

    public static int compare(long v, long v1) {
        int v2 = Long.compare(v, v1);
        if(v2 < 0) {
            return -1;
        }
        return v2 <= 0 ? 0 : 1;
    }

    public static long[] concat(long[][] arr2_v) {
        int v1 = 0;
        for(int v = 0; v < arr2_v.length; ++v) {
            v1 += arr2_v[v].length;
        }
        long[] arr_v = new long[v1];
        int v3 = 0;
        for(int v2 = 0; v2 < arr2_v.length; ++v2) {
            long[] arr_v1 = arr2_v[v2];
            System.arraycopy(arr_v1, 0, arr_v, v3, arr_v1.length);
            v3 += arr_v1.length;
        }
        return arr_v;
    }

    public static long constrainToRange(long v, long v1, long v2) {
        j0.checkArgument(v1 <= v2, "min (%s) must be less than or equal to max (%s)", v1, v2);
        return Math.min(Math.max(v, v1), v2);
    }

    public static boolean contains(long[] arr_v, long v) {
        for(int v1 = 0; v1 < arr_v.length; ++v1) {
            if(arr_v[v1] == v) {
                return true;
            }
        }
        return false;
    }

    public static long[] ensureCapacity(long[] arr_v, int v, int v1) {
        boolean z = false;
        j0.checkArgument(v >= 0, "Invalid minLength: %s", v);
        if(v1 >= 0) {
            z = true;
        }
        j0.checkArgument(z, "Invalid padding: %s", v1);
        return arr_v.length >= v ? arr_v : Arrays.copyOf(arr_v, v + v1);
    }

    public static long fromByteArray(byte[] arr_b) {
        j0.checkArgument(arr_b.length >= 8, "array too small: %s < %s", arr_b.length, 8);
        return n.fromBytes(arr_b[0], arr_b[1], arr_b[2], arr_b[3], arr_b[4], arr_b[5], arr_b[6], arr_b[7]);
    }

    public static long fromBytes(byte b, byte b1, byte b2, byte b3, byte b4, byte b5, byte b6, byte b7) {
        return (((long)b1) & 0xFFL) << 0x30 | (((long)b) & 0xFFL) << 56 | (((long)b2) & 0xFFL) << 40 | (((long)b3) & 0xFFL) << 0x20 | (((long)b4) & 0xFFL) << 24 | (((long)b5) & 0xFFL) << 16 | (((long)b6) & 0xFFL) << 8 | ((long)b7) & 0xFFL;
    }

    public static int hashCode(long v) {
        return (int)(v ^ v >>> 0x20);
    }

    public static int indexOf(long[] arr_v, long v) {
        return n.a(arr_v, v, 0, arr_v.length);
    }

    public static int indexOf(long[] arr_v, long[] arr_v1) {
        j0.checkNotNull(arr_v, "array");
        j0.checkNotNull(arr_v1, "target");
        if(arr_v1.length == 0) {
            return 0;
        }
        int v = 0;
    label_5:
        while(v < arr_v.length - arr_v1.length + 1) {
            int v1 = 0;
            while(v1 < arr_v1.length) {
                if(arr_v[v + v1] == arr_v1[v1]) {
                    ++v1;
                    continue;
                }
                ++v;
                continue label_5;
            }
            return v;
        }
        return -1;
    }

    public static String join(String s, long[] arr_v) {
        j0.checkNotNull(s);
        if(arr_v.length == 0) {
            return "";
        }
        StringBuilder stringBuilder0 = new StringBuilder(arr_v.length * 10);
        stringBuilder0.append(arr_v[0]);
        for(int v = 1; v < arr_v.length; ++v) {
            stringBuilder0.append(s);
            stringBuilder0.append(arr_v[v]);
        }
        return stringBuilder0.toString();
    }

    public static int lastIndexOf(long[] arr_v, long v) {
        int v1 = arr_v.length - 1;
        while(v1 >= 0) {
            if(arr_v[v1] != v) {
                --v1;
                continue;
            }
            return v1;
        }
        return -1;
    }

    public static Comparator lexicographicalComparator() {
        return Longs.LexicographicalComparator.INSTANCE;
    }

    public static long max(long[] arr_v) {
        j0.checkArgument(arr_v.length > 0);
        long v1 = arr_v[0];
        for(int v = 1; v < arr_v.length; ++v) {
            long v2 = arr_v[v];
            if(v2 > v1) {
                v1 = v2;
            }
        }
        return v1;
    }

    public static long min(long[] arr_v) {
        j0.checkArgument(arr_v.length > 0);
        long v1 = arr_v[0];
        for(int v = 1; v < arr_v.length; ++v) {
            long v2 = arr_v[v];
            if(v2 < v1) {
                v1 = v2;
            }
        }
        return v1;
    }

    public static void reverse(long[] arr_v) {
        j0.checkNotNull(arr_v);
        n.reverse(arr_v, 0, arr_v.length);
    }

    public static void reverse(long[] arr_v, int v, int v1) {
        j0.checkNotNull(arr_v);
        j0.checkPositionIndexes(v, v1, arr_v.length);
        for(int v2 = v1 - 1; v < v2; --v2) {
            long v3 = arr_v[v];
            arr_v[v] = arr_v[v2];
            arr_v[v2] = v3;
            ++v;
        }
    }

    public static void sortDescending(long[] arr_v) {
        j0.checkNotNull(arr_v);
        n.sortDescending(arr_v, 0, arr_v.length);
    }

    public static void sortDescending(long[] arr_v, int v, int v1) {
        j0.checkNotNull(arr_v);
        j0.checkPositionIndexes(v, v1, arr_v.length);
        Arrays.sort(arr_v, v, v1);
        n.reverse(arr_v, v, v1);
    }

    public static N stringConverter() {
        return Longs.LongConverter.INSTANCE;
    }

    public static long[] toArray(Collection collection0) {
        if(collection0 instanceof Longs.LongArrayAsList) {
            return ((Longs.LongArrayAsList)collection0).toLongArray();
        }
        Object[] arr_object = collection0.toArray();
        long[] arr_v = new long[arr_object.length];
        for(int v = 0; v < arr_object.length; ++v) {
            arr_v[v] = ((Number)j0.checkNotNull(arr_object[v])).longValue();
        }
        return arr_v;
    }

    public static byte[] toByteArray(long v) {
        byte[] arr_b = new byte[8];
        for(int v1 = 7; v1 >= 0; --v1) {
            arr_b[v1] = (byte)(((int)(0xFFL & v)));
            v >>= 8;
        }
        return arr_b;
    }

    public static Long tryParse(String s) {
        return n.tryParse(s, 10);
    }

    public static Long tryParse(String s, int v) {
        int v1 = 0;
        if(((String)j0.checkNotNull(s)).isEmpty()) {
            return null;
        }
        if(v < 2 || v > 36) {
            throw new IllegalArgumentException("radix must be between MIN_RADIX and MAX_RADIX but was " + v);
        }
        if(s.charAt(0) == 45) {
            v1 = 1;
        }
        if(v1 == s.length()) {
            return null;
        }
        int v2 = v1 + 1;
        int v3 = s.charAt(v1);
        int v4 = v3 < 0x80 ? m.a[v3] : -1;
        if(v4 >= 0 && v4 < v) {
            long v5 = (long)(-v4);
            while(v2 < s.length()) {
                int v6 = s.charAt(v2);
                int v7 = v6 < 0x80 ? m.a[v6] : -1;
                if(v7 >= 0 && v7 < v && v5 >= 0x8000000000000000L / ((long)v)) {
                    long v8 = v5 * ((long)v);
                    if(v8 < (((long)v7) ^ 0x8000000000000000L)) {
                        return null;
                    }
                    v5 = v8 - ((long)v7);
                    ++v2;
                    continue;
                }
                return null;
            }
            if(v1 != 0) {
                return v5;
            }
            return v5 == 0x8000000000000000L ? null : ((long)(-v5));
        }
        return null;
    }
}

