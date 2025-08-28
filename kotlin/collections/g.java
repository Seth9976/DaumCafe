package kotlin.collections;

import U7.l;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.SortedSet;
import java.util.TreeSet;
import kotlin.f;
import kotlin.jvm.internal.A;

public class G extends x {
    public G() {
        super();
    }

    public static final List asList(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "<this>");
        return new y(arr_b);
    }

    public static final List asList(char[] arr_c) {
        A.checkNotNullParameter(arr_c, "<this>");
        return new F(arr_c);
    }

    public static final List asList(double[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        return new D(arr_f);
    }

    public static final List asList(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        return new C(arr_f);
    }

    public static List asList(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return new kotlin.collections.A(arr_v);
    }

    public static final List asList(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return new B(arr_v);
    }

    public static List asList(Object[] arr_object) [...] // Inlined contents

    public static final List asList(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return new z(arr_v);
    }

    public static final List asList(boolean[] arr_z) {
        A.checkNotNullParameter(arr_z, "<this>");
        return new E(arr_z);
    }

    public static final int binarySearch(byte[] arr_b, byte b, int v, int v1) {
        A.checkNotNullParameter(arr_b, "<this>");
        return Arrays.binarySearch(arr_b, v, v1, b);
    }

    public static final int binarySearch(char[] arr_c, char c, int v, int v1) {
        A.checkNotNullParameter(arr_c, "<this>");
        return Arrays.binarySearch(arr_c, v, v1, c);
    }

    public static final int binarySearch(double[] arr_f, double f, int v, int v1) {
        A.checkNotNullParameter(arr_f, "<this>");
        return Arrays.binarySearch(arr_f, v, v1, f);
    }

    public static final int binarySearch(float[] arr_f, float f, int v, int v1) {
        A.checkNotNullParameter(arr_f, "<this>");
        return Arrays.binarySearch(arr_f, v, v1, f);
    }

    public static final int binarySearch(int[] arr_v, int v, int v1, int v2) {
        A.checkNotNullParameter(arr_v, "<this>");
        return Arrays.binarySearch(arr_v, v1, v2, v);
    }

    public static final int binarySearch(long[] arr_v, long v, int v1, int v2) {
        A.checkNotNullParameter(arr_v, "<this>");
        return Arrays.binarySearch(arr_v, v1, v2, v);
    }

    public static final int binarySearch(Object[] arr_object, Object object0, int v, int v1) {
        A.checkNotNullParameter(arr_object, "<this>");
        return Arrays.binarySearch(arr_object, v, v1, object0);
    }

    public static final int binarySearch(Object[] arr_object, Object object0, Comparator comparator0, int v, int v1) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        return Arrays.binarySearch(arr_object, v, v1, object0, comparator0);
    }

    public static final int binarySearch(short[] arr_v, short v, int v1, int v2) {
        A.checkNotNullParameter(arr_v, "<this>");
        return Arrays.binarySearch(arr_v, v1, v2, v);
    }

    public static int binarySearch$default(byte[] arr_b, byte b, int v, int v1, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v = 0;
        }
        if((v2 & 4) != 0) {
            v1 = arr_b.length;
        }
        return G.binarySearch(arr_b, b, v, v1);
    }

    public static int binarySearch$default(char[] arr_c, char c, int v, int v1, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v = 0;
        }
        if((v2 & 4) != 0) {
            v1 = arr_c.length;
        }
        return G.binarySearch(arr_c, c, v, v1);
    }

    public static int binarySearch$default(double[] arr_f, double f, int v, int v1, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v = 0;
        }
        if((v2 & 4) != 0) {
            v1 = arr_f.length;
        }
        return G.binarySearch(arr_f, f, v, v1);
    }

    public static int binarySearch$default(float[] arr_f, float f, int v, int v1, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v = 0;
        }
        if((v2 & 4) != 0) {
            v1 = arr_f.length;
        }
        return G.binarySearch(arr_f, f, v, v1);
    }

    public static int binarySearch$default(int[] arr_v, int v, int v1, int v2, int v3, Object object0) {
        if((v3 & 2) != 0) {
            v1 = 0;
        }
        if((v3 & 4) != 0) {
            v2 = arr_v.length;
        }
        return G.binarySearch(arr_v, v, v1, v2);
    }

    public static int binarySearch$default(long[] arr_v, long v, int v1, int v2, int v3, Object object0) {
        if((v3 & 2) != 0) {
            v1 = 0;
        }
        if((v3 & 4) != 0) {
            v2 = arr_v.length;
        }
        return G.binarySearch(arr_v, v, v1, v2);
    }

    public static int binarySearch$default(Object[] arr_object, Object object0, int v, int v1, int v2, Object object1) {
        if((v2 & 2) != 0) {
            v = 0;
        }
        if((v2 & 4) != 0) {
            v1 = arr_object.length;
        }
        return G.binarySearch(arr_object, object0, v, v1);
    }

    public static int binarySearch$default(Object[] arr_object, Object object0, Comparator comparator0, int v, int v1, int v2, Object object1) {
        if((v2 & 4) != 0) {
            v = 0;
        }
        if((v2 & 8) != 0) {
            v1 = arr_object.length;
        }
        return G.binarySearch(arr_object, object0, comparator0, v, v1);
    }

    public static int binarySearch$default(short[] arr_v, short v, int v1, int v2, int v3, Object object0) {
        if((v3 & 2) != 0) {
            v1 = 0;
        }
        if((v3 & 4) != 0) {
            v2 = arr_v.length;
        }
        return G.binarySearch(arr_v, v, v1, v2);
    }

    public static byte[] copyInto(byte[] arr_b, byte[] arr_b1, int v, int v1, int v2) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(arr_b1, "destination");
        System.arraycopy(arr_b, v1, arr_b1, v, v2 - v1);
        return arr_b1;
    }

    public static char[] copyInto(char[] arr_c, char[] arr_c1, int v, int v1, int v2) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(arr_c1, "destination");
        System.arraycopy(arr_c, v1, arr_c1, v, v2 - v1);
        return arr_c1;
    }

    public static final double[] copyInto(double[] arr_f, double[] arr_f1, int v, int v1, int v2) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(arr_f1, "destination");
        System.arraycopy(arr_f, v1, arr_f1, v, v2 - v1);
        return arr_f1;
    }

    public static float[] copyInto(float[] arr_f, float[] arr_f1, int v, int v1, int v2) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(arr_f1, "destination");
        System.arraycopy(arr_f, v1, arr_f1, v, v2 - v1);
        return arr_f1;
    }

    public static int[] copyInto(int[] arr_v, int[] arr_v1, int v, int v1, int v2) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(arr_v1, "destination");
        System.arraycopy(arr_v, v1, arr_v1, v, v2 - v1);
        return arr_v1;
    }

    public static long[] copyInto(long[] arr_v, long[] arr_v1, int v, int v1, int v2) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(arr_v1, "destination");
        System.arraycopy(arr_v, v1, arr_v1, v, v2 - v1);
        return arr_v1;
    }

    public static Object[] copyInto(Object[] arr_object, Object[] arr_object1, int v, int v1, int v2) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(arr_object1, "destination");
        System.arraycopy(arr_object, v1, arr_object1, v, v2 - v1);
        return arr_object1;
    }

    public static final short[] copyInto(short[] arr_v, short[] arr_v1, int v, int v1, int v2) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(arr_v1, "destination");
        System.arraycopy(arr_v, v1, arr_v1, v, v2 - v1);
        return arr_v1;
    }

    public static final boolean[] copyInto(boolean[] arr_z, boolean[] arr_z1, int v, int v1, int v2) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(arr_z1, "destination");
        System.arraycopy(arr_z, v1, arr_z1, v, v2 - v1);
        return arr_z1;
    }

    public static byte[] copyInto$default(byte[] arr_b, byte[] arr_b1, int v, int v1, int v2, int v3, Object object0) {
        if((v3 & 2) != 0) {
            v = 0;
        }
        if((v3 & 4) != 0) {
            v1 = 0;
        }
        if((v3 & 8) != 0) {
            v2 = arr_b.length;
        }
        return G.copyInto(arr_b, arr_b1, v, v1, v2);
    }

    public static char[] copyInto$default(char[] arr_c, char[] arr_c1, int v, int v1, int v2, int v3, Object object0) {
        if((v3 & 2) != 0) {
            v = 0;
        }
        if((v3 & 4) != 0) {
            v1 = 0;
        }
        if((v3 & 8) != 0) {
            v2 = arr_c.length;
        }
        return G.copyInto(arr_c, arr_c1, v, v1, v2);
    }

    public static double[] copyInto$default(double[] arr_f, double[] arr_f1, int v, int v1, int v2, int v3, Object object0) {
        if((v3 & 2) != 0) {
            v = 0;
        }
        if((v3 & 4) != 0) {
            v1 = 0;
        }
        if((v3 & 8) != 0) {
            v2 = arr_f.length;
        }
        return G.copyInto(arr_f, arr_f1, v, v1, v2);
    }

    public static float[] copyInto$default(float[] arr_f, float[] arr_f1, int v, int v1, int v2, int v3, Object object0) {
        if((v3 & 2) != 0) {
            v = 0;
        }
        if((v3 & 4) != 0) {
            v1 = 0;
        }
        if((v3 & 8) != 0) {
            v2 = arr_f.length;
        }
        return G.copyInto(arr_f, arr_f1, v, v1, v2);
    }

    public static int[] copyInto$default(int[] arr_v, int[] arr_v1, int v, int v1, int v2, int v3, Object object0) {
        if((v3 & 2) != 0) {
            v = 0;
        }
        if((v3 & 4) != 0) {
            v1 = 0;
        }
        if((v3 & 8) != 0) {
            v2 = arr_v.length;
        }
        return G.copyInto(arr_v, arr_v1, v, v1, v2);
    }

    public static long[] copyInto$default(long[] arr_v, long[] arr_v1, int v, int v1, int v2, int v3, Object object0) {
        if((v3 & 2) != 0) {
            v = 0;
        }
        if((v3 & 4) != 0) {
            v1 = 0;
        }
        if((v3 & 8) != 0) {
            v2 = arr_v.length;
        }
        return G.copyInto(arr_v, arr_v1, v, v1, v2);
    }

    public static Object[] copyInto$default(Object[] arr_object, Object[] arr_object1, int v, int v1, int v2, int v3, Object object0) {
        if((v3 & 2) != 0) {
            v = 0;
        }
        if((v3 & 4) != 0) {
            v1 = 0;
        }
        if((v3 & 8) != 0) {
            v2 = arr_object.length;
        }
        return G.copyInto(arr_object, arr_object1, v, v1, v2);
    }

    public static short[] copyInto$default(short[] arr_v, short[] arr_v1, int v, int v1, int v2, int v3, Object object0) {
        if((v3 & 2) != 0) {
            v = 0;
        }
        if((v3 & 4) != 0) {
            v1 = 0;
        }
        if((v3 & 8) != 0) {
            v2 = arr_v.length;
        }
        return G.copyInto(arr_v, arr_v1, v, v1, v2);
    }

    public static boolean[] copyInto$default(boolean[] arr_z, boolean[] arr_z1, int v, int v1, int v2, int v3, Object object0) {
        if((v3 & 2) != 0) {
            v = 0;
        }
        if((v3 & 4) != 0) {
            v1 = 0;
        }
        if((v3 & 8) != 0) {
            v2 = arr_z.length;
        }
        return G.copyInto(arr_z, arr_z1, v, v1, v2);
    }

    public static byte[] copyOfRange(byte[] arr_b, int v, int v1) {
        A.checkNotNullParameter(arr_b, "<this>");
        w.copyOfRangeToIndexCheck(v1, arr_b.length);
        byte[] arr_b1 = Arrays.copyOfRange(arr_b, v, v1);
        A.checkNotNullExpressionValue(arr_b1, "copyOfRange(...)");
        return arr_b1;
    }

    public static final char[] copyOfRange(char[] arr_c, int v, int v1) {
        A.checkNotNullParameter(arr_c, "<this>");
        w.copyOfRangeToIndexCheck(v1, arr_c.length);
        char[] arr_c1 = Arrays.copyOfRange(arr_c, v, v1);
        A.checkNotNullExpressionValue(arr_c1, "copyOfRange(...)");
        return arr_c1;
    }

    public static final double[] copyOfRange(double[] arr_f, int v, int v1) {
        A.checkNotNullParameter(arr_f, "<this>");
        w.copyOfRangeToIndexCheck(v1, arr_f.length);
        double[] arr_f1 = Arrays.copyOfRange(arr_f, v, v1);
        A.checkNotNullExpressionValue(arr_f1, "copyOfRange(...)");
        return arr_f1;
    }

    public static final float[] copyOfRange(float[] arr_f, int v, int v1) {
        A.checkNotNullParameter(arr_f, "<this>");
        w.copyOfRangeToIndexCheck(v1, arr_f.length);
        float[] arr_f1 = Arrays.copyOfRange(arr_f, v, v1);
        A.checkNotNullExpressionValue(arr_f1, "copyOfRange(...)");
        return arr_f1;
    }

    public static int[] copyOfRange(int[] arr_v, int v, int v1) {
        A.checkNotNullParameter(arr_v, "<this>");
        w.copyOfRangeToIndexCheck(v1, arr_v.length);
        int[] arr_v1 = Arrays.copyOfRange(arr_v, v, v1);
        A.checkNotNullExpressionValue(arr_v1, "copyOfRange(...)");
        return arr_v1;
    }

    public static long[] copyOfRange(long[] arr_v, int v, int v1) {
        A.checkNotNullParameter(arr_v, "<this>");
        w.copyOfRangeToIndexCheck(v1, arr_v.length);
        long[] arr_v1 = Arrays.copyOfRange(arr_v, v, v1);
        A.checkNotNullExpressionValue(arr_v1, "copyOfRange(...)");
        return arr_v1;
    }

    public static Object[] copyOfRange(Object[] arr_object, int v, int v1) {
        A.checkNotNullParameter(arr_object, "<this>");
        w.copyOfRangeToIndexCheck(v1, arr_object.length);
        Object[] arr_object1 = Arrays.copyOfRange(arr_object, v, v1);
        A.checkNotNullExpressionValue(arr_object1, "copyOfRange(...)");
        return arr_object1;
    }

    public static short[] copyOfRange(short[] arr_v, int v, int v1) {
        A.checkNotNullParameter(arr_v, "<this>");
        w.copyOfRangeToIndexCheck(v1, arr_v.length);
        short[] arr_v1 = Arrays.copyOfRange(arr_v, v, v1);
        A.checkNotNullExpressionValue(arr_v1, "copyOfRange(...)");
        return arr_v1;
    }

    public static final boolean[] copyOfRange(boolean[] arr_z, int v, int v1) {
        A.checkNotNullParameter(arr_z, "<this>");
        w.copyOfRangeToIndexCheck(v1, arr_z.length);
        boolean[] arr_z1 = Arrays.copyOfRange(arr_z, v, v1);
        A.checkNotNullExpressionValue(arr_z1, "copyOfRange(...)");
        return arr_z1;
    }

    public static void fill(byte[] arr_b, byte b, int v, int v1) {
        A.checkNotNullParameter(arr_b, "<this>");
        Arrays.fill(arr_b, v, v1, b);
    }

    public static void fill(char[] arr_c, char c, int v, int v1) {
        A.checkNotNullParameter(arr_c, "<this>");
        Arrays.fill(arr_c, v, v1, c);
    }

    public static final void fill(double[] arr_f, double f, int v, int v1) {
        A.checkNotNullParameter(arr_f, "<this>");
        Arrays.fill(arr_f, v, v1, f);
    }

    public static final void fill(float[] arr_f, float f, int v, int v1) {
        A.checkNotNullParameter(arr_f, "<this>");
        Arrays.fill(arr_f, v, v1, f);
    }

    public static void fill(int[] arr_v, int v, int v1, int v2) {
        A.checkNotNullParameter(arr_v, "<this>");
        Arrays.fill(arr_v, v1, v2, v);
    }

    public static void fill(long[] arr_v, long v, int v1, int v2) {
        A.checkNotNullParameter(arr_v, "<this>");
        Arrays.fill(arr_v, v1, v2, v);
    }

    public static void fill(Object[] arr_object, Object object0, int v, int v1) {
        A.checkNotNullParameter(arr_object, "<this>");
        Arrays.fill(arr_object, v, v1, object0);
    }

    public static void fill(short[] arr_v, short v, int v1, int v2) {
        A.checkNotNullParameter(arr_v, "<this>");
        Arrays.fill(arr_v, v1, v2, v);
    }

    public static final void fill(boolean[] arr_z, boolean z, int v, int v1) {
        A.checkNotNullParameter(arr_z, "<this>");
        Arrays.fill(arr_z, v, v1, z);
    }

    public static void fill$default(byte[] arr_b, byte b, int v, int v1, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v = 0;
        }
        if((v2 & 4) != 0) {
            v1 = arr_b.length;
        }
        G.fill(arr_b, b, v, v1);
    }

    public static void fill$default(char[] arr_c, char c, int v, int v1, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v = 0;
        }
        if((v2 & 4) != 0) {
            v1 = arr_c.length;
        }
        G.fill(arr_c, c, v, v1);
    }

    public static void fill$default(double[] arr_f, double f, int v, int v1, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v = 0;
        }
        if((v2 & 4) != 0) {
            v1 = arr_f.length;
        }
        G.fill(arr_f, f, v, v1);
    }

    public static void fill$default(float[] arr_f, float f, int v, int v1, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v = 0;
        }
        if((v2 & 4) != 0) {
            v1 = arr_f.length;
        }
        G.fill(arr_f, f, v, v1);
    }

    public static void fill$default(int[] arr_v, int v, int v1, int v2, int v3, Object object0) {
        if((v3 & 2) != 0) {
            v1 = 0;
        }
        if((v3 & 4) != 0) {
            v2 = arr_v.length;
        }
        G.fill(arr_v, v, v1, v2);
    }

    public static void fill$default(long[] arr_v, long v, int v1, int v2, int v3, Object object0) {
        if((v3 & 2) != 0) {
            v1 = 0;
        }
        if((v3 & 4) != 0) {
            v2 = arr_v.length;
        }
        G.fill(arr_v, v, v1, v2);
    }

    public static void fill$default(Object[] arr_object, Object object0, int v, int v1, int v2, Object object1) {
        if((v2 & 2) != 0) {
            v = 0;
        }
        if((v2 & 4) != 0) {
            v1 = arr_object.length;
        }
        G.fill(arr_object, object0, v, v1);
    }

    public static void fill$default(short[] arr_v, short v, int v1, int v2, int v3, Object object0) {
        if((v3 & 2) != 0) {
            v1 = 0;
        }
        if((v3 & 4) != 0) {
            v2 = arr_v.length;
        }
        G.fill(arr_v, v, v1, v2);
    }

    public static void fill$default(boolean[] arr_z, boolean z, int v, int v1, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v = 0;
        }
        if((v2 & 4) != 0) {
            v1 = arr_z.length;
        }
        G.fill(arr_z, z, v, v1);
    }

    public static final List filterIsInstance(Object[] arr_object, Class class0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(class0, "klass");
        return (List)G.filterIsInstanceTo(arr_object, new ArrayList(), class0);
    }

    public static final Collection filterIsInstanceTo(Object[] arr_object, Collection collection0, Class class0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(class0, "klass");
        for(int v = 0; v < arr_object.length; ++v) {
            Object object0 = arr_object[v];
            if(class0.isInstance(object0)) {
                collection0.add(object0);
            }
        }
        return collection0;
    }

    @f
    public static final Byte max(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "<this>");
        return b0.maxOrNull(arr_b);
    }

    @f
    public static final Character max(char[] arr_c) {
        A.checkNotNullParameter(arr_c, "<this>");
        return b0.maxOrNull(arr_c);
    }

    @f
    public static final Comparable max(Comparable[] arr_comparable) {
        A.checkNotNullParameter(arr_comparable, "<this>");
        return b0.maxOrNull(arr_comparable);
    }

    @f
    public static final Double max(double[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        return b0.maxOrNull(arr_f);
    }

    @f
    public static final Double max(Double[] arr_double) {
        A.checkNotNullParameter(arr_double, "<this>");
        return b0.maxOrNull(arr_double);
    }

    @f
    public static final Float max(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        return b0.maxOrNull(arr_f);
    }

    @f
    public static final Float max(Float[] arr_float) {
        A.checkNotNullParameter(arr_float, "<this>");
        return b0.maxOrNull(arr_float);
    }

    @f
    public static final Integer max(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return b0.maxOrNull(arr_v);
    }

    @f
    public static final Long max(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return b0.maxOrNull(arr_v);
    }

    @f
    public static final Short max(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return b0.maxOrNull(arr_v);
    }

    @f
    public static final Boolean maxBy(boolean[] arr_z, l l0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_z.length == 0) {
            return null;
        }
        boolean z = arr_z[0];
        int v = b0.getLastIndex(arr_z);
        if(v == 0) {
            return Boolean.valueOf(z);
        }
        Comparable comparable0 = (Comparable)l0.invoke(Boolean.valueOf(z));
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                boolean z1 = arr_z[v1];
                Comparable comparable1 = (Comparable)l0.invoke(Boolean.valueOf(z1));
                if(comparable0.compareTo(comparable1) < 0) {
                    z = z1;
                    comparable0 = comparable1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return Boolean.valueOf(z);
    }

    @f
    public static final Byte maxBy(byte[] arr_b, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_b.length == 0) {
            return null;
        }
        int v = arr_b[0];
        int v1 = b0.getLastIndex(arr_b);
        if(v1 == 0) {
            return (byte)v;
        }
        Comparable comparable0 = (Comparable)l0.invoke(((byte)v));
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = arr_b[v2];
                Comparable comparable1 = (Comparable)l0.invoke(((byte)v3));
                if(comparable0.compareTo(comparable1) < 0) {
                    v = v3;
                    comparable0 = comparable1;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return (byte)v;
    }

    @f
    public static final Character maxBy(char[] arr_c, l l0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_c.length == 0) {
            return null;
        }
        int v = arr_c[0];
        int v1 = b0.getLastIndex(arr_c);
        if(v1 == 0) {
            return Character.valueOf(((char)v));
        }
        Comparable comparable0 = (Comparable)l0.invoke(Character.valueOf(((char)v)));
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = arr_c[v2];
                Comparable comparable1 = (Comparable)l0.invoke(Character.valueOf(((char)v3)));
                if(comparable0.compareTo(comparable1) < 0) {
                    v = v3;
                    comparable0 = comparable1;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return Character.valueOf(((char)v));
    }

    @f
    public static final Double maxBy(double[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_f.length == 0) {
            return null;
        }
        double f = arr_f[0];
        int v = b0.getLastIndex(arr_f);
        if(v == 0) {
            return f;
        }
        Comparable comparable0 = (Comparable)l0.invoke(f);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                double f1 = arr_f[v1];
                Comparable comparable1 = (Comparable)l0.invoke(f1);
                if(comparable0.compareTo(comparable1) < 0) {
                    f = f1;
                    comparable0 = comparable1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return f;
    }

    @f
    public static final Float maxBy(float[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_f.length == 0) {
            return null;
        }
        float f = arr_f[0];
        int v = b0.getLastIndex(arr_f);
        if(v == 0) {
            return f;
        }
        Comparable comparable0 = (Comparable)l0.invoke(f);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                float f1 = arr_f[v1];
                Comparable comparable1 = (Comparable)l0.invoke(f1);
                if(comparable0.compareTo(comparable1) < 0) {
                    f = f1;
                    comparable0 = comparable1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return f;
    }

    @f
    public static final Integer maxBy(int[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_v.length == 0) {
            return null;
        }
        int v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(v1 == 0) {
            return v;
        }
        Comparable comparable0 = (Comparable)l0.invoke(v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = arr_v[v2];
                Comparable comparable1 = (Comparable)l0.invoke(v3);
                if(comparable0.compareTo(comparable1) < 0) {
                    v = v3;
                    comparable0 = comparable1;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    @f
    public static final Long maxBy(long[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_v.length == 0) {
            return null;
        }
        long v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(v1 == 0) {
            return v;
        }
        Comparable comparable0 = (Comparable)l0.invoke(v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                long v3 = arr_v[v2];
                Comparable comparable1 = (Comparable)l0.invoke(v3);
                if(comparable0.compareTo(comparable1) < 0) {
                    v = v3;
                    comparable0 = comparable1;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    @f
    public static final Object maxBy(Object[] arr_object, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_object.length == 0) {
            return null;
        }
        Object object0 = arr_object[0];
        int v = b0.getLastIndex(arr_object);
        if(v != 0) {
            Comparable comparable0 = (Comparable)l0.invoke(object0);
            if(1 <= v) {
                for(int v1 = 1; true; ++v1) {
                    Object object1 = arr_object[v1];
                    Comparable comparable1 = (Comparable)l0.invoke(object1);
                    if(comparable0.compareTo(comparable1) < 0) {
                        object0 = object1;
                        comparable0 = comparable1;
                    }
                    if(v1 == v) {
                        break;
                    }
                }
            }
        }
        return object0;
    }

    @f
    public static final Short maxBy(short[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_v.length == 0) {
            return null;
        }
        int v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(v1 == 0) {
            return (short)v;
        }
        Comparable comparable0 = (Comparable)l0.invoke(((short)v));
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = arr_v[v2];
                Comparable comparable1 = (Comparable)l0.invoke(((short)v3));
                if(comparable0.compareTo(comparable1) < 0) {
                    v = v3;
                    comparable0 = comparable1;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return (short)v;
    }

    @f
    public static final Boolean maxWith(boolean[] arr_z, Comparator comparator0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        return b0.maxWithOrNull(arr_z, comparator0);
    }

    @f
    public static final Byte maxWith(byte[] arr_b, Comparator comparator0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        return b0.maxWithOrNull(arr_b, comparator0);
    }

    @f
    public static final Character maxWith(char[] arr_c, Comparator comparator0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        return b0.maxWithOrNull(arr_c, comparator0);
    }

    @f
    public static final Double maxWith(double[] arr_f, Comparator comparator0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        return b0.maxWithOrNull(arr_f, comparator0);
    }

    @f
    public static final Float maxWith(float[] arr_f, Comparator comparator0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        return b0.maxWithOrNull(arr_f, comparator0);
    }

    @f
    public static final Integer maxWith(int[] arr_v, Comparator comparator0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        return b0.maxWithOrNull(arr_v, comparator0);
    }

    @f
    public static final Long maxWith(long[] arr_v, Comparator comparator0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        return b0.maxWithOrNull(arr_v, comparator0);
    }

    @f
    public static final Object maxWith(Object[] arr_object, Comparator comparator0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        return b0.maxWithOrNull(arr_object, comparator0);
    }

    @f
    public static final Short maxWith(short[] arr_v, Comparator comparator0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        return b0.maxWithOrNull(arr_v, comparator0);
    }

    @f
    public static final Byte min(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "<this>");
        return b0.minOrNull(arr_b);
    }

    @f
    public static final Character min(char[] arr_c) {
        A.checkNotNullParameter(arr_c, "<this>");
        return b0.minOrNull(arr_c);
    }

    @f
    public static final Comparable min(Comparable[] arr_comparable) {
        A.checkNotNullParameter(arr_comparable, "<this>");
        return b0.minOrNull(arr_comparable);
    }

    @f
    public static final Double min(double[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        return b0.minOrNull(arr_f);
    }

    @f
    public static final Double min(Double[] arr_double) {
        A.checkNotNullParameter(arr_double, "<this>");
        return b0.minOrNull(arr_double);
    }

    @f
    public static final Float min(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        return b0.minOrNull(arr_f);
    }

    @f
    public static final Float min(Float[] arr_float) {
        A.checkNotNullParameter(arr_float, "<this>");
        return b0.minOrNull(arr_float);
    }

    @f
    public static final Integer min(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return b0.minOrNull(arr_v);
    }

    @f
    public static final Long min(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return b0.minOrNull(arr_v);
    }

    @f
    public static final Short min(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return b0.minOrNull(arr_v);
    }

    @f
    public static final Boolean minBy(boolean[] arr_z, l l0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_z.length == 0) {
            return null;
        }
        boolean z = arr_z[0];
        int v = b0.getLastIndex(arr_z);
        if(v == 0) {
            return Boolean.valueOf(z);
        }
        Comparable comparable0 = (Comparable)l0.invoke(Boolean.valueOf(z));
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                boolean z1 = arr_z[v1];
                Comparable comparable1 = (Comparable)l0.invoke(Boolean.valueOf(z1));
                if(comparable0.compareTo(comparable1) > 0) {
                    z = z1;
                    comparable0 = comparable1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return Boolean.valueOf(z);
    }

    @f
    public static final Byte minBy(byte[] arr_b, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_b.length == 0) {
            return null;
        }
        int v = arr_b[0];
        int v1 = b0.getLastIndex(arr_b);
        if(v1 == 0) {
            return (byte)v;
        }
        Comparable comparable0 = (Comparable)l0.invoke(((byte)v));
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = arr_b[v2];
                Comparable comparable1 = (Comparable)l0.invoke(((byte)v3));
                if(comparable0.compareTo(comparable1) > 0) {
                    v = v3;
                    comparable0 = comparable1;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return (byte)v;
    }

    @f
    public static final Character minBy(char[] arr_c, l l0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_c.length == 0) {
            return null;
        }
        int v = arr_c[0];
        int v1 = b0.getLastIndex(arr_c);
        if(v1 == 0) {
            return Character.valueOf(((char)v));
        }
        Comparable comparable0 = (Comparable)l0.invoke(Character.valueOf(((char)v)));
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = arr_c[v2];
                Comparable comparable1 = (Comparable)l0.invoke(Character.valueOf(((char)v3)));
                if(comparable0.compareTo(comparable1) > 0) {
                    v = v3;
                    comparable0 = comparable1;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return Character.valueOf(((char)v));
    }

    @f
    public static final Double minBy(double[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_f.length == 0) {
            return null;
        }
        double f = arr_f[0];
        int v = b0.getLastIndex(arr_f);
        if(v == 0) {
            return f;
        }
        Comparable comparable0 = (Comparable)l0.invoke(f);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                double f1 = arr_f[v1];
                Comparable comparable1 = (Comparable)l0.invoke(f1);
                if(comparable0.compareTo(comparable1) > 0) {
                    f = f1;
                    comparable0 = comparable1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return f;
    }

    @f
    public static final Float minBy(float[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_f.length == 0) {
            return null;
        }
        float f = arr_f[0];
        int v = b0.getLastIndex(arr_f);
        if(v == 0) {
            return f;
        }
        Comparable comparable0 = (Comparable)l0.invoke(f);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                float f1 = arr_f[v1];
                Comparable comparable1 = (Comparable)l0.invoke(f1);
                if(comparable0.compareTo(comparable1) > 0) {
                    f = f1;
                    comparable0 = comparable1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return f;
    }

    @f
    public static final Integer minBy(int[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_v.length == 0) {
            return null;
        }
        int v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(v1 == 0) {
            return v;
        }
        Comparable comparable0 = (Comparable)l0.invoke(v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = arr_v[v2];
                Comparable comparable1 = (Comparable)l0.invoke(v3);
                if(comparable0.compareTo(comparable1) > 0) {
                    v = v3;
                    comparable0 = comparable1;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    @f
    public static final Long minBy(long[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_v.length == 0) {
            return null;
        }
        long v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(v1 == 0) {
            return v;
        }
        Comparable comparable0 = (Comparable)l0.invoke(v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                long v3 = arr_v[v2];
                Comparable comparable1 = (Comparable)l0.invoke(v3);
                if(comparable0.compareTo(comparable1) > 0) {
                    v = v3;
                    comparable0 = comparable1;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    @f
    public static final Object minBy(Object[] arr_object, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_object.length == 0) {
            return null;
        }
        Object object0 = arr_object[0];
        int v = b0.getLastIndex(arr_object);
        if(v != 0) {
            Comparable comparable0 = (Comparable)l0.invoke(object0);
            if(1 <= v) {
                for(int v1 = 1; true; ++v1) {
                    Object object1 = arr_object[v1];
                    Comparable comparable1 = (Comparable)l0.invoke(object1);
                    if(comparable0.compareTo(comparable1) > 0) {
                        object0 = object1;
                        comparable0 = comparable1;
                    }
                    if(v1 == v) {
                        break;
                    }
                }
            }
        }
        return object0;
    }

    @f
    public static final Short minBy(short[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_v.length == 0) {
            return null;
        }
        int v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(v1 == 0) {
            return (short)v;
        }
        Comparable comparable0 = (Comparable)l0.invoke(((short)v));
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = arr_v[v2];
                Comparable comparable1 = (Comparable)l0.invoke(((short)v3));
                if(comparable0.compareTo(comparable1) > 0) {
                    v = v3;
                    comparable0 = comparable1;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return (short)v;
    }

    @f
    public static final Boolean minWith(boolean[] arr_z, Comparator comparator0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        return b0.minWithOrNull(arr_z, comparator0);
    }

    @f
    public static final Byte minWith(byte[] arr_b, Comparator comparator0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        return b0.minWithOrNull(arr_b, comparator0);
    }

    @f
    public static final Character minWith(char[] arr_c, Comparator comparator0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        return b0.minWithOrNull(arr_c, comparator0);
    }

    @f
    public static final Double minWith(double[] arr_f, Comparator comparator0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        return b0.minWithOrNull(arr_f, comparator0);
    }

    @f
    public static final Float minWith(float[] arr_f, Comparator comparator0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        return b0.minWithOrNull(arr_f, comparator0);
    }

    @f
    public static final Integer minWith(int[] arr_v, Comparator comparator0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        return b0.minWithOrNull(arr_v, comparator0);
    }

    @f
    public static final Long minWith(long[] arr_v, Comparator comparator0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        return b0.minWithOrNull(arr_v, comparator0);
    }

    @f
    public static final Object minWith(Object[] arr_object, Comparator comparator0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        return b0.minWithOrNull(arr_object, comparator0);
    }

    @f
    public static final Short minWith(short[] arr_v, Comparator comparator0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        return b0.minWithOrNull(arr_v, comparator0);
    }

    public static final byte[] plus(byte[] arr_b, byte b) {
        A.checkNotNullParameter(arr_b, "<this>");
        byte[] arr_b1 = Arrays.copyOf(arr_b, arr_b.length + 1);
        arr_b1[arr_b.length] = b;
        A.checkNotNull(arr_b1);
        return arr_b1;
    }

    public static final byte[] plus(byte[] arr_b, Collection collection0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(collection0, "elements");
        int v = arr_b.length;
        byte[] arr_b1 = Arrays.copyOf(arr_b, collection0.size() + v);
        for(Object object0: collection0) {
            arr_b1[v] = ((Number)object0).byteValue();
            ++v;
        }
        A.checkNotNull(arr_b1);
        return arr_b1;
    }

    public static final byte[] plus(byte[] arr_b, byte[] arr_b1) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(arr_b1, "elements");
        byte[] arr_b2 = Arrays.copyOf(arr_b, arr_b.length + arr_b1.length);
        System.arraycopy(arr_b1, 0, arr_b2, arr_b.length, arr_b1.length);
        A.checkNotNull(arr_b2);
        return arr_b2;
    }

    public static final char[] plus(char[] arr_c, char c) {
        A.checkNotNullParameter(arr_c, "<this>");
        char[] arr_c1 = Arrays.copyOf(arr_c, arr_c.length + 1);
        arr_c1[arr_c.length] = c;
        A.checkNotNull(arr_c1);
        return arr_c1;
    }

    public static final char[] plus(char[] arr_c, Collection collection0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(collection0, "elements");
        int v = arr_c.length;
        char[] arr_c1 = Arrays.copyOf(arr_c, collection0.size() + v);
        for(Object object0: collection0) {
            arr_c1[v] = ((Character)object0).charValue();
            ++v;
        }
        A.checkNotNull(arr_c1);
        return arr_c1;
    }

    public static final char[] plus(char[] arr_c, char[] arr_c1) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(arr_c1, "elements");
        char[] arr_c2 = Arrays.copyOf(arr_c, arr_c.length + arr_c1.length);
        System.arraycopy(arr_c1, 0, arr_c2, arr_c.length, arr_c1.length);
        A.checkNotNull(arr_c2);
        return arr_c2;
    }

    public static final double[] plus(double[] arr_f, double f) {
        A.checkNotNullParameter(arr_f, "<this>");
        double[] arr_f1 = Arrays.copyOf(arr_f, arr_f.length + 1);
        arr_f1[arr_f.length] = f;
        A.checkNotNull(arr_f1);
        return arr_f1;
    }

    public static final double[] plus(double[] arr_f, Collection collection0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(collection0, "elements");
        int v = arr_f.length;
        double[] arr_f1 = Arrays.copyOf(arr_f, collection0.size() + v);
        for(Object object0: collection0) {
            arr_f1[v] = ((Number)object0).doubleValue();
            ++v;
        }
        A.checkNotNull(arr_f1);
        return arr_f1;
    }

    public static double[] plus(double[] arr_f, double[] arr_f1) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(arr_f1, "elements");
        double[] arr_f2 = Arrays.copyOf(arr_f, arr_f.length + arr_f1.length);
        System.arraycopy(arr_f1, 0, arr_f2, arr_f.length, arr_f1.length);
        A.checkNotNull(arr_f2);
        return arr_f2;
    }

    public static final float[] plus(float[] arr_f, float f) {
        A.checkNotNullParameter(arr_f, "<this>");
        float[] arr_f1 = Arrays.copyOf(arr_f, arr_f.length + 1);
        arr_f1[arr_f.length] = f;
        A.checkNotNull(arr_f1);
        return arr_f1;
    }

    public static final float[] plus(float[] arr_f, Collection collection0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(collection0, "elements");
        int v = arr_f.length;
        float[] arr_f1 = Arrays.copyOf(arr_f, collection0.size() + v);
        for(Object object0: collection0) {
            arr_f1[v] = ((Number)object0).floatValue();
            ++v;
        }
        A.checkNotNull(arr_f1);
        return arr_f1;
    }

    public static float[] plus(float[] arr_f, float[] arr_f1) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(arr_f1, "elements");
        float[] arr_f2 = Arrays.copyOf(arr_f, arr_f.length + arr_f1.length);
        System.arraycopy(arr_f1, 0, arr_f2, arr_f.length, arr_f1.length);
        A.checkNotNull(arr_f2);
        return arr_f2;
    }

    public static int[] plus(int[] arr_v, int v) {
        A.checkNotNullParameter(arr_v, "<this>");
        int[] arr_v1 = Arrays.copyOf(arr_v, arr_v.length + 1);
        arr_v1[arr_v.length] = v;
        A.checkNotNull(arr_v1);
        return arr_v1;
    }

    public static final int[] plus(int[] arr_v, Collection collection0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(collection0, "elements");
        int v = arr_v.length;
        int[] arr_v1 = Arrays.copyOf(arr_v, collection0.size() + v);
        for(Object object0: collection0) {
            arr_v1[v] = ((Number)object0).intValue();
            ++v;
        }
        A.checkNotNull(arr_v1);
        return arr_v1;
    }

    public static int[] plus(int[] arr_v, int[] arr_v1) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(arr_v1, "elements");
        int[] arr_v2 = Arrays.copyOf(arr_v, arr_v.length + arr_v1.length);
        System.arraycopy(arr_v1, 0, arr_v2, arr_v.length, arr_v1.length);
        A.checkNotNull(arr_v2);
        return arr_v2;
    }

    public static final long[] plus(long[] arr_v, long v) {
        A.checkNotNullParameter(arr_v, "<this>");
        long[] arr_v1 = Arrays.copyOf(arr_v, arr_v.length + 1);
        arr_v1[arr_v.length] = v;
        A.checkNotNull(arr_v1);
        return arr_v1;
    }

    public static final long[] plus(long[] arr_v, Collection collection0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(collection0, "elements");
        int v = arr_v.length;
        long[] arr_v1 = Arrays.copyOf(arr_v, collection0.size() + v);
        for(Object object0: collection0) {
            arr_v1[v] = ((Number)object0).longValue();
            ++v;
        }
        A.checkNotNull(arr_v1);
        return arr_v1;
    }

    public static long[] plus(long[] arr_v, long[] arr_v1) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(arr_v1, "elements");
        long[] arr_v2 = Arrays.copyOf(arr_v, arr_v.length + arr_v1.length);
        System.arraycopy(arr_v1, 0, arr_v2, arr_v.length, arr_v1.length);
        A.checkNotNull(arr_v2);
        return arr_v2;
    }

    public static Object[] plus(Object[] arr_object, Object object0) {
        A.checkNotNullParameter(arr_object, "<this>");
        Object[] arr_object1 = Arrays.copyOf(arr_object, arr_object.length + 1);
        arr_object1[arr_object.length] = object0;
        A.checkNotNull(arr_object1);
        return arr_object1;
    }

    public static final Object[] plus(Object[] arr_object, Collection collection0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(collection0, "elements");
        int v = arr_object.length;
        Object[] arr_object1 = Arrays.copyOf(arr_object, collection0.size() + v);
        for(Object object0: collection0) {
            arr_object1[v] = object0;
            ++v;
        }
        A.checkNotNull(arr_object1);
        return arr_object1;
    }

    public static Object[] plus(Object[] arr_object, Object[] arr_object1) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(arr_object1, "elements");
        Object[] arr_object2 = Arrays.copyOf(arr_object, arr_object.length + arr_object1.length);
        System.arraycopy(arr_object1, 0, arr_object2, arr_object.length, arr_object1.length);
        A.checkNotNull(arr_object2);
        return arr_object2;
    }

    public static final short[] plus(short[] arr_v, Collection collection0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(collection0, "elements");
        int v = arr_v.length;
        short[] arr_v1 = Arrays.copyOf(arr_v, collection0.size() + v);
        for(Object object0: collection0) {
            arr_v1[v] = ((Number)object0).shortValue();
            ++v;
        }
        A.checkNotNull(arr_v1);
        return arr_v1;
    }

    public static final short[] plus(short[] arr_v, short v) {
        A.checkNotNullParameter(arr_v, "<this>");
        short[] arr_v1 = Arrays.copyOf(arr_v, arr_v.length + 1);
        arr_v1[arr_v.length] = v;
        A.checkNotNull(arr_v1);
        return arr_v1;
    }

    public static final short[] plus(short[] arr_v, short[] arr_v1) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(arr_v1, "elements");
        short[] arr_v2 = Arrays.copyOf(arr_v, arr_v.length + arr_v1.length);
        System.arraycopy(arr_v1, 0, arr_v2, arr_v.length, arr_v1.length);
        A.checkNotNull(arr_v2);
        return arr_v2;
    }

    public static final boolean[] plus(boolean[] arr_z, Collection collection0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(collection0, "elements");
        int v = arr_z.length;
        boolean[] arr_z1 = Arrays.copyOf(arr_z, collection0.size() + v);
        for(Object object0: collection0) {
            arr_z1[v] = ((Boolean)object0).booleanValue();
            ++v;
        }
        A.checkNotNull(arr_z1);
        return arr_z1;
    }

    public static final boolean[] plus(boolean[] arr_z, boolean z) {
        A.checkNotNullParameter(arr_z, "<this>");
        boolean[] arr_z1 = Arrays.copyOf(arr_z, arr_z.length + 1);
        arr_z1[arr_z.length] = z;
        A.checkNotNull(arr_z1);
        return arr_z1;
    }

    public static boolean[] plus(boolean[] arr_z, boolean[] arr_z1) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(arr_z1, "elements");
        boolean[] arr_z2 = Arrays.copyOf(arr_z, arr_z.length + arr_z1.length);
        System.arraycopy(arr_z1, 0, arr_z2, arr_z.length, arr_z1.length);
        A.checkNotNull(arr_z2);
        return arr_z2;
    }

    public static final void sort(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "<this>");
        if(arr_b.length > 1) {
            Arrays.sort(arr_b);
        }
    }

    public static final void sort(byte[] arr_b, int v, int v1) {
        A.checkNotNullParameter(arr_b, "<this>");
        Arrays.sort(arr_b, v, v1);
    }

    public static final void sort(char[] arr_c) {
        A.checkNotNullParameter(arr_c, "<this>");
        if(arr_c.length > 1) {
            Arrays.sort(arr_c);
        }
    }

    public static final void sort(char[] arr_c, int v, int v1) {
        A.checkNotNullParameter(arr_c, "<this>");
        Arrays.sort(arr_c, v, v1);
    }

    public static final void sort(double[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        if(arr_f.length > 1) {
            Arrays.sort(arr_f);
        }
    }

    public static final void sort(double[] arr_f, int v, int v1) {
        A.checkNotNullParameter(arr_f, "<this>");
        Arrays.sort(arr_f, v, v1);
    }

    public static final void sort(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        if(arr_f.length > 1) {
            Arrays.sort(arr_f);
        }
    }

    public static void sort(float[] arr_f, int v, int v1) {
        A.checkNotNullParameter(arr_f, "<this>");
        Arrays.sort(arr_f, v, v1);
    }

    public static final void sort(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(arr_v.length > 1) {
            Arrays.sort(arr_v);
        }
    }

    public static void sort(int[] arr_v, int v, int v1) {
        A.checkNotNullParameter(arr_v, "<this>");
        Arrays.sort(arr_v, v, v1);
    }

    public static final void sort(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(arr_v.length > 1) {
            Arrays.sort(arr_v);
        }
    }

    public static final void sort(long[] arr_v, int v, int v1) {
        A.checkNotNullParameter(arr_v, "<this>");
        Arrays.sort(arr_v, v, v1);
    }

    public static final void sort(Comparable[] arr_comparable, int v, int v1) {
        A.checkNotNullParameter(arr_comparable, "<this>");
        Arrays.sort(arr_comparable, v, v1);
    }

    public static void sort(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "<this>");
        if(arr_object.length > 1) {
            Arrays.sort(arr_object);
        }
    }

    public static final void sort(Object[] arr_object, int v, int v1) {
        A.checkNotNullParameter(arr_object, "<this>");
        Arrays.sort(arr_object, v, v1);
    }

    public static final void sort(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(arr_v.length > 1) {
            Arrays.sort(arr_v);
        }
    }

    public static final void sort(short[] arr_v, int v, int v1) {
        A.checkNotNullParameter(arr_v, "<this>");
        Arrays.sort(arr_v, v, v1);
    }

    public static void sort$default(byte[] arr_b, int v, int v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = 0;
        }
        if((v2 & 2) != 0) {
            v1 = arr_b.length;
        }
        G.sort(arr_b, v, v1);
    }

    public static void sort$default(char[] arr_c, int v, int v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = 0;
        }
        if((v2 & 2) != 0) {
            v1 = arr_c.length;
        }
        G.sort(arr_c, v, v1);
    }

    public static void sort$default(double[] arr_f, int v, int v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = 0;
        }
        if((v2 & 2) != 0) {
            v1 = arr_f.length;
        }
        G.sort(arr_f, v, v1);
    }

    public static void sort$default(float[] arr_f, int v, int v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = 0;
        }
        if((v2 & 2) != 0) {
            v1 = arr_f.length;
        }
        G.sort(arr_f, v, v1);
    }

    public static void sort$default(int[] arr_v, int v, int v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = 0;
        }
        if((v2 & 2) != 0) {
            v1 = arr_v.length;
        }
        G.sort(arr_v, v, v1);
    }

    public static void sort$default(long[] arr_v, int v, int v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = 0;
        }
        if((v2 & 2) != 0) {
            v1 = arr_v.length;
        }
        G.sort(arr_v, v, v1);
    }

    public static void sort$default(Comparable[] arr_comparable, int v, int v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = 0;
        }
        if((v2 & 2) != 0) {
            v1 = arr_comparable.length;
        }
        G.sort(arr_comparable, v, v1);
    }

    public static void sort$default(Object[] arr_object, int v, int v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = 0;
        }
        if((v2 & 2) != 0) {
            v1 = arr_object.length;
        }
        G.sort(arr_object, v, v1);
    }

    public static void sort$default(short[] arr_v, int v, int v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = 0;
        }
        if((v2 & 2) != 0) {
            v1 = arr_v.length;
        }
        G.sort(arr_v, v, v1);
    }

    public static final void sortWith(Object[] arr_object, Comparator comparator0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        if(arr_object.length > 1) {
            Arrays.sort(arr_object, comparator0);
        }
    }

    public static void sortWith(Object[] arr_object, Comparator comparator0, int v, int v1) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        Arrays.sort(arr_object, v, v1, comparator0);
    }

    public static void sortWith$default(Object[] arr_object, Comparator comparator0, int v, int v1, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v = 0;
        }
        if((v2 & 4) != 0) {
            v1 = arr_object.length;
        }
        G.sortWith(arr_object, comparator0, v, v1);
    }

    public static final SortedSet toSortedSet(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "<this>");
        return (SortedSet)b0.toCollection(arr_b, new TreeSet());
    }

    public static final SortedSet toSortedSet(char[] arr_c) {
        A.checkNotNullParameter(arr_c, "<this>");
        return (SortedSet)b0.toCollection(arr_c, new TreeSet());
    }

    public static final SortedSet toSortedSet(double[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        return (SortedSet)b0.toCollection(arr_f, new TreeSet());
    }

    public static final SortedSet toSortedSet(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        return (SortedSet)b0.toCollection(arr_f, new TreeSet());
    }

    public static final SortedSet toSortedSet(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return (SortedSet)b0.toCollection(arr_v, new TreeSet());
    }

    public static final SortedSet toSortedSet(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return (SortedSet)b0.toCollection(arr_v, new TreeSet());
    }

    public static final SortedSet toSortedSet(Comparable[] arr_comparable) {
        A.checkNotNullParameter(arr_comparable, "<this>");
        return (SortedSet)b0.toCollection(arr_comparable, new TreeSet());
    }

    public static final SortedSet toSortedSet(Object[] arr_object, Comparator comparator0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        return (SortedSet)b0.toCollection(arr_object, new TreeSet(comparator0));
    }

    public static final SortedSet toSortedSet(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return (SortedSet)b0.toCollection(arr_v, new TreeSet());
    }

    public static final SortedSet toSortedSet(boolean[] arr_z) {
        A.checkNotNullParameter(arr_z, "<this>");
        return (SortedSet)b0.toCollection(arr_z, new TreeSet());
    }

    public static Boolean[] toTypedArray(boolean[] arr_z) {
        A.checkNotNullParameter(arr_z, "<this>");
        Boolean[] arr_boolean = new Boolean[arr_z.length];
        for(int v = 0; v < arr_z.length; ++v) {
            arr_boolean[v] = Boolean.valueOf(arr_z[v]);
        }
        return arr_boolean;
    }

    public static final Byte[] toTypedArray(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "<this>");
        Byte[] arr_byte = new Byte[arr_b.length];
        for(int v = 0; v < arr_b.length; ++v) {
            arr_byte[v] = (byte)arr_b[v];
        }
        return arr_byte;
    }

    public static final Character[] toTypedArray(char[] arr_c) {
        A.checkNotNullParameter(arr_c, "<this>");
        Character[] arr_character = new Character[arr_c.length];
        for(int v = 0; v < arr_c.length; ++v) {
            arr_character[v] = Character.valueOf(arr_c[v]);
        }
        return arr_character;
    }

    public static Double[] toTypedArray(double[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        Double[] arr_double = new Double[arr_f.length];
        for(int v = 0; v < arr_f.length; ++v) {
            arr_double[v] = (double)arr_f[v];
        }
        return arr_double;
    }

    public static Float[] toTypedArray(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        Float[] arr_float = new Float[arr_f.length];
        for(int v = 0; v < arr_f.length; ++v) {
            arr_float[v] = (float)arr_f[v];
        }
        return arr_float;
    }

    public static Integer[] toTypedArray(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        Integer[] arr_integer = new Integer[arr_v.length];
        for(int v = 0; v < arr_v.length; ++v) {
            arr_integer[v] = (int)arr_v[v];
        }
        return arr_integer;
    }

    public static Long[] toTypedArray(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        Long[] arr_long = new Long[arr_v.length];
        for(int v = 0; v < arr_v.length; ++v) {
            arr_long[v] = (long)arr_v[v];
        }
        return arr_long;
    }

    public static final Short[] toTypedArray(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        Short[] arr_short = new Short[arr_v.length];
        for(int v = 0; v < arr_v.length; ++v) {
            arr_short[v] = (short)arr_v[v];
        }
        return arr_short;
    }
}

