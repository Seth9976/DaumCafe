package com.google.common.primitives;

import com.google.common.base.N;
import com.google.common.base.j0;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public abstract class l {
    public static final int BYTES = 4;
    public static final int MAX_POWER_OF_TWO = 0x40000000;

    public static int a(int[] arr_v, int v, int v1, int v2) {
        while(v1 < v2) {
            if(arr_v[v1] == v) {
                return v1;
            }
            ++v1;
        }
        return -1;
    }

    public static List asList(int[] arr_v) {
        return arr_v.length == 0 ? Collections.emptyList() : new Ints.IntArrayAsList(arr_v);
    }

    public static int checkedCast(long v) {
        j0.checkArgument(((long)(((int)v))) == v, "Out of range: %s", v);
        return (int)v;
    }

    public static int compare(int v, int v1) {
        if(v < v1) {
            return -1;
        }
        return v <= v1 ? 0 : 1;
    }

    public static int[] concat(int[][] arr2_v) {
        int v1 = 0;
        for(int v = 0; v < arr2_v.length; ++v) {
            v1 += arr2_v[v].length;
        }
        int[] arr_v = new int[v1];
        int v3 = 0;
        for(int v2 = 0; v2 < arr2_v.length; ++v2) {
            int[] arr_v1 = arr2_v[v2];
            System.arraycopy(arr_v1, 0, arr_v, v3, arr_v1.length);
            v3 += arr_v1.length;
        }
        return arr_v;
    }

    public static int constrainToRange(int v, int v1, int v2) {
        j0.checkArgument(v1 <= v2, "min (%s) must be less than or equal to max (%s)", v1, v2);
        return Math.min(Math.max(v, v1), v2);
    }

    public static boolean contains(int[] arr_v, int v) {
        for(int v1 = 0; v1 < arr_v.length; ++v1) {
            if(arr_v[v1] == v) {
                return true;
            }
        }
        return false;
    }

    public static int[] ensureCapacity(int[] arr_v, int v, int v1) {
        boolean z = false;
        j0.checkArgument(v >= 0, "Invalid minLength: %s", v);
        if(v1 >= 0) {
            z = true;
        }
        j0.checkArgument(z, "Invalid padding: %s", v1);
        return arr_v.length >= v ? arr_v : Arrays.copyOf(arr_v, v + v1);
    }

    public static int fromByteArray(byte[] arr_b) {
        j0.checkArgument(arr_b.length >= 4, "array too small: %s < %s", arr_b.length, 4);
        return l.fromBytes(arr_b[0], arr_b[1], arr_b[2], arr_b[3]);
    }

    public static int fromBytes(byte b, byte b1, byte b2, byte b3) {
        return b << 24 | (b1 & 0xFF) << 16 | (b2 & 0xFF) << 8 | b3 & 0xFF;
    }

    public static int hashCode(int v) {
        return v;
    }

    public static int indexOf(int[] arr_v, int v) {
        return l.a(arr_v, v, 0, arr_v.length);
    }

    public static int indexOf(int[] arr_v, int[] arr_v1) {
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

    public static String join(String s, int[] arr_v) {
        j0.checkNotNull(s);
        if(arr_v.length == 0) {
            return "";
        }
        StringBuilder stringBuilder0 = new StringBuilder(arr_v.length * 5);
        stringBuilder0.append(arr_v[0]);
        for(int v = 1; v < arr_v.length; ++v) {
            stringBuilder0.append(s);
            stringBuilder0.append(arr_v[v]);
        }
        return stringBuilder0.toString();
    }

    public static int lastIndexOf(int[] arr_v, int v) {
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
        return Ints.LexicographicalComparator.INSTANCE;
    }

    public static int max(int[] arr_v) {
        j0.checkArgument(arr_v.length > 0);
        int v1 = arr_v[0];
        for(int v = 1; v < arr_v.length; ++v) {
            int v2 = arr_v[v];
            if(v2 > v1) {
                v1 = v2;
            }
        }
        return v1;
    }

    public static int min(int[] arr_v) {
        j0.checkArgument(arr_v.length > 0);
        int v1 = arr_v[0];
        for(int v = 1; v < arr_v.length; ++v) {
            int v2 = arr_v[v];
            if(v2 < v1) {
                v1 = v2;
            }
        }
        return v1;
    }

    public static void reverse(int[] arr_v) {
        j0.checkNotNull(arr_v);
        l.reverse(arr_v, 0, arr_v.length);
    }

    public static void reverse(int[] arr_v, int v, int v1) {
        j0.checkNotNull(arr_v);
        j0.checkPositionIndexes(v, v1, arr_v.length);
        for(int v2 = v1 - 1; v < v2; --v2) {
            int v3 = arr_v[v];
            arr_v[v] = arr_v[v2];
            arr_v[v2] = v3;
            ++v;
        }
    }

    public static int saturatedCast(long v) {
        if(v > 0x7FFFFFFFL) {
            return 0x7FFFFFFF;
        }
        return v >= 0xFFFFFFFF80000000L ? ((int)v) : 0x80000000;
    }

    public static void sortDescending(int[] arr_v) {
        j0.checkNotNull(arr_v);
        l.sortDescending(arr_v, 0, arr_v.length);
    }

    public static void sortDescending(int[] arr_v, int v, int v1) {
        j0.checkNotNull(arr_v);
        j0.checkPositionIndexes(v, v1, arr_v.length);
        Arrays.sort(arr_v, v, v1);
        l.reverse(arr_v, v, v1);
    }

    public static N stringConverter() {
        return Ints.IntConverter.INSTANCE;
    }

    public static int[] toArray(Collection collection0) {
        if(collection0 instanceof Ints.IntArrayAsList) {
            return ((Ints.IntArrayAsList)collection0).toIntArray();
        }
        Object[] arr_object = collection0.toArray();
        int[] arr_v = new int[arr_object.length];
        for(int v = 0; v < arr_object.length; ++v) {
            arr_v[v] = ((Number)j0.checkNotNull(arr_object[v])).intValue();
        }
        return arr_v;
    }

    public static byte[] toByteArray(int v) {
        return new byte[]{((byte)(v >> 24)), ((byte)(v >> 16)), ((byte)(v >> 8)), ((byte)v)};
    }

    public static Integer tryParse(String s) {
        return l.tryParse(s, 10);
    }

    public static Integer tryParse(String s, int v) {
        Long long0 = n.tryParse(s, v);
        return long0 == null || ((long)long0) != ((long)long0.intValue()) ? null : long0.intValue();
    }
}

