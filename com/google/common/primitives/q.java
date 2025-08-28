package com.google.common.primitives;

import com.google.common.base.N;
import com.google.common.base.j0;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public abstract class q {
    public static final int BYTES = 2;
    public static final short MAX_POWER_OF_TWO = 0x4000;

    public static int a(short[] arr_v, short v, int v1, int v2) {
        while(v1 < v2) {
            if(arr_v[v1] == v) {
                return v1;
            }
            ++v1;
        }
        return -1;
    }

    public static List asList(short[] arr_v) {
        return arr_v.length == 0 ? Collections.emptyList() : new Shorts.ShortArrayAsList(arr_v);
    }

    public static short checkedCast(long v) {
        j0.checkArgument(((long)(((short)(((int)v))))) == v, "Out of range: %s", v);
        return (short)(((int)v));
    }

    public static int compare(short v, short v1) {
        return v - v1;
    }

    public static short[] concat(short[][] arr2_v) {
        int v1 = 0;
        for(int v = 0; v < arr2_v.length; ++v) {
            v1 += arr2_v[v].length;
        }
        short[] arr_v = new short[v1];
        int v3 = 0;
        for(int v2 = 0; v2 < arr2_v.length; ++v2) {
            short[] arr_v1 = arr2_v[v2];
            System.arraycopy(arr_v1, 0, arr_v, v3, arr_v1.length);
            v3 += arr_v1.length;
        }
        return arr_v;
    }

    public static short constrainToRange(short v, short v1, short v2) {
        j0.checkArgument(v1 <= v2, "min (%s) must be less than or equal to max (%s)", ((int)v1), ((int)v2));
        if(v < v1) {
            return v1;
        }
        return v < v2 ? v : v2;
    }

    public static boolean contains(short[] arr_v, short v) {
        for(int v1 = 0; v1 < arr_v.length; ++v1) {
            if(arr_v[v1] == v) {
                return true;
            }
        }
        return false;
    }

    public static short[] ensureCapacity(short[] arr_v, int v, int v1) {
        boolean z = false;
        j0.checkArgument(v >= 0, "Invalid minLength: %s", v);
        if(v1 >= 0) {
            z = true;
        }
        j0.checkArgument(z, "Invalid padding: %s", v1);
        return arr_v.length >= v ? arr_v : Arrays.copyOf(arr_v, v + v1);
    }

    public static short fromByteArray(byte[] arr_b) {
        j0.checkArgument(arr_b.length >= 2, "array too small: %s < %s", arr_b.length, 2);
        return q.fromBytes(arr_b[0], arr_b[1]);
    }

    public static short fromBytes(byte b, byte b1) {
        return (short)(b << 8 | b1 & 0xFF);
    }

    public static int hashCode(short v) {
        return v;
    }

    public static int indexOf(short[] arr_v, short v) {
        return q.a(arr_v, v, 0, arr_v.length);
    }

    public static int indexOf(short[] arr_v, short[] arr_v1) {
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

    public static String join(String s, short[] arr_v) {
        j0.checkNotNull(s);
        if(arr_v.length == 0) {
            return "";
        }
        StringBuilder stringBuilder0 = new StringBuilder(arr_v.length * 6);
        stringBuilder0.append(((int)arr_v[0]));
        for(int v = 1; v < arr_v.length; ++v) {
            stringBuilder0.append(s);
            stringBuilder0.append(((int)arr_v[v]));
        }
        return stringBuilder0.toString();
    }

    public static int lastIndexOf(short[] arr_v, short v) {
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
        return Shorts.LexicographicalComparator.INSTANCE;
    }

    public static short max(short[] arr_v) {
        j0.checkArgument(arr_v.length > 0);
        short v1 = arr_v[0];
        for(int v = 1; v < arr_v.length; ++v) {
            short v2 = arr_v[v];
            if(v2 > v1) {
                v1 = v2;
            }
        }
        return v1;
    }

    public static short min(short[] arr_v) {
        j0.checkArgument(arr_v.length > 0);
        short v1 = arr_v[0];
        for(int v = 1; v < arr_v.length; ++v) {
            short v2 = arr_v[v];
            if(v2 < v1) {
                v1 = v2;
            }
        }
        return v1;
    }

    public static void reverse(short[] arr_v) {
        j0.checkNotNull(arr_v);
        q.reverse(arr_v, 0, arr_v.length);
    }

    public static void reverse(short[] arr_v, int v, int v1) {
        j0.checkNotNull(arr_v);
        j0.checkPositionIndexes(v, v1, arr_v.length);
        for(int v2 = v1 - 1; v < v2; --v2) {
            short v3 = arr_v[v];
            arr_v[v] = arr_v[v2];
            arr_v[v2] = v3;
            ++v;
        }
    }

    public static short saturatedCast(long v) {
        if(v > 0x7FFFL) {
            return 0x7FFF;
        }
        return v < 0xFFFFFFFFFFFF8000L ? 0xFFFF8000 : ((short)(((int)v)));
    }

    public static void sortDescending(short[] arr_v) {
        j0.checkNotNull(arr_v);
        q.sortDescending(arr_v, 0, arr_v.length);
    }

    public static void sortDescending(short[] arr_v, int v, int v1) {
        j0.checkNotNull(arr_v);
        j0.checkPositionIndexes(v, v1, arr_v.length);
        Arrays.sort(arr_v, v, v1);
        q.reverse(arr_v, v, v1);
    }

    public static N stringConverter() {
        return Shorts.ShortConverter.INSTANCE;
    }

    public static short[] toArray(Collection collection0) {
        if(collection0 instanceof Shorts.ShortArrayAsList) {
            return ((Shorts.ShortArrayAsList)collection0).toShortArray();
        }
        Object[] arr_object = collection0.toArray();
        short[] arr_v = new short[arr_object.length];
        for(int v = 0; v < arr_object.length; ++v) {
            arr_v[v] = ((Number)j0.checkNotNull(arr_object[v])).shortValue();
        }
        return arr_v;
    }

    public static byte[] toByteArray(short v) {
        return new byte[]{((byte)(v >> 8)), ((byte)v)};
    }
}

