package com.google.common.primitives;

import com.google.common.base.D0;
import com.google.common.base.N;
import com.google.common.base.j0;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.internal.z;

public abstract class d extends z {
    public static final int BYTES = 8;
    public static final Pattern b;

    static {
        d.b = Pattern.compile("[+-]?(?:NaN|Infinity|(?:\\d+#(?:\\.\\d*#)?|\\.\\d+#)(?:[eE][+-]?\\d+#)?[fFdD]?|0[xX](?:[0-9a-fA-F]+#(?:\\.[0-9a-fA-F]*#)?|\\.[0-9a-fA-F]+#)[pP][+-]?\\d+#[fFdD]?)".replace("#", "+"));
    }

    public static int E(double[] arr_f, double f, int v, int v1) {
        while(v < v1) {
            if(arr_f[v] == f) {
                return v;
            }
            ++v;
        }
        return -1;
    }

    public static List asList(double[] arr_f) {
        return arr_f.length == 0 ? Collections.emptyList() : new Doubles.DoubleArrayAsList(arr_f);
    }

    public static int compare(double f, double f1) {
        return Double.compare(f, f1);
    }

    public static double[] concat(double[][] arr2_f) {
        int v1 = 0;
        for(int v = 0; v < arr2_f.length; ++v) {
            v1 += arr2_f[v].length;
        }
        double[] arr_f = new double[v1];
        int v3 = 0;
        for(int v2 = 0; v2 < arr2_f.length; ++v2) {
            double[] arr_f1 = arr2_f[v2];
            System.arraycopy(arr_f1, 0, arr_f, v3, arr_f1.length);
            v3 += arr_f1.length;
        }
        return arr_f;
    }

    public static double constrainToRange(double f, double f1, double f2) {
        if(f1 > f2) {
            throw new IllegalArgumentException(D0.lenientFormat("min (%s) must be less than or equal to max (%s)", new Object[]{f1, f2}));
        }
        return Math.min(Math.max(f, f1), f2);
    }

    public static boolean contains(double[] arr_f, double f) {
        for(int v = 0; v < arr_f.length; ++v) {
            if(arr_f[v] == f) {
                return true;
            }
        }
        return false;
    }

    public static double[] ensureCapacity(double[] arr_f, int v, int v1) {
        boolean z = false;
        j0.checkArgument(v >= 0, "Invalid minLength: %s", v);
        if(v1 >= 0) {
            z = true;
        }
        j0.checkArgument(z, "Invalid padding: %s", v1);
        return arr_f.length >= v ? arr_f : Arrays.copyOf(arr_f, v + v1);
    }

    public static int hashCode(double f) {
        return f.hashCode();
    }

    public static int indexOf(double[] arr_f, double f) {
        return d.E(arr_f, f, 0, arr_f.length);
    }

    public static int indexOf(double[] arr_f, double[] arr_f1) {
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

    // 去混淆评级： 低(20)
    @Override  // kotlin.jvm.internal.z
    public static boolean isFinite(double f) {
        return 0xFFF0000000000000L < ((long)f) && ((long)f) < 0x7FF0000000000000L;
    }

    public static String join(String s, double[] arr_f) {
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

    public static int lastIndexOf(double[] arr_f, double f) {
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
        return Doubles.LexicographicalComparator.INSTANCE;
    }

    public static double max(double[] arr_f) {
        j0.checkArgument(arr_f.length > 0);
        double f = arr_f[0];
        for(int v = 1; v < arr_f.length; ++v) {
            f = Math.max(f, arr_f[v]);
        }
        return f;
    }

    public static double min(double[] arr_f) {
        j0.checkArgument(arr_f.length > 0);
        double f = arr_f[0];
        for(int v = 1; v < arr_f.length; ++v) {
            f = Math.min(f, arr_f[v]);
        }
        return f;
    }

    public static void reverse(double[] arr_f) {
        j0.checkNotNull(arr_f);
        d.reverse(arr_f, 0, arr_f.length);
    }

    public static void reverse(double[] arr_f, int v, int v1) {
        j0.checkNotNull(arr_f);
        j0.checkPositionIndexes(v, v1, arr_f.length);
        for(int v2 = v1 - 1; v < v2; --v2) {
            double f = arr_f[v];
            arr_f[v] = arr_f[v2];
            arr_f[v2] = f;
            ++v;
        }
    }

    public static void sortDescending(double[] arr_f) {
        j0.checkNotNull(arr_f);
        d.sortDescending(arr_f, 0, arr_f.length);
    }

    public static void sortDescending(double[] arr_f, int v, int v1) {
        j0.checkNotNull(arr_f);
        j0.checkPositionIndexes(v, v1, arr_f.length);
        Arrays.sort(arr_f, v, v1);
        d.reverse(arr_f, v, v1);
    }

    public static N stringConverter() {
        return Doubles.DoubleConverter.INSTANCE;
    }

    public static double[] toArray(Collection collection0) {
        if(collection0 instanceof Doubles.DoubleArrayAsList) {
            return ((Doubles.DoubleArrayAsList)collection0).toDoubleArray();
        }
        Object[] arr_object = collection0.toArray();
        double[] arr_f = new double[arr_object.length];
        for(int v = 0; v < arr_object.length; ++v) {
            arr_f[v] = ((Number)j0.checkNotNull(arr_object[v])).doubleValue();
        }
        return arr_f;
    }

    public static Double tryParse(String s) {
        if(d.b.matcher(s).matches()) {
            try {
                return Double.parseDouble(s);
            }
            catch(NumberFormatException unused_ex) {
            }
        }
        return null;
    }
}

