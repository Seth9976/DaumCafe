package com.google.common.primitives;

import com.google.common.base.D0;
import com.google.common.base.N;
import com.google.common.base.j0;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public abstract class e {
    public static final int BYTES = 4;

    public static int a(float[] arr_f, float f, int v, int v1) {
        while(v < v1) {
            if(arr_f[v] == f) {
                return v;
            }
            ++v;
        }
        return -1;
    }

    public static List asList(float[] arr_f) {
        return arr_f.length == 0 ? Collections.emptyList() : new Floats.FloatArrayAsList(arr_f);
    }

    public static int compare(float f, float f1) {
        return Float.compare(f, f1);
    }

    public static float[] concat(float[][] arr2_f) {
        int v1 = 0;
        for(int v = 0; v < arr2_f.length; ++v) {
            v1 += arr2_f[v].length;
        }
        float[] arr_f = new float[v1];
        int v3 = 0;
        for(int v2 = 0; v2 < arr2_f.length; ++v2) {
            float[] arr_f1 = arr2_f[v2];
            System.arraycopy(arr_f1, 0, arr_f, v3, arr_f1.length);
            v3 += arr_f1.length;
        }
        return arr_f;
    }

    public static float constrainToRange(float f, float f1, float f2) {
        if(f1 > f2) {
            throw new IllegalArgumentException(D0.lenientFormat("min (%s) must be less than or equal to max (%s)", new Object[]{f1, f2}));
        }
        return Math.min(Math.max(f, f1), f2);
    }

    public static boolean contains(float[] arr_f, float f) {
        for(int v = 0; v < arr_f.length; ++v) {
            if(arr_f[v] == f) {
                return true;
            }
        }
        return false;
    }

    public static float[] ensureCapacity(float[] arr_f, int v, int v1) {
        boolean z = false;
        j0.checkArgument(v >= 0, "Invalid minLength: %s", v);
        if(v1 >= 0) {
            z = true;
        }
        j0.checkArgument(z, "Invalid padding: %s", v1);
        return arr_f.length >= v ? arr_f : Arrays.copyOf(arr_f, v + v1);
    }

    public static int hashCode(float f) {
        return f.hashCode();
    }

    public static int indexOf(float[] arr_f, float f) {
        return e.a(arr_f, f, 0, arr_f.length);
    }

    public static int indexOf(float[] arr_f, float[] arr_f1) {
        j0.checkNotNull(arr_f, "array");
        j0.checkNotNull(arr_f1, "target");
        if(arr_f1.length == 0) {
            return 0;
        }
        int v = 0;
    label_5:
        while(v < arr_f.length - arr_f1.length + 1) {
            int v1 = 0;
            while(v1 < arr_f1.length) {
                if(arr_f[v + v1] == arr_f1[v1]) {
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

    public static boolean isFinite(float f) {
        return -Infinityf < f && f < Infinityf;
    }

    public static String join(String s, float[] arr_f) {
        j0.checkNotNull(s);
        if(arr_f.length == 0) {
            return "";
        }
        StringBuilder stringBuilder0 = new StringBuilder(arr_f.length * 12);
        stringBuilder0.append(arr_f[0]);
        for(int v = 1; v < arr_f.length; ++v) {
            stringBuilder0.append(s);
            stringBuilder0.append(arr_f[v]);
        }
        return stringBuilder0.toString();
    }

    public static int lastIndexOf(float[] arr_f, float f) {
        int v = arr_f.length - 1;
        while(v >= 0) {
            if(arr_f[v] != f) {
                --v;
                continue;
            }
            return v;
        }
        return -1;
    }

    public static Comparator lexicographicalComparator() {
        return Floats.LexicographicalComparator.INSTANCE;
    }

    public static float max(float[] arr_f) {
        j0.checkArgument(arr_f.length > 0);
        float f = arr_f[0];
        for(int v = 1; v < arr_f.length; ++v) {
            f = Math.max(f, arr_f[v]);
        }
        return f;
    }

    public static float min(float[] arr_f) {
        j0.checkArgument(arr_f.length > 0);
        float f = arr_f[0];
        for(int v = 1; v < arr_f.length; ++v) {
            f = Math.min(f, arr_f[v]);
        }
        return f;
    }

    public static void reverse(float[] arr_f) {
        j0.checkNotNull(arr_f);
        e.reverse(arr_f, 0, arr_f.length);
    }

    public static void reverse(float[] arr_f, int v, int v1) {
        j0.checkNotNull(arr_f);
        j0.checkPositionIndexes(v, v1, arr_f.length);
        for(int v2 = v1 - 1; v < v2; --v2) {
            float f = arr_f[v];
            arr_f[v] = arr_f[v2];
            arr_f[v2] = f;
            ++v;
        }
    }

    public static void sortDescending(float[] arr_f) {
        j0.checkNotNull(arr_f);
        e.sortDescending(arr_f, 0, arr_f.length);
    }

    public static void sortDescending(float[] arr_f, int v, int v1) {
        j0.checkNotNull(arr_f);
        j0.checkPositionIndexes(v, v1, arr_f.length);
        Arrays.sort(arr_f, v, v1);
        e.reverse(arr_f, v, v1);
    }

    public static N stringConverter() {
        return Floats.FloatConverter.INSTANCE;
    }

    public static float[] toArray(Collection collection0) {
        if(collection0 instanceof Floats.FloatArrayAsList) {
            return ((Floats.FloatArrayAsList)collection0).toFloatArray();
        }
        Object[] arr_object = collection0.toArray();
        float[] arr_f = new float[arr_object.length];
        for(int v = 0; v < arr_object.length; ++v) {
            arr_f[v] = ((Number)j0.checkNotNull(arr_object[v])).floatValue();
        }
        return arr_f;
    }

    public static Float tryParse(String s) {
        if(d.b.matcher(s).matches()) {
            try {
                return Float.parseFloat(s);
            }
            catch(NumberFormatException unused_ex) {
            }
        }
        return null;
    }
}

