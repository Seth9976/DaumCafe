package com.google.common.primitives;

import com.google.common.base.j0;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public abstract class a {
    public static int a(boolean[] arr_z, boolean z, int v, int v1) {
        while(v < v1) {
            if(arr_z[v] == z) {
                return v;
            }
            ++v;
        }
        return -1;
    }

    public static List asList(boolean[] arr_z) {
        return arr_z.length == 0 ? Collections.emptyList() : new Booleans.BooleanArrayAsList(arr_z);
    }

    public static int compare(boolean z, boolean z1) {
        if(z == z1) {
            return 0;
        }
        return z ? 1 : -1;
    }

    public static boolean[] concat(boolean[][] arr2_z) {
        int v1 = 0;
        for(int v = 0; v < arr2_z.length; ++v) {
            v1 += arr2_z[v].length;
        }
        boolean[] arr_z = new boolean[v1];
        int v3 = 0;
        for(int v2 = 0; v2 < arr2_z.length; ++v2) {
            boolean[] arr_z1 = arr2_z[v2];
            System.arraycopy(arr_z1, 0, arr_z, v3, arr_z1.length);
            v3 += arr_z1.length;
        }
        return arr_z;
    }

    public static boolean contains(boolean[] arr_z, boolean z) {
        for(int v = 0; v < arr_z.length; ++v) {
            if(arr_z[v] == z) {
                return true;
            }
        }
        return false;
    }

    public static int countTrue(boolean[] arr_z) {
        int v1 = 0;
        for(int v = 0; v < arr_z.length; ++v) {
            if(arr_z[v]) {
                ++v1;
            }
        }
        return v1;
    }

    public static boolean[] ensureCapacity(boolean[] arr_z, int v, int v1) {
        boolean z = false;
        j0.checkArgument(v >= 0, "Invalid minLength: %s", v);
        if(v1 >= 0) {
            z = true;
        }
        j0.checkArgument(z, "Invalid padding: %s", v1);
        return arr_z.length >= v ? arr_z : Arrays.copyOf(arr_z, v + v1);
    }

    public static Comparator falseFirst() {
        return Booleans.BooleanComparator.FALSE_FIRST;
    }

    // 去混淆评级： 低(20)
    public static int hashCode(boolean z) {
        return z ? 0x4CF : 0x4D5;
    }

    public static int indexOf(boolean[] arr_z, boolean z) {
        return a.a(arr_z, z, 0, arr_z.length);
    }

    public static int indexOf(boolean[] arr_z, boolean[] arr_z1) {
        j0.checkNotNull(arr_z, "array");
        j0.checkNotNull(arr_z1, "target");
        if(arr_z1.length == 0) {
            return 0;
        }
        int v = 0;
    label_5:
        while(v < arr_z.length - arr_z1.length + 1) {
            int v1 = 0;
            while(v1 < arr_z1.length) {
                if(arr_z[v + v1] == arr_z1[v1]) {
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

    public static String join(String s, boolean[] arr_z) {
        j0.checkNotNull(s);
        if(arr_z.length == 0) {
            return "";
        }
        StringBuilder stringBuilder0 = new StringBuilder(arr_z.length * 7);
        stringBuilder0.append(arr_z[0]);
        for(int v = 1; v < arr_z.length; ++v) {
            stringBuilder0.append(s);
            stringBuilder0.append(arr_z[v]);
        }
        return stringBuilder0.toString();
    }

    public static int lastIndexOf(boolean[] arr_z, boolean z) {
        int v = arr_z.length - 1;
        while(v >= 0) {
            if(arr_z[v] != z) {
                --v;
                continue;
            }
            return v;
        }
        return -1;
    }

    public static Comparator lexicographicalComparator() {
        return Booleans.LexicographicalComparator.INSTANCE;
    }

    public static void reverse(boolean[] arr_z) {
        j0.checkNotNull(arr_z);
        a.reverse(arr_z, 0, arr_z.length);
    }

    public static void reverse(boolean[] arr_z, int v, int v1) {
        j0.checkNotNull(arr_z);
        j0.checkPositionIndexes(v, v1, arr_z.length);
        for(int v2 = v1 - 1; v < v2; --v2) {
            boolean z = arr_z[v];
            arr_z[v] = arr_z[v2];
            arr_z[v2] = z;
            ++v;
        }
    }

    public static boolean[] toArray(Collection collection0) {
        if(collection0 instanceof Booleans.BooleanArrayAsList) {
            return ((Booleans.BooleanArrayAsList)collection0).toBooleanArray();
        }
        Object[] arr_object = collection0.toArray();
        boolean[] arr_z = new boolean[arr_object.length];
        for(int v = 0; v < arr_object.length; ++v) {
            arr_z[v] = ((Boolean)j0.checkNotNull(arr_object[v])).booleanValue();
        }
        return arr_z;
    }

    public static Comparator trueFirst() {
        return Booleans.BooleanComparator.TRUE_FIRST;
    }
}

