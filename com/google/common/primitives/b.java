package com.google.common.primitives;

import com.google.common.base.j0;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public abstract class b {
    public static int a(byte[] arr_b, byte b, int v, int v1) {
        while(v < v1) {
            if(arr_b[v] == b) {
                return v;
            }
            ++v;
        }
        return -1;
    }

    public static List asList(byte[] arr_b) {
        return arr_b.length == 0 ? Collections.emptyList() : new Bytes.ByteArrayAsList(arr_b);
    }

    public static byte[] concat(byte[][] arr2_b) {
        int v1 = 0;
        for(int v = 0; v < arr2_b.length; ++v) {
            v1 += arr2_b[v].length;
        }
        byte[] arr_b = new byte[v1];
        int v3 = 0;
        for(int v2 = 0; v2 < arr2_b.length; ++v2) {
            byte[] arr_b1 = arr2_b[v2];
            System.arraycopy(arr_b1, 0, arr_b, v3, arr_b1.length);
            v3 += arr_b1.length;
        }
        return arr_b;
    }

    public static boolean contains(byte[] arr_b, byte b) {
        for(int v = 0; v < arr_b.length; ++v) {
            if(arr_b[v] == b) {
                return true;
            }
        }
        return false;
    }

    public static byte[] ensureCapacity(byte[] arr_b, int v, int v1) {
        boolean z = false;
        j0.checkArgument(v >= 0, "Invalid minLength: %s", v);
        if(v1 >= 0) {
            z = true;
        }
        j0.checkArgument(z, "Invalid padding: %s", v1);
        return arr_b.length >= v ? arr_b : Arrays.copyOf(arr_b, v + v1);
    }

    public static int hashCode(byte b) {
        return b;
    }

    public static int indexOf(byte[] arr_b, byte b) {
        return b.a(arr_b, b, 0, arr_b.length);
    }

    public static int indexOf(byte[] arr_b, byte[] arr_b1) {
        j0.checkNotNull(arr_b, "array");
        j0.checkNotNull(arr_b1, "target");
        if(arr_b1.length == 0) {
            return 0;
        }
        int v = 0;
    label_5:
        while(v < arr_b.length - arr_b1.length + 1) {
            int v1 = 0;
            while(v1 < arr_b1.length) {
                if(arr_b[v + v1] == arr_b1[v1]) {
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

    public static int lastIndexOf(byte[] arr_b, byte b) {
        int v = arr_b.length - 1;
        while(v >= 0) {
            if(arr_b[v] != b) {
                --v;
                continue;
            }
            return v;
        }
        return -1;
    }

    public static void reverse(byte[] arr_b) {
        j0.checkNotNull(arr_b);
        b.reverse(arr_b, 0, arr_b.length);
    }

    public static void reverse(byte[] arr_b, int v, int v1) {
        j0.checkNotNull(arr_b);
        j0.checkPositionIndexes(v, v1, arr_b.length);
        for(int v2 = v1 - 1; v < v2; --v2) {
            byte b = arr_b[v];
            arr_b[v] = arr_b[v2];
            arr_b[v2] = b;
            ++v;
        }
    }

    public static byte[] toArray(Collection collection0) {
        if(collection0 instanceof Bytes.ByteArrayAsList) {
            return ((Bytes.ByteArrayAsList)collection0).toByteArray();
        }
        Object[] arr_object = collection0.toArray();
        byte[] arr_b = new byte[arr_object.length];
        for(int v = 0; v < arr_object.length; ++v) {
            arr_b[v] = ((Number)j0.checkNotNull(arr_object[v])).byteValue();
        }
        return arr_b;
    }
}

